package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 转化漏斗响应对象
 * @date 2024/11/27
 */
@Data
public class ConversionFunnelRespBO extends DpScreenRespTemplateBO{

    /**
     * 转化漏斗信息详情
     */
    private List<FunnelData> data;

    @Data
    public static class FunnelData{
        /**
         * 潜在客户数
         */
        private Integer clud;

        /**
         * 意向客户数
         */
        private Integer intention;

        /**
         * 协议数量
         */
        private Integer subscribe;

        /**
         * 签订数
         */
        private Integer contract;

        /**
         * 意向率
         */
        private BigDecimal intentionRatioClud;

        /**
         * 协议率
         */
        private BigDecimal subscribeRatioIntention;

        /**
         * 签订率
         */
        private BigDecimal contractRatioSubscribe;
    }

}
