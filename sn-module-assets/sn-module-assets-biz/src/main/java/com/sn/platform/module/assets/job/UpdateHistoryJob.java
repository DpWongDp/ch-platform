package com.sn.platform.module.assets.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.controller.admin.device.vo.PropertyTemplateParamVO;
import com.sn.platform.module.assets.controller.admin.device.vo.TemplateParamVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author Dengjinyi
 * @description 更新redis 数据时间
 * @date 2025/08/31
 */
@Component
@Slf4j
public class UpdateHistoryJob {

    @Resource
    private RedisUtil redisUtil;
    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private RedisTemplate redisTemplate;

    @XxlJob("updateHistoryJob")
    public void updateHistoryJob() {
        try {
            TenantContextHolder.setIgnore(true);
            // 当前时间，统一时间
            LocalDateTime nowDateTime = LocalDateTimeUtils.now();
            List<DeviceDO> deviceList = deviceMapper.selectList(DeviceDO::getState,"online");
            if(deviceList == null || deviceList.isEmpty()) return;
            for (DeviceDO deviceDO : deviceList) {
                getDeviceMetaListFromRedis(deviceDO, nowDateTime);
            }
        } catch (Exception e) {
            log.error("每小时更新历史物模型数据失败", e);
        }
    }

    public void getDeviceMetaListFromRedis(DeviceDO device, LocalDateTime time) {
        List<String> propertyCodeList = new ArrayList<>();
        if (ObjectUtil.isEmpty(device) || StrUtil.isEmpty(device.getDeriveMetadata())) {
            return;
        }
        // 2. 解析物模型配置
        TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
        if (ObjectUtil.isNull(proMe)) {
            return;
        }
        // 3. 处理属性列表
        if (CollUtil.isEmpty(propertyCodeList)) {
            proMe.getProperty().forEach(property -> propertyCodeList.add(property.getPropertyCode()));
        }

        // 4. 构建Redis键
        String redisKey = "device:properties:" + device.getProductId() + ":" + device.getDeviceCode();
        Map<String, String> redisProperties = null;
        try {
            // 5. 批量获取Redis属性数据
            redisProperties = redisUtil.redisTemplate.opsForHash().entries(redisKey);
        } catch (Exception ignored) {
            return;
        }
        // 6. 构建元数据列表（含Redis覆盖）
        Map<String, String> finalRedisProperties = redisProperties;
        DeviceDO finalDevice = device;
        propertyCodeList.forEach(propertyCode -> {
            try {
                PropertyTemplateParamVO propertySingle = proMe.getPropertySingle(propertyCode);
                //避免卡片传入的值,物模型未找不到,爆发null的错误
                if (ObjectUtil.isNotEmpty(propertySingle)) {
                    // 7. 尝试用Redis值覆盖默认值
                    if (finalRedisProperties != null && finalRedisProperties.containsKey(propertyCode)) {
                        try {
                            String redisValue = finalRedisProperties.get(propertyCode);
                            Map<String, Object> redisData = JSONUtil.parseObj(redisValue);
                            // 覆盖值
                            Object realValue = redisData.get("value");
                            Map<String, Object> prop = new HashMap<>();
                            prop.put(propertyCode, realValue);
                            try {
                                DeviceDataChangeVO payload = new DeviceDataChangeVO();
                                payload.setThingId(finalDevice.getThirdId());
                                payload.setProperties(prop);
                                updateRedisProperties(finalDevice, prop);
                            } catch (RejectedExecutionException e) {
                                // 捕获线程池拒绝异常，记录日志但继续后续流程
                                log.error("ES 写入设备历史数据任务被拒绝，设备ID：[{}]，原因：[{}]", finalDevice.getId(), e.getMessage());
                            } catch (Exception e) {
                                log.error("保存设备数据到ES异常", e);
                            }
                        } catch (Exception e) {
                            log.error("解析Redis属性[{}]数据失败: {}", propertyCode, e.getMessage());
                        }
                    }
                }
            } catch (Exception e) {
                log.error("处理属性[{}]异常: {}", propertyCode, e.getMessage());
                throw exception("设备物模型信息查询失败!失败日志[{}]", e.getMessage());
            }
        });
    }

    private void updateRedisProperties(DeviceDO device, Map<String, Object> properties) {
        String redisKey = "device:properties:" + device.getProductId() + ":" + device.getDeviceCode();
        long timestamp = System.currentTimeMillis(); // 统一时间戳

        Map<String, String> redisData = new HashMap<>();
        for (Map.Entry<String, Object> entry : properties.entrySet()) {
            String propertyKey = entry.getKey();
            Object value = entry.getValue();

            // 构建包含值和时间戳的JSON对象
            Map<String, Object> valueWithTs = new HashMap<>();
            valueWithTs.put("value", value);  // 保留原始类型
            valueWithTs.put("timestamp", timestamp);

            // 序列化为JSON字符串
            String jsonValue = JSONUtil.toJsonStr(valueWithTs);
            redisData.put(propertyKey, jsonValue);
        }

        log.info("准备写入redis,设备编号：{}， 属性：{}", device.getDeviceCode(), JSONUtil.toJsonStr(redisData));
        // 批量写入Redis
        redisTemplate.opsForHash().putAll(redisKey, redisData);
        log.info("写入redis成功, redis_key:{}", redisKey);
    }
}
