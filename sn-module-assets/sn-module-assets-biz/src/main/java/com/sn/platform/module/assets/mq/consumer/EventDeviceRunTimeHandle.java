package com.sn.platform.module.assets.mq.consumer;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.mq.rocketmq.message.DeviceMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.RunningStateCacheVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.deviceruntime.*;
import com.sn.platform.module.assets.enums.pendingdevice.PendingDeviceTypeEnum;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.pendingdevice.PendingDeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 运行时长统计处理类
 * 通过监听生产设备的数据进行运行状态时长计算
 * 运行时长通过Redis进行交互，这里只处理和维护Redis运行状态数据
 * @author LLD
 * @date 2024/3/18
 * @see com.sn.platform.module.assets.job.DeviceRunTimeJob
 */
@Component
@Slf4j
public class EventDeviceRunTimeHandle {

    private final Map<String, BlmBridgeCrane60Enum[]> blmBridgeCrane60EnumMap = new HashMap<>();
    private final Map<String, SlBridgeCrane100Enum[]> slBridgeCrane100EnumMap = new HashMap<>();
    private final Map<String, SlBridgeCrane350Enum[]> slBridgeCrane350EnumMap = new HashMap<>();
    private final Map<String, BendingRollsEnum[]> bendingRollsEnumMap = new HashMap<>();
    private final Map<String, RollerStandEnum[]> rollerStandEnumMap = new HashMap<>();
    private final Map<String, SandingDeviceEnum[]> sandingDeviceEnumMap = new HashMap<>();
    private final Map<String, SkCuttingMachineEnum[]> skCuttingMachineEnumMap = new HashMap<>();
    private final Map<String, SprayDeviceEnum[]> sprayDeviceEnumMap = new HashMap<>();
    private final Map<String, WeldingEquipmentEnum[]> weldingEquipmentEnumMap = new HashMap<>();
    private final PendingDeviceService pendingDeviceService;
    private final RedisUtil redisUtil;
    private final DeviceService deviceService;

    @SuppressWarnings("ALL")
    public EventDeviceRunTimeHandle(PendingDeviceService pendingDeviceService, RedisUtil redisUtil, DeviceService deviceService) {

        this.pendingDeviceService = pendingDeviceService;
        this.redisUtil = redisUtil;
        this.deviceService = deviceService;
    }

    @EventListener
    public void onEvent(DeviceMessage event) {
        try {
            // 根据第三方标识获取设备原始code
            DeviceDO deviceDO = deviceService.getBaseMapper().selectOne(
                    Wrappers.<DeviceDO>lambdaQuery()
                            .eq(DeviceDO::getDeviceCode, event.getDeviceCode())
                            .or()
                            .eq(DeviceDO::getThirdId, event.getDeviceCode())
                            .last("limit 1"));
            PendingDeviceDO pendingDevice = pendingDeviceService.getPendingDeviceByCode(deviceDO.getDeviceCode());
            // 没有数据不执行
            if (ObjectUtil.isEmpty(pendingDevice)) {
                return;
            }

            DeviceModelHisDO deviceModelHis = JSON.parseObject(event.getPayload(), DeviceModelHisDO.class);
            deviceModelHis.setDeviceCode(deviceDO.getDeviceCode());

            if (PendingDeviceTypeEnum.TYPE1.getValue().equals(pendingDevice.getType())) {
                this.handleType1(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE2.getValue().equals(pendingDevice.getType())) {
                this.handleType2(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE3.getValue().equals(pendingDevice.getType())) {
                this.handleType3(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE4.getValue().equals(pendingDevice.getType())) {
                this.handleType4(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE5.getValue().equals(pendingDevice.getType())) {
                this.handleType5(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE6.getValue().equals(pendingDevice.getType())) {
                this.handleType6(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE7.getValue().equals(pendingDevice.getType())) {
                this.handleType7(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE8.getValue().equals(pendingDevice.getType())) {
                this.handleType8(deviceModelHis);
            }
            if (PendingDeviceTypeEnum.TYPE9.getValue().equals(pendingDevice.getType())) {
                this.handleType9(deviceModelHis);
            }
        } catch (Exception e) {
            log.error("设备运行时长记录数据入库失败！原因:[{}]", e.getMessage());
        }
    }

    /**
     * 处理喷涂设备
     */
    private void handleType9(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !SprayDeviceEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        SprayDeviceEnum[] anEnums = sprayDeviceEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = SprayDeviceEnum.values();
        }
        for (SprayDeviceEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        sprayDeviceEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = SprayDeviceEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = SprayDeviceEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);

        // 故障状态
        Boolean faultState = SprayDeviceEnum.getFaultState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_FAULT + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), faultState);
    }

    /**
     * 处理打砂设备
     */
    private void handleType8(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !SandingDeviceEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        SandingDeviceEnum[] anEnums = sandingDeviceEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = SandingDeviceEnum.values();
        }
        for (SandingDeviceEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        sandingDeviceEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = SandingDeviceEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = SandingDeviceEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);

        // 故障状态
        Boolean faultState = SandingDeviceEnum.getFaultState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_FAULT + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), faultState);
    }

    /**
     * 处理滚轮架
     */
    private void handleType7(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !RollerStandEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        RollerStandEnum[] anEnums = rollerStandEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = RollerStandEnum.values();
        }
        for (RollerStandEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        rollerStandEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = RollerStandEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = RollerStandEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);
    }

