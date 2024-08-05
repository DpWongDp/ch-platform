package com.sn.platform.module.assets.job;

import com.sn.platform.module.assets.service.productplan.ProductPlanService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * @author ZHH
 * @description 同步生产计划工艺
 * @date 2024/1/29 10:23
 */
@Component
@Slf4j
public class UpdateProductPlanJob {

    @Resource
    private ProductPlanService productPlanService;

    @XxlJob("updateProductPlanJob")
    public void updateProductPlanJob(){
        try {
            productPlanService.updateProductPlanJob(null);
        }catch (Exception e){
            e.printStackTrace();
            log.error("生产工艺流程数据！！");
        }
    }
}
