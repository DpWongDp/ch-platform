package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 签约指标统计信息响应类
 * @date 2024/11/21
 */
@Data
public class SigningContractRespBO extends DpScreenRespTemplateBO {

    private List<SigningContractData> data;

    @Data
    public static class SigningContractData{

        /**
         * 计划签约数
         */
        private Integer planContractCount;

        /**
         * 目标达成率
         */
        private BigDecimal contratCountRatioPlan;

        /**
         * 相差数量
         */
        private Integer diff;

        /**
         * 签约数量
         */
        private Integer contratCount;
    }

}
