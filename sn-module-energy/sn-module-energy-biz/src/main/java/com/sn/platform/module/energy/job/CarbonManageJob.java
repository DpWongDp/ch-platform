package com.sn.platform.module.energy.job;

import com.sn.platform.module.energy.service.carbonletout.CarbonLetOutService;
import com.sn.platform.module.energy.service.carbonneutralizeelectricity.CarbonNeutralizeElectricityService;
import com.sn.platform.module.energy.service.carbontarget.CarbonTargetService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 碳管理Job
 * 专门定时处理碳排计算和数据统计
 * @author LLD
 * @date 2024/5/17
 */
@Component
@Slf4j
public class CarbonManageJob {

    private final CarbonLetOutService carbonLetOutService;
    private final CarbonTargetService carbonTargetService;
    private final CarbonNeutralizeElectricityService carbonNeutralizeElectricityService;

    public CarbonManageJob(CarbonLetOutService carbonLetOutService, CarbonTargetService carbonTargetService,
                           CarbonNeutralizeElectricityService carbonNeutralizeElectricityService){
        this.carbonLetOutService = carbonLetOutService;
        this.carbonTargetService = carbonTargetService;
        this.carbonNeutralizeElectricityService = carbonNeutralizeElectricityService;
    }

    /**
     * 碳排放-设备数据生成任务
     * 每3个小时统计一次
     * 0 0 0/3 * * ?
     */
    @XxlJob("carbonLetOutDeviceJob")
    public void carbonLetOutDeviceJob(){
        carbonLetOutService.carbonLetOutDeviceJob();
    }

    /**
     * 碳排放-目标数据生成任务
     * 每3个小时统计一次
     * 0 0 0/3 * * ?
     */
    @XxlJob("carbonLetOutTargetJob")
    public void carbonLetOutTargetJob(){
        carbonTargetService.carbonLetOutTargetJob();
    }

    /**
     * 碳中和-光伏减排\充电减排数据生成任务
     * 每天凌晨1点执行一次，只统计到前一天
     * 0 0 1 1/1 * ?
     */
    @XxlJob("solarPowerAndChargingDataJob")
    public void solarPowerAndChargingDataJob(){
        carbonNeutralizeElectricityService.solarPowerAndChargingDataJob();
    }
}
