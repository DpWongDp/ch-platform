package com.sn.platform.framework.common.pojo.echarts;

import lombok.Builder;
import lombok.experimental.Tolerate;

import java.util.List;
import java.util.Map;
@Builder
public class YAxis {

	@Tolerate
	public YAxis(){}
	private String type;
	private List<String> data;
	private String name;
	private Map<String, Object> nameTextStyle;
	private Map<String, Object> axisLabel;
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
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Map<String, Object> getNameTextStyle() {
		return nameTextStyle;
	}
	
	public void setNameTextStyle(Map<String, Object> nameTextStyle) {
		this.nameTextStyle = nameTextStyle;
	}
	
	public Map<String, Object> getAxisLabel() {
		return axisLabel;
	}
	
	public void setAxisLabel(Map<String, Object> axisLabel) {
		this.axisLabel = axisLabel;
	}
	
	public Boolean getBoundaryGap() {
		return boundaryGap;
	}
	
	public void setBoundaryGap(Boolean boundaryGap) {
		this.boundaryGap = boundaryGap;
	}
}
