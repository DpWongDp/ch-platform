package com.sn.platform.module.assets.job;

import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.deviceruntime.DeviceRunTimeTypeEnum;
import com.sn.platform.module.assets.service.deviceruntime.DeviceRunTimeService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 设备运行时长统计Job
 * 固定时间执行，五分钟执行一次
 * @author LLD
 * @date 2024/3/18
 */
@Component
@Slf4j
public class DeviceRunTimeJob {

    private final DeviceRunTimeService deviceRunTimeService;
    private final RedisUtil redisUtil;

    @SuppressWarnings("ALL")
    public DeviceRunTimeJob(DeviceRunTimeService deviceRunTimeService, RedisUtil redisUtil){

        this.deviceRunTimeService = deviceRunTimeService;
        this.redisUtil = redisUtil;
    }

    @XxlJob("countDeviceRunTime")
    public void countDeviceRunTime(){
        log.info("---------------开始执行生产设备运行时长统计Job--------------");
        //处理在线状态数据
        List<String> onlineList = redisUtil.getValueByPrefix(RedisKeyConstants.RUN_TIME_DEVICE_ONLINE);
        deviceRunTimeService.handleAllData(onlineList, DeviceRunTimeTypeEnum.online.name());

        //处理离线状态数据
//        List<String> offlineList = redisUtil.getValueByPrefix(RedisKeyConstants.RUN_TIME_DEVICE_OFFLINE);
//        deviceRunTimeService.handleAllData(offlineList, DeviceRunTimeTypeEnum.offline.name());

        //处理故障状态数据
        List<String> faultList = redisUtil.getValueByPrefix(RedisKeyConstants.RUN_TIME_DEVICE_FAULT);
        deviceRunTimeService.handleAllData(faultList, DeviceRunTimeTypeEnum.fault.name());

        //处理运行状态数据
        List<String> runningList = redisUtil.getValueByPrefix(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING);
        deviceRunTimeService.handleAllData(runningList, DeviceRunTimeTypeEnum.running.name());

        log.info("---------------结束执行生产设备运行时长统计Job--------------");
    }



}
