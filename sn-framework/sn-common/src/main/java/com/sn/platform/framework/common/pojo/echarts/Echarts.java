package com.sn.platform.framework.common.pojo.echarts;

import lombok.experimental.SuperBuilder;
import lombok.experimental.Tolerate;

import java.io.Serializable;
import java.util.List;
@SuperBuilder
public class Echarts implements Serializable {
	private static final long serialVersionUID  = 1L;
	@Tolerate
	public Echarts(){}
	private Title title;
	private XAxis xAxis;
	private YAxis yAxis;
	private Legend legend;
	private List<Series> series;
	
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
	
	public YAxis getyAxis() {
		return yAxis;
	}
	
	public void setyAxis(YAxis yAxis) {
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
}
