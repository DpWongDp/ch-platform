package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


/**
 * @author wangyusi
 * @version 1.0
 * @description: 获取各业态出租信息响应类
 * @date 2024/11/21
 */
@Data
public class RentedAreaRateRespBO extends DpScreenRespTemplateBO {

    private List<RentedAreaRateData> data;

    @Data
    public static class RentedAreaRateData{

        /**
         * 业态名称
         */
        private String purposeDesc;

        /**
         * 出租率
         */
        private BigDecimal rentedAreaPercentRate;

        /**
         * 总面积
         */
        private BigDecimal areaCovered;

        /**
         * 空置面积
         */
        private BigDecimal emptyArea;

        private BigDecimal rentedAreaW;

        /**
         * 已出租面积
         */
        private BigDecimal rentedArea;

    }
}
