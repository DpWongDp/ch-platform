package com.sn.platform.module.cockpit.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Description:
 * @Author: wenyan
 * @Date: 2025/11/1 18:09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EChartsVO {

    private XAxis xAxis;
    private YAxis yAxis;
    private List<Series> series;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class XAxis {
        private String type;
        private List<String> data;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class YAxis {
        private String type;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Series {
        private String type;
        private List<BigDecimal> data;
    }
}