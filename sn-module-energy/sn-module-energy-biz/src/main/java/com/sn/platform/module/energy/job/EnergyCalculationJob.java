package com.sn.platform.module.energy.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.energy.mq.consumer.EnergyMessageConsumer;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class EnergyCalculationJob {

    // Redis键前缀
    private static final String PROPERTIES_KEY_PREFIX = "device:properties";
    private static final int BATCH_PAGE_SIZE = 1000; // 分页大小

    // 产品类型常量
    private static final String ELECTRIC_PRODUCT = "DL-DB";
    private static final String ELECTRIC_METER = "electricityMeter";
    private static final String WATER_METER = "waterMeter";

    @Resource
    private RedisUtil redisUtil;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private EnergyMessageConsumer energyMessageConsumer;

    /**
     * 电表数据处理任务
     */
    @XxlJob("processElectricJob")
    public void processElectricData() {
        processEnergyData(EnergyTypeEnum.electric, Arrays.asList(ELECTRIC_PRODUCT, ELECTRIC_METER));
    }

    /**
     * 水表数据处理任务
     */
    @XxlJob("processWaterJob")
    public void processWaterData() {
        processEnergyData(EnergyTypeEnum.water, Collections.singletonList(WATER_METER));
    }

    /**
     * 当天水电表起始读数处理任务
     */
    @XxlJob("processElectricAndWaterJob")
    public void processElectricAndWaterJob() {
        processEnergyData(EnergyTypeEnum.electric, Arrays.asList(ELECTRIC_PRODUCT, ELECTRIC_METER));
        processEnergyData(EnergyTypeEnum.water, Collections.singletonList(WATER_METER));
    }

    /**
     * 统一能源数据处理方法
     */
    private void processEnergyData(EnergyTypeEnum energyType, List<String> productCodes) {
        long startTime = System.currentTimeMillis();
        log.info("[{}] ====== 任务开始执行 ======", energyType.getId());
        boolean success = false;

        try {
            // 1. 获取设备列表并按产品分组
            List<DeviceTenantRespDTO> devices = getDevices(productCodes);
            if (CollUtil.isEmpty(devices)) {
                log.info("[{}] 未查询到可用设备", energyType.getId());
                return;
            }

            // 2. 按产品分组处理
            Map<String, List<DeviceTenantRespDTO>> productGroups = devices.stream()
                    .collect(Collectors.groupingBy(DeviceTenantRespDTO::getProductId));

            productGroups.forEach((productId, productDevices) -> {
                // 3. 批量获取设备属性（分页处理）
                List<List<DeviceTenantRespDTO>> devicePages = CollUtil.split(productDevices, BATCH_PAGE_SIZE);

                devicePages.forEach(pageDevices -> {
                    // 4. 批量查询Redis
                    Map<String, Map<Object, Object>> batchData = batchGetDeviceProperties(productId, pageDevices);

                    // 5. 并行处理设备
                    pageDevices.parallelStream().forEach(device -> {
                        XxlJobHelper.log("智能电表处理设备：" + device.getDeviceName() + "，编号：" + device.getDeviceCode() + "第三方标识：" + device.getThirdId());
                        processDeviceWithBatchData(device, energyType, startTime, batchData);
                    });
                });
            });

            success = true;
        } catch (Exception e) {
            log.error("[{}] 任务执行异常: {}", energyType.getId(), e.getMessage());
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            logExecutionTime(energyType, startTime, success);
        }
    }

    /**
     * 批量获取设备属性（带分页）
     */
    private Map<String, Map<Object, Object>> batchGetDeviceProperties(String productId,
                                                                      List<DeviceTenantRespDTO> devices) {
        // 构建所有设备的Redis Key
        List<String> keys = devices.stream()
                .map(device -> buildDeviceKey(productId, device.getDeviceCode()))
                .collect(Collectors.toList());

        // 管道批量查询
        List<Object> results = redisUtil.redisTemplate.executePipelined(
                (RedisCallback<Object>) connection -> {
                    keys.forEach(key -> connection.hGetAll(key.getBytes()));
                    return null;
                }
        );

        // 构建结果映射
        Map<String, Map<Object, Object>> resultMap = new LinkedHashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            Map<Object, Object> properties = (Map<Object, Object>) results.get(i);
            resultMap.put(keys.get(i), properties);
        }
        return resultMap;
    }

    /**
     * 带批量数据的设备处理
     */
    private void processDeviceWithBatchData(DeviceTenantRespDTO device,
                                            EnergyTypeEnum energyType,
                                            long startTime,
                                            Map<String, Map<Object, Object>> batchData) {
        try {
            TenantContextHolder.setTenantId(Long.valueOf(device.getTenantId()));

            String deviceKey = buildDeviceKey(device.getProductId(), device.getDeviceCode());
            Map<Object, Object> properties = batchData.get(deviceKey);

            if (CollUtil.isEmpty(properties)) {
                log.debug("[{}] 设备数据为空: {}", energyType.getId(), device.getDeviceCode());
                return;
            }

            BaseMessage message = buildEnergyMessage(device, properties, energyType, startTime);
            dispatchToConsumer(message, energyType);
        } catch (Exception e) {
            log.error("[{}] 设备处理失败: {}-{}",
                    energyType.getId(), device.getDeviceCode(), e.getMessage());
        } finally {
            TenantContextHolder.clear();
        }
    }

    /**
     * 构建能源消息
     */
    private BaseMessage buildEnergyMessage(DeviceTenantRespDTO device,
                                           Map<Object, Object> properties,
                                           EnergyTypeEnum energyType,
                                           long startTime) throws Exception {
        BaseMessage message = new BaseMessage();
        message.setThingId(device.getThirdId());
        message.setMeterType(energyType.getId());
        message.setTimestamp(startTime);

        // 构造payload
        Map<String, Object> payload = new HashMap<>();
        BigDecimal reading = extractMeterReading(properties);
        payload.put("WP", reading);
        message.setPayload(JSONUtil.toJsonStr(payload));

        // 设置租户信息
        BaseMessage.UserInfo userInfo = new BaseMessage.UserInfo();
        userInfo.setTenantId(device.getTenantId());
        message.setUserInfo(userInfo);

        return message;
    }

    /**
     * 从属性Map提取读数（最终修复版）
     */
    private BigDecimal extractMeterReading(Map<Object, Object> properties) throws Exception {
        try {
            // 1. 获取原始数据并记录
            log.debug("原始属性数据: {}", JSONUtil.toJsonStr(properties));

            // 2. 提取WP字段
            Object wpValue = properties.get("WP");
            if (wpValue == null) {
                throw new Exception("缺少WP属性");
            }

            // 3. 深度解析数据结构
            Map<String, Object> valueMap = deepParseValue(wpValue);
            validateDataStructure(valueMap);

            // 4. 提取并转换数值
            Object value = valueMap.get("value");
            return convertToBigDecimal(value);
        } catch (Exception e) {
            log.error("数据解析失败 - 设备数据: {}", JSONUtil.toJsonStr(properties));
            throw new Exception("数据解析失败: " + e.getMessage(), e);
        }
    }

    /**
     * 深度解析值结构
     */
    private Map<String, Object> deepParseValue(Object wpValue) throws Exception {
        // 情况1：已经是解析好的Map
        if (wpValue instanceof Map) {
            return convertMapToStringKeys((Map<?, ?>) wpValue);
        }

        // 情况2：字符串类型的JSON
        if (wpValue instanceof String) {
            try {
                return JSONUtil.parseObj((String) wpValue);
            } catch (Exception e) {
                throw new Exception("JSON解析失败: " + e.getMessage());
            }
        }

        // 情况3：未知类型
        throw new Exception("无法识别的WP字段类型: " + wpValue.getClass().getName());
    }

    /**
     * 转换Map的Key为String类型
     */
    private Map<String, Object> convertMapToStringKeys(Map<?, ?> originalMap) {
        Map<String, Object> convertedMap = new HashMap<>();
        originalMap.forEach((k, v) -> {
            String key = k.toString();
            convertedMap.put(key, v);
        });
        return convertedMap;
    }

    /**
     * 统一数值转换方法（增强版）
     */
    private BigDecimal convertToBigDecimal(Object value) throws Exception {
        if (value == null) {
            throw new Exception("数值字段为空");
        }

        try {
            // 处理所有数值类型
            if (value instanceof Number) {
                return BigDecimal.valueOf(((Number) value).doubleValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }

            // 处理字符串类型
            if (value instanceof String) {
                return new BigDecimal((String) value)
                        .setScale(2, RoundingMode.HALF_UP);
            }

            // 处理嵌套Map结构
            if (value instanceof Map) {
                throw new Exception("发现非法嵌套结构: " + value.getClass().getName());
            }

            throw new Exception("无法识别的数值类型: " + value.getClass().getName());
        } catch (NumberFormatException e) {
            throw new Exception("数值转换失败: " + value, e);
        }
    }

    /**
     * 验证数据结构完整性
     */
    private void validateDataStructure(Map<?, ?> wpMap) throws Exception {
        if (!wpMap.containsKey("value")) {
            throw new Exception("WP属性缺少value字段");
        }

        Object value = wpMap.get("value");
        if (value == null) {
            throw new Exception("value字段值为空");
        }

        // 允许的数值类型
        if (!(value instanceof String) && !(value instanceof Number)) {
            throw new Exception("value字段类型不合法: " + value.getClass().getName());
        }
    }


    /**
     * 统一数值转换方法
     */
    private BigDecimal parseValueToBigDecimal(Object value) throws Exception {
        if (value == null) {
            throw new Exception("数值字段为空");
        }

        try {
            // 情况1：直接数值类型
            if (value instanceof Number) {
                return BigDecimal.valueOf(((Number) value).doubleValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }
            // 情况2：字符串类型数值
            else if (value instanceof String) {
                return new BigDecimal((String) value)
                        .setScale(2, RoundingMode.HALF_UP);
            }
            // 情况3：嵌套Map结构（异常情况处理）
            else if (value instanceof Map) {
                throw new Exception("发现嵌套Map结构: " + value.getClass().getName());
            }

            throw new Exception("无法识别的数值类型: " + value.getClass().getName());
        } catch (NumberFormatException e) {
            throw new Exception("数值转换失败: " + value, e);
        }
    }

    /**
     * 日志记录执行时间
     */
    private void logExecutionTime(EnergyTypeEnum energyType, long startTime, boolean success) {
        long duration = System.currentTimeMillis() - startTime;
        String status = success ? "成功" : "失败";
        log.info("[{}] ====== 任务执行{} ======", energyType.getId(), status);
        log.info("[{}] 总耗时: {} 秒 ({} 毫秒)",
                energyType.getId(),
                BigDecimal.valueOf(duration).divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP),
                duration);
    }

    /**
     * 构建设备Redis Key
     */
    private String buildDeviceKey(String productId, String deviceCode) {
        return String.format("%s:%s:%s",
                PROPERTIES_KEY_PREFIX,
                productId,
                deviceCode);
    }

    /**
     * 消息分发逻辑
     */
    private void dispatchToConsumer(BaseMessage message, EnergyTypeEnum energyType) {
        switch (energyType) {
            case electric:
                energyMessageConsumer.handleElectric(message);
                break;
            case water:
                energyMessageConsumer.handleWater(message);
                break;
            default:
                log.warn("未知能源类型: {}", energyType);
        }
    }

    /**
     * 获取设备列表
     */
    private List<DeviceTenantRespDTO> getDevices(List<String> productCodes) {
        CommonResult<List<DeviceTenantRespDTO>> result = deviceApi.getDeviceByProductCodeIgnoreTenant(productCodes);
        if (result == null || !result.isSuccess()) {
            log.warn("设备查询失败: {}", result != null ? result.getMsg() : "null");
            return Collections.emptyList();
        }
        return result.getData();
    }
}