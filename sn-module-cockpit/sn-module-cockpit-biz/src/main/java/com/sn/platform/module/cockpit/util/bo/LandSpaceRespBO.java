package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/11/22
 */
@Data
public class LandSpaceRespBO extends DpScreenRespTemplateBO{

    /**
     * 土地空间信息
     */
    private List<LandData> data;

    @Data
    public static class LandData{

        /**
         * 地块数
         */
        private Integer count;

        /**
         * 面积数
         */
        private BigDecimal sum;

        /**
         * 地块名称
         */
        private String landNatureName;

        /**
         * 地块编码
         */
        private String landNatureCode;

    }
}
