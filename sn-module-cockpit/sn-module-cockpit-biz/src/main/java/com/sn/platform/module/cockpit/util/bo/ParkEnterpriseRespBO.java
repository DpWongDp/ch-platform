package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 企业信息响应类
 * @date 2024/11/25
 */
@Data
public class ParkEnterpriseRespBO extends DpScreenRespTemplateBO{

    private List<EnterpriseData> data;

    @Data
    public static class EnterpriseData{

        /**
         * 退园企业数
         */
        private Integer outCount;

        /**
         * 在园企业数
         */
        private Integer enterpriseCount;

        /**
         * 入驻企业数
         */
        private Integer inCount;

        /**
         * 企业流失率
         */
        private BigDecimal rate;

    }
}
