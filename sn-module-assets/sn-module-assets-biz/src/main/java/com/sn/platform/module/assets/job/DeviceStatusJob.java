package com.sn.platform.module.assets.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.job.TenantJob;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductCategoryMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceUseStateEnum;
import com.sn.platform.module.assets.mq.producer.DeviceStateAlarmProducer;
import com.sn.platform.module.security.api.alarm.message.DeviceStateMessage;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.module.assets.enums.device.DeviceStatusEnum.OFFLINE;
import static com.sn.platform.module.assets.enums.device.DeviceStatusEnum.ONLINE;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备离线Job:若当前设备近10分钟内未上报，则设置设备离线
 * @date 2024/9/10
 */
@SuppressWarnings("all")
@Component
@Slf4j
public class DeviceStatusJob {

    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private ProductCategoryMapper productCategoryMapper;
    @Resource
    private DeviceStateAlarmProducer deviceStateAlarmProducer;
    @Resource
    private RedisUtil redisUtil;

    /**
     * 更新设备状态
     * <p>
     * redis + database
     */
    @XxlJob("updateDeviceStatusJob")
    @TenantIgnore
    public void updateDeviceStatusJob() {
        // 全表获取在线的设备信息
        List<DeviceDO> deviceDOList = deviceMapper.selectList(DeviceDO::getState, ONLINE.getValue());
        if (CollUtil.isEmpty(deviceDOList)) {
            return;
        }
        deviceDOList.forEach(deviceDO -> {
            // 判断在线设备是否近10分钟都没有数据上报
            String key = RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId();
            boolean result = redisUtil.hasKey(key);
            if (!result) {
                // 索引失效：当前设备近10分钟内都没有数据上报 -> 设置状态为离线
                deviceDO.setState(OFFLINE.getValue());
                deviceMapper.updateById(deviceDO);

                // 置为离线，并同时将设备缓存进行删除，保证状态同步
                redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
            }
        });
    }

    /**
     * 根据设备状态进行产生告警记录和警告记录消警
     * <p>
     * 只需要以下产品分类的系统产生告警记录和进行消警
     * 1、视频  videoSystem
     * 2、温控面板 freshAirSystem
     * 3、停车场 parkingSystem
     * 4、暖通 fanSystem
     * </p>
     *
     * @see <a href="https://www.tapd.cn/tapd_fe/30142216/bug/detail/1130142216001006116">告警历史记录说明</a>
     * @since 2025年2月27日16:16:27
     */
    @TenantJob
    @XxlJob("deviceOfflineOrOnlineJob")
    public void deviceOfflineOrOnlineJob() {
        Map<String, String> categoryCodeMap = Map.of(
                "videoSystem", "视频监控系统",
                "freshAirSystem", "温控面板",
                "parkingSystem", "停车场",
                "fanSystem", "温控面板系统"
        );
        List<ProductCategoryDO> categoryDOList = productCategoryMapper.selectList(
                ProductCategoryDO::getCategoryCode, categoryCodeMap.keySet()
        );
        Long tenantId = TenantContextHolder.getTenantId();
        if (CollUtil.isEmpty(categoryDOList)) {
            log.warn("[deviceOfflineOrOnlineJob] 当前租户({})不存在 [{}] 的产品分类",
                    tenantId, JSONUtil.toJsonStr(categoryCodeMap.values()));
            return;
        }
        Set<String> productIds = categoryDOList.stream()
                .map(ProductCategoryDO::getId)
                .map(cateId -> productMapper.selectList(ProductDO::getClassifiedId, cateId))
                .filter(CollUtil::isNotEmpty)
                .flatMap(list -> list.stream().map(ProductDO::getId))
                .collect(Collectors.toSet());
        // 使用状态：使用中，状态：在线/离线
        List<DeviceDO> deviceDOList = deviceMapper.selectList(
                Wrappers.lambdaQuery(DeviceDO.class)
                        .eq(DeviceDO::getProductId, productIds)
                        .eq(DeviceDO::getUseState, DeviceUseStateEnum.use.getId())
                        .in(DeviceDO::getState, List.of(ONLINE.getValue(), OFFLINE.getValue()))
        );
        if (CollUtil.isEmpty(deviceDOList)) {
            log.warn("[deviceOfflineOrOnlineJob] 当前租户({})不存在 [{}] 的设备",
                    tenantId, JSONUtil.toJsonStr(categoryCodeMap.values()));
            return;
        }
        // 处理单个设备
        deviceDOList.forEach(dev -> {
            DeviceStateMessage deviceStateMessage = DeviceStateMessage.of();
            String deviceId = dev.getId();
            String deviceName = dev.getDeviceName();
            String deviceCode = dev.getDeviceCode();
            String deviceProductId = dev.getProductId();
            String deviceProductName = dev.getProductName();
            String deviceSpaceId = dev.getSpaceId();
            String deviceSpace = dev.getSpaceName();

            String alarmName = dev.getDeviceName() + "设备离线";

            deviceStateMessage.setDeviceId(deviceId);
            deviceStateMessage.setDeviceName(deviceName);
            deviceStateMessage.setDeviceCode(deviceCode);
            deviceStateMessage.setDeviceProductId(deviceProductId);
            deviceStateMessage.setDeviceProductName(deviceProductName);
            deviceStateMessage.setDeviceSpaceId(deviceSpaceId);
            deviceStateMessage.setDeviceSpace(deviceSpace);

            deviceStateMessage.setAlarmName(alarmName);
            deviceStateMessage.setTenantId(tenantId);

            if (StrUtil.equals(dev.getState(), ONLINE.getValue())) {
                // 消警数据
                deviceStateMessage.setMessageType(DeviceStateMessage.MessageType.cancel);
                deviceStateAlarmProducer.send(deviceStateMessage);
                return;
            } else if (StrUtil.equals(dev.getState(), OFFLINE.getValue())) {
                // 告警数据
                deviceStateMessage.setMessageType(DeviceStateMessage.MessageType.alarm);
                deviceStateAlarmProducer.send(deviceStateMessage);
                return;
            }
            log.warn("[deviceOfflineOrOnlineJob] 未知状态数据不进行处理: [{}]", JSONUtil.toJsonStr(dev));
        });
    }
}
