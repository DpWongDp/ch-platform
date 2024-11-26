package com.sn.platform.module.cockpit.util.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 物业运营-租赁信息接口响应类
 * @date 2024/11/22
 */
@Data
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

            /**
             * 生效中的合同数
             */
            private Integer rentaledContractCount;

            /**
             * 本年新签数
             * 需要用“new”接收
             */
            @JsonProperty("new")
            private Integer newCount;

            /**
             * 本年新签面积
             */
            private BigDecimal newArea;

            /**
             * 本年退租数
             */
            private Integer terminationCount;

            /**
             * 本年退租面积
             */
            private BigDecimal terminationArea;

            /**
             * 本年续签数
             */
            private Integer renewal;

            /**
             * 本年续签面积
             */
            private BigDecimal renewalArea;

            /**
             * 已出租面积
             */
            private BigDecimal rentaledArea;

            /**
             * 本年签约面积增长率
             */
            private BigDecimal increase;

        }
    }

}
