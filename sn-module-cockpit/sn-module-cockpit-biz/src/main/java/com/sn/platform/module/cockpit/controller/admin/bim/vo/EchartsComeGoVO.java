package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import com.sn.platform.framework.common.pojo.echarts.*;

import java.util.List;

public class EchartsComeGoVO {
	private Title title;
	private XAxis xAxis;
	private YAxis yAxis;
	private Legend legend;
	private List<Series> series;
	private Double total;
	
	
	public Title getTitle() {
		return title;
	}
	public void setTitle(Title title) {
		this.title = title;
	}
	public XAxis getxAxis() {
		return xAxis;
	}
	public void setxAxis(XAxis xAxis) {
		this.xAxis = xAxis;
	}
	public YAxis getYAxis() {
		return yAxis;
	}
	public void setYAxis(YAxis yAxis) {
		this.yAxis = yAxis;
	}
	public Legend getLegend() {
		return legend;
	}
	public void setLegend(Legend legend) {
		this.legend = legend;
	}
	public List<Series> getSeries() {
		return series;
	}
	public void setSeries(List<Series> series) {
		this.series = series;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
}
