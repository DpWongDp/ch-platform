package com.sn.platform.module.assets.api.driver.model;

import java.io.Serializable;
import java.time.LocalDateTime;


/**
 * 设备数据上报模型
 * */
public class DeviceReportModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 859662167498478434L;
	private String value;
	private LocalDateTime timestamp;
	
	public DeviceReportModel() {
		super();
	}
 
	public DeviceReportModel(String value, LocalDateTime timestamp) {
		super();
		this.value = value;
		this.timestamp = timestamp;
	}
	
	public DeviceReportModel(Builder builder) {
		this.value = builder.value;
		this.timestamp = builder.timestamp ;
	}
	public String getValue() {
		return value;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public static Builder builder(){
		return new Builder();
	}

	public static class Builder{
		protected String value;
		protected LocalDateTime timestamp;

		public Builder value(String value) {
			this.value = value ;
			return this;
		}
 
		public Builder timestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp ;
			return this ;
		}
		
 
		public DeviceReportModel build() {
			return new DeviceReportModel(this);
		}
	}
}
