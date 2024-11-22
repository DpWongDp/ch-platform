package com.sn.platform.module.cockpit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企端接口路径配置类
 * @date 2024/11/21
 */
@Data
@Component
@ConfigurationProperties(prefix = "fly-rise")
public class FlyRiseProperties {

    /**
     * 基础路径
     */
    private String baseUrl;

    /**
     * 获取集团基础信息(园区数量、建筑面积、园区总面积)
     */
    private String parkCountAndAreaUrl;

    /**
     * 获取各业态出租信息(已出租面积、未出租面积、总面积)
     */
    private String rentedAreaRateUrl;

    /**
     * 获取签约指标(已签约数、计划签约数)
     */
    private String signingContractCountUrl;

    /**
     * 获取租赁合同指标(已完成数、计划完成数)
     */
    private String leaseContractAmountUrl;

    /**
     * 获取销售合同指标(已完成数、计划完成数)
     */
    private String saleContractAmountUrl;

}
