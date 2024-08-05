package com.sn.platform.module.assets.job;

import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * @author lg
 * @description 新增气象站环境的数据
 * @date 2024/3/08 10:23
 */
@Component
@Slf4j
public class InsertWeaterDataJob {
    @Resource
    private DeviceModelHisService modelHisService;

    @XxlJob("insertWeaterDataJob")
    public void insertWeaterDataJob(){
        try {
            modelHisService.insertWeatherDataJob(true);
        }catch (Exception e){
            e.printStackTrace();
            log.error("新增气象站环境的数据失败！！");
        }
    }
}
