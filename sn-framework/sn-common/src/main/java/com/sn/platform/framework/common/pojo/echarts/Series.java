package com.sn.platform.framework.common.pojo.echarts;

import lombok.Builder;
import lombok.experimental.Tolerate;

import java.util.List;
@Builder
public class Series {

	private String name;
	private List<?> data;
	private String type;

	@Tolerate
	public Series(){}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<?> getData() {
		return data;
	}
	public void setData(List<?> data) {
		this.data = data;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	
}
