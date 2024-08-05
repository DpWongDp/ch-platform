package com.sn.platform.module.emergency.job;

import com.sn.platform.module.emergency.service.drilllogs.DrillLogsService;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

@Component
public class EmergencyJob {
    @Resource
    private DrillLogsService drillLogsService;
    @XxlJob("emergencyJob")
    public void emergencyMonthJob() {
    try {
        Boolean booleans=drillLogsService.createDrillLogsByJob();
    }catch (Exception e){
        e.printStackTrace();
    }
    }
}
