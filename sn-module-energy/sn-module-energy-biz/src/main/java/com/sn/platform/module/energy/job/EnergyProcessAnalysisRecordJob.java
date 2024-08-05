package com.sn.platform.module.energy.job;

import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EnergyProcessAnalysisRecordJob {

    @XxlJob("energyProcessAnalysisRecordJob")
    public void execute() {
    }
}
