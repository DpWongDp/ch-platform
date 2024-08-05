package com.sn.platform.framework.common.pojo.echarts;

import lombok.Builder;
import lombok.experimental.Tolerate;

import java.util.List;
import java.util.Map;

@Builder
public class Legend {
	
	@Tolerate
	public Legend() {
	}
	
	private List<String> data;
	private String top;
	private String right;
	private String orient;
	private Map<String, Object> textStyle;
	
	public List<String> getData() {
		return data;
	}
	
	public void setData(List<String> data) {
		this.data = data;
	}
	
	public String getTop() {
		return top;
	}
	
	public void setTop(String top) {
		this.top = top;
	}
	
	public String getRight() {
		return right;
	}
	
	public void setRight(String right) {
		this.right = right;
	}
	
	public String getOrient() {
		return orient;
	}
	
	public void setOrient(String orient) {
		this.orient = orient;
	}
	
	public Map<String, Object> getTextStyle() {
		return textStyle;
	}
	
	public void setTextStyle(Map<String, Object> textStyle) {
		this.textStyle = textStyle;
	}
}
