package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import lombok.Data;

import java.util.Date;

/**
 * 报警管理
 * */
@Data
public class DeviceAlarmVO {

	private String eventCode;//事件编号
	private String alarmType;//警报类型
	private String alarmLevel;//报警级别，1：一般报警 ；2：严重报警；3紧急报警
	private Date alarmTime;//报警时间
	private String alarmLocation;//报警位置
	private String alarmDesc;//报警描述
	private Date handleTime;//处理时间
	private String handleResult;//处理结果
	private Integer status;//状态 0未处理 1已处理
	private String startTime;//开始时间
	private String endTime;//结束时间
	private String value;//用能预警值
	private String url;//安防报警录像回放url
	private String alarmPicture;//报警图片
	private String categoryName;//系统名称

}
