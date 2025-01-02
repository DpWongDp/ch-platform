package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;


@ToString(callSuper = true)
public class AlarmChartRespDTO {
    private String title;
    @Schema(description = "x轴")
    private Axis xAxis;
    private Axis yAxis;
    private Object legend;
    @Schema(description = "y轴")
    private List<Series> series;

    @Data
    public static class Axis {
        private String type;
        private List<String> data;
    }

    @Data
    public static class Series {
        private String name;
        private List<Long> data;
        private String type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Axis getxAxis() {
        return xAxis;
    }

    public void setXAxis(Axis xAxis) {
        this.xAxis = xAxis;
    }

    public Axis getyAxis() {
        return yAxis;
    }

    public void setYAxis(Axis yAxis) {
        this.yAxis = yAxis;
    }

    public Object getLegend() {
        return legend;
    }

    public void setLegend(Object legend) {
        this.legend = legend;
    }

    public List<Series> getSeries() {
        return series;
    }

    public void setSeries(List<Series> series) {
        this.series = series;
    }
}