    /**
     * 处理焊接设备
     */
    private void handleType6(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !WeldingEquipmentEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        WeldingEquipmentEnum[] anEnums = weldingEquipmentEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = WeldingEquipmentEnum.values();
        }
        for (WeldingEquipmentEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        weldingEquipmentEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = WeldingEquipmentEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = WeldingEquipmentEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);

        // 故障状态
        Boolean faultState = WeldingEquipmentEnum.getFaultState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_FAULT + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), faultState);
    }

    /**
     * 处理三辊卷板机
     */
    private void handleType5(DeviceModelHisDO deviceModelHis) {// 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !BendingRollsEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        BendingRollsEnum[] anEnums = bendingRollsEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = BendingRollsEnum.values();
        }
        for (BendingRollsEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        bendingRollsEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = BendingRollsEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = BendingRollsEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);
    }

    /**
     * 处理数控切割机
     */
    private void handleType4(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !SkCuttingMachineEnum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        SkCuttingMachineEnum[] anEnums = skCuttingMachineEnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = SkCuttingMachineEnum.values();
        }
        for (SkCuttingMachineEnum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        skCuttingMachineEnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = SkCuttingMachineEnum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = SkCuttingMachineEnum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);

        // 故障状态
        Boolean faultState = SkCuttingMachineEnum.getFaultState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_FAULT + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), faultState);
    }

    /**
     * 处理350t双梁桥式起重机
     */
    private void handleType3(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !SlBridgeCrane350Enum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        SlBridgeCrane350Enum[] anEnums = slBridgeCrane350EnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = SlBridgeCrane350Enum.values();
        }
        for (SlBridgeCrane350Enum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        slBridgeCrane350EnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = SlBridgeCrane350Enum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = SlBridgeCrane350Enum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);
    }

    /**
     * 处理100t双梁桥式起重机
     */
    private void handleType2(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !SlBridgeCrane100Enum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        SlBridgeCrane100Enum[] anEnums = slBridgeCrane100EnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = SlBridgeCrane100Enum.values();
        }
        for (SlBridgeCrane100Enum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        slBridgeCrane100EnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = SlBridgeCrane100Enum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = SlBridgeCrane100Enum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);
    }

    /**
     * 处理60t半龙门桥式起重机
     */
    private void handleType1(DeviceModelHisDO deviceModelHis) {
        // 不存在不执行
        if (ObjectUtil.isEmpty(deviceModelHis) || !BlmBridgeCrane60Enum.checkAllKey(deviceModelHis.getAttr())) {
            return;
        }
        // 设置、更新物模型枚举的标识
        BlmBridgeCrane60Enum[] anEnums = blmBridgeCrane60EnumMap.get(deviceModelHis.getDeviceCode());
        if (ObjectUtil.isEmpty(anEnums)) {
            anEnums = BlmBridgeCrane60Enum.values();
        }
        for (BlmBridgeCrane60Enum en : anEnums) {
            if (en.getModelKey().equals(deviceModelHis.getAttr())) {
                en.setModelAction(deviceModelHis.getAttr(), deviceModelHis.getValue());
            }
        }
        blmBridgeCrane60EnumMap.put(deviceModelHis.getDeviceCode(), anEnums);

        // 运行状态
        Boolean runningState = BlmBridgeCrane60Enum.getRunningState(anEnums);
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), runningState);


        Boolean onlineState = BlmBridgeCrane60Enum.getOnlineState(anEnums);
        //在线状态
        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE + ":" + deviceModelHis.getDeviceCode(),
                deviceModelHis.getDeviceCode(), onlineState);
        //离线状态
//        this.setRunningState(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE + ":" + deviceModelHis.getDeviceCode(),
//                deviceModelHis.getDeviceCode(), !onlineState);
    }

    /**
     * 设置运行状态缓存
     *
     * @param redisKey redisKey
     * @param deviceCode 设备编号
     * @param state    状态
     */
    private void setRunningState(String redisKey,String deviceCode, Boolean state) {
        String runningValue = redisUtil.getStr(redisKey);
        RunningStateCacheVO vo = JSONUtil.toBean(runningValue, RunningStateCacheVO.class);
        if (StrUtil.isEmpty(runningValue)) {
            vo.setDeviceCode(deviceCode);
        }
        if (state) {
            vo.setAction(true);
            // 如果结束时间不存在则不需要设置时间，存在则需要清除并设置开始时间 || 开始时间为空也进行设置
            if (ObjectUtil.isNotEmpty(vo.getEndTime()) || ObjectUtil.isEmpty(vo.getStartTime())) {
                vo.setStartTime(new Date());
                vo.setEndTime(null);
            }
        } else {
            vo.setAction(false);
            vo.setEndTime(new Date());
        }
        redisUtil.set(redisKey, JSONUtil.toJsonStr(vo));
    }
}
