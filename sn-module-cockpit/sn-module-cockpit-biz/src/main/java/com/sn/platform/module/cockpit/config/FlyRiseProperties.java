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
     * 获取在园企业数信息
     */
    private String parkEnterpriseUrl;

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

    /**
     * 获取租赁指标(合同数信息、面积信息)
     */
    private String propertyInformationUrl;

    /**
     * 获取工程项目完成情况(工程项目总数、已完成数、未完成数)
     */
    private String projectCompleteUrl;

    /**
     * 获取工程项目逾期情况(工程项目总数、已逾期数、未逾期数)
     */
    private String projectOverdueUrl;

    /**
     * 获取工程项目投资情况(计划投资总额、已完成数、未完成数)
     */
    private String projectInvestmentUrl;

    /**
     * 获取土地空间(土地类型、地块数、面积数)
     */
    private String landUrl;

    /**
     * 获取运营分析信息(本月应收、本月实收、累计应收、累计实收)
     */
    private String operationalAnalysisUrl;

    /**
     * 获取转化漏斗信息(潜在客户、意向客户、协议数量、签约数量及其对应转化率)
     */
    private String conversionFunnelUrl;

    /**
     * 获取房源流转信息(本年流转率、上年流转率、本年平均计租率、本年出租率、空置面积、本年计租均价)
     */
    private String turnoverRateUrl;

    /**
     * 获取管理费信息(应收、实收)
     */
    private String managerDetailUrl;

}
