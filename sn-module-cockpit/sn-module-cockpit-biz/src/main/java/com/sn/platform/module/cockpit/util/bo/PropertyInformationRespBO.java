package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 物业运营-租赁信息接口响应类
 * @date 2024/11/22
 */
public class PropertyInformationRespBO extends DpScreenRespTemplateBO {

    /**
     * 物业运营信息
     */
    private PropertyData data;

    @Data
    public static class PropertyData{

        /**
         * 租赁统计指标
         */
        private List<Summary> summary;

        private List<Object> signData;

        private List<Object> terminationData;

        @Data
        public static class Summary{

            private Integer rentaledContractCount;

            /**
             * 需要用“new”接收
             */
            private Integer newCount;

            private BigDecimal terminationArea;

            private BigDecimal rentaledArea;

            private Integer renewal;

            private BigDecimal renewalArea;

            private Integer terminationCount;

            private BigDecimal increase;

            private BigDecimal newArea;
        }
    }

}
