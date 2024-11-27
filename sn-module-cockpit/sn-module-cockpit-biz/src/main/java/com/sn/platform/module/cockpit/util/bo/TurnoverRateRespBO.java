package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 获取房源流转信息响应对象
 * @date 2024/11/27
 */
@Data
public class TurnoverRateRespBO extends DpScreenRespTemplateBO{

    /**
     * 房屋流转详细信息
     */
    private List<TurnoverData> data;

    @Data
    public static class TurnoverData{

        /**
         * 上年流转率(已乘100)
         */
        private BigDecimal lastRate;

        /**
         * 本年流转率(已乘100)
         */
        private BigDecimal currentRate;

        /**
         * 本年平均计租率(已乘100)
         */
        private BigDecimal averageRentedAreaRate;

        /**
         * 本年出租率(已乘100)
         */
        private BigDecimal rentedAreaRate;

        /**
         * 空置面积
         */
        private BigDecimal emptyArea;

        /**
         * 本年计租均价
         */
        private BigDecimal averagePrice;

    }
}
