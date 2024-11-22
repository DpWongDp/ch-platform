package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 集团园区数量和面积信息响应类
 * @date 2024/11/21
 */
@Data
public class ParkCountAndAreaRespBO extends DpScreenRespTemplateBO {

    private List<ParkCountAndAreaData> data;

    @Data
    public static class ParkCountAndAreaData{

        /**
         * 园区数量
         */
        private Integer parkCount;

        /**
         * 园区总面积
         */
        private BigDecimal parkArea;

        /**
         * 建筑面积
         */
        private BigDecimal parkFloorArea;

    }
}
