package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工程项目投资情况响应对象
 * @date 2024/11/22
 */
@Data
public class ProjectInvestmentRespBO extends ProjectManagementTemplateBO {

    /**
     * 投资情况
     */
    private InvestmentData data;

    @Data
    public static class InvestmentData{

        private BigDecimal allInvestTotal;

        private String allRadio;

        private BigDecimal allCumulativeInvestTotal;

        private BigDecimal allImmatureInvestTotal;

        private List<Object> list;

        private List<Object> radioList;

    }
}
