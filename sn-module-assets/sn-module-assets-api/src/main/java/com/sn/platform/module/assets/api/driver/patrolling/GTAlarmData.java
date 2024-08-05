package com.sn.platform.module.assets.api.driver.patrolling;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GTAlarmData {
    //id
    private Integer id;
    //报警类型
    private String alarmType;
    //报警地点
    private String alarmPlace;
    //报警内容
    private String alarmContent;
    //报警时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime alarmTime;
    //部门号（外键部门表）
    private String departMentNumber;
    //巡检记录ID（外键巡检记录表）
    private Integer dataId;
    //通知手机号
    private String alarmPhone;
    //处理结果
    private String alarmResult;
    //处理进度标记
    private Integer alarmFlag;
}
