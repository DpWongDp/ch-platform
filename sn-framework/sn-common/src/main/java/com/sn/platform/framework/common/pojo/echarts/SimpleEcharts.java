package com.sn.platform.framework.common.pojo.echarts;

import java.io.Serializable;
import java.util.List;

/**
 * 简化的Echarts图表封装格式实体
 */
public class SimpleEcharts implements Serializable {

    private static final long serialVersionUID = -4958962773434853183L;

    private List<String> xAxis;
    private List<Series> yAxis;

    public SimpleEcharts() {
        this.xAxis = xAxis;
    }

    public List<String> getxAxis() {
        return xAxis;
    }

    public void setxAxis(List<String> xAxis) {
        this.xAxis = xAxis;
    }

    public List<Series> getyAxis() {
        return yAxis;
    }

    public void setyAxis(List<Series> yAxis) {
        this.yAxis = yAxis;
    }
}
