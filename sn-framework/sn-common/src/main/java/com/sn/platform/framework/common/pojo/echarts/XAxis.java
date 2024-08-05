package com.sn.platform.framework.common.pojo.echarts;

import lombok.Builder;
import lombok.experimental.Tolerate;

import java.util.List;

@Builder
public class XAxis {

	@Tolerate
	public XAxis(){}

	private String type;
	private List<String> data;
	private AxisLabel axisLabel;
	/**
	 * 坐标轴两边留白策略，类目轴和非类目轴的设置和表现不一样。
	 */
	private Boolean boundaryGap;
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	
	public List<String> getData() {
		return data;
	}
	
	public void setData(List<String> data) {
		this.data = data;
	}
	
	public AxisLabel getAxisLabel() {
		return axisLabel;
	}
	
	public void setAxisLabel(AxisLabel axisLabel) {
		this.axisLabel = axisLabel;
	}
	
	public Boolean getBoundaryGap() {
		return boundaryGap;
	}
	
	public void setBoundaryGap(Boolean boundaryGap) {
		this.boundaryGap = boundaryGap;
	}
}
