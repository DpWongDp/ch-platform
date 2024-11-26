package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/11/21
 */
@Data
public class LeaseAndSaleContractRespBO extends DpScreenRespTemplateBO {

    private List<LeaseContractData> data;

    @Data
    public static class LeaseContractData{

        /**
         * 计划签约数
         */
        private BigDecimal planContractAmount;

        /**
         * 目标达成率
         */
        private BigDecimal contratCountRatioPlan;

        /**
         * 相差数量
         */
        private BigDecimal diff;

        /**
         * 签约数量
         */
        private BigDecimal contractAmount;
    }
}
