package com.sn.platform.module.energy.job;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONException;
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
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@Slf4j
@Component
public class EnergyCalculationJob {

    // Redis键前缀
    private static final String PROPERTIES_KEY_PREFIX = "device:properties";

    // 产品类型常量
    private static final String ELECTRIC_PRODUCT = "DL-DB";
    private static final String ELECTRIC_METER = "electricityMeter";
    private static final String WATER_METER = "waterMeter";
    private static final String GAS_METER = "gasMeter";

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
     * 气表数据处理任务（新增）
     */
 /*   @XxlJob("processGasJob")
    public void processGasData() {
        processEnergyData(EnergyTypeEnum.gas, Collections.singletonList(GAS_METER));
    }*/

    /**
     * 统一能源数据处理方法
     * @param energyType 能源类型枚举
     * @param productCodes 产品编码列表
     */
    private void processEnergyData(EnergyTypeEnum energyType, List<String> productCodes) {
        long startTime = System.currentTimeMillis();
        log.info("[{}] ====== 任务开始执行 ======", energyType.getId());
        boolean success = false;

        try {
            // 1. 获取设备列表
            List<DeviceTenantRespDTO> devices = getDevices(productCodes);
            if (devices.isEmpty()) {
                log.info("[{}] 未查询到可用设备，任务正常结束", energyType.getId());
                success = true;
                return;
            }

            // 2. 遍历处理每个设备
            devices.forEach(device -> {
                try {
                    TenantContextHolder.setTenantId(Long.valueOf(device.getTenantId()));
                    processSingleDevice(device, energyType, startTime);
                } finally {
                    TenantContextHolder.clear();
                }
            });

            success = true;
        } catch (Exception e) {
            log.error("[{}] 数据处理任务异常: {}", energyType.getId(), e.getMessage());
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            String status = success ? "成功" : "失败";
            log.info("[{}] ====== 任务执行{} ======", energyType.getId(), status);
            log.info("[{}] 执行时长: {} 毫秒 (约 {} 秒)",
                    energyType.getId(),
                    duration,
                    BigDecimal.valueOf(duration).divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP));
        }
    }

    /**
     * 获取设备列表
     */
    private List<DeviceTenantRespDTO> getDevices(List<String> productCodes) {
        CommonResult<List<DeviceTenantRespDTO>> result = deviceApi.getDeviceByProductCodeIgnoreTenant(productCodes);
        if (!result.isSuccess() || result.getData() == null) {
            log.warn("设备查询失败: {}", result.getMsg());
            return Collections.emptyList();
        }
        return result.getData();
    }

    private void processSingleDevice(DeviceTenantRespDTO device, EnergyTypeEnum energyType, long startTime) {
        try {
            // 1. 构建Redis Key
            String redisKey = String.format("%s:%s:%s",
                    PROPERTIES_KEY_PREFIX,
                    device.getProductId(),
                    device.getDeviceCode());

            // 2. 获取物模型数据（Hash格式）
            Map<Object, Object> propertiesMap = redisUtil.hmget(redisKey);
            if (ObjectUtil.isEmpty(propertiesMap)) {
                log.warn("[{}]设备物模型数据为空: {}", energyType.getId(), device.getDeviceCode());
                return;
            }

            // 3. 构造消息对象
            BaseMessage message = buildMessage(device, propertiesMap, energyType, startTime);

            // 4. 调用对应处理方法
            dispatchToConsumer(message, energyType);

        } catch (Exception e) {
            log.error("[{}]设备数据处理失败: {}-{}",
                    energyType.getId(), device.getDeviceCode(), e.getMessage());
        }
    }

    private BaseMessage buildMessage(DeviceTenantRespDTO device, Map<Object, Object> propertiesMap,
                                     EnergyTypeEnum energyType, long startTime) throws Exception {
        BaseMessage message = new BaseMessage();
        message.setThingId(device.getThirdId());
        message.setMeterType(energyType.getId());
        message.setTimestamp(startTime);

        // 从Hash直接提取数值
        Map<String, Object> payload = new HashMap<>();
        BigDecimal reading = extractMeterReading(propertiesMap);
        payload.put("WP", reading);
        message.setPayload(JSONUtil.toJsonStr(payload));

        // 设置用户信息（租户）
        BaseMessage.UserInfo userInfo = new BaseMessage.UserInfo();
        userInfo.setTenantId(device.getTenantId());
        message.setUserInfo(userInfo);

        return message;
    }

    /**
     * 分发到对应的消费者方法
     */
    private void dispatchToConsumer(BaseMessage message, EnergyTypeEnum energyType) {
        switch (energyType) {
            case electric:
                energyMessageConsumer.electToEs(message);
                break;
            case water:
                energyMessageConsumer.waterToEs(message);
                break;
            case gas:
                energyMessageConsumer.gasToEs(message);
                break;
            default:
                log.warn("未知能源类型: {}", energyType);
        }
    }

    /**
     * 从物模型数据提取读数（示例实现）
     */
    private BigDecimal extractMeterReading(Object properties) throws Exception {
        try {
            // 解析第一层属性
            Map<?, ?> outerMap = JSONUtil.toBean(JSONUtil.toJsonStr(properties), Map.class);
            Object wpValue = outerMap.get("WP");

            if (ObjectUtil.isNull(wpValue)) {
                throw new Exception("物模型缺少WP属性");
            }

            // 解析嵌套的value结构
            Map<?, ?> innerMap = JSONUtil.toBean(wpValue.toString(), Map.class);
            Object realValue = innerMap.get("value");

            if (ObjectUtil.isNull(realValue)) {
                throw new Exception("WP属性中缺少value字段");
            }

            return new BigDecimal(realValue.toString())
                    .setScale(2, RoundingMode.HALF_UP);

        } catch (JSONException e) {
            throw new Exception("JSON解析失败: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new Exception("数值格式错误: " + e.getMessage());
        }
    }
}