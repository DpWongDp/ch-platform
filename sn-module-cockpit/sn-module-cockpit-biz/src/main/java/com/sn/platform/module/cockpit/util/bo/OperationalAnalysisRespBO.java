package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营信息响应对象
 * @date 2024/11/26
 */
@Data
public class OperationalAnalysisRespBO extends DpScreenRespTemplateBO{

    /**
     * 每月运营情况
     */
    private List<OperationalData> data;

    @Data
    public static class OperationalData{

        /**
         * 应收
         */
        private BigDecimal amount;

        /**
         * 实收
         */
        private BigDecimal receivedAmount;

        /**
         * 月份
         */
        private Integer month;

        /**
         * 年份
         */
        private Integer year;

        /**
         * 收款率(回收率)
         */
        private BigDecimal rate;

    }
}
