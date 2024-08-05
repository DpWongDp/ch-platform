package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 黑白名单管理 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class BlacklistWhitelistExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("抓拍照片")
    private String photoUrl;

    @ExcelProperty("分组名称")
    private String groupName;

    @ExcelProperty("事件编码")
    private String alarmEventCode;

    @ExcelProperty("事件名称")
    private String alarmEventName;

    @ExcelProperty("告警类型 ID")
    private String alarmType;

    @ExcelProperty("告警类型名称")
    private String alarmTypeName;

    @ExcelProperty("event_alarm 记录 ID ")
    private String alarmRecordId;

    @ExcelProperty("事件 ID")
    private Long alarmEventId;

    @ExcelProperty("姓名")
    private String name;

    @ExcelProperty("性别(male,female,unknown)")
    private String gender;

    @ExcelProperty("手机号")
    private String phone;

    @ExcelProperty("证件类型(idCard,other)")
    private String idCardType;

    @ExcelProperty("证件号码")
    private String idCard;

    @ExcelProperty("单位")
    private String workUnit;

    @ExcelProperty("部门")
    private String dept;

    @ExcelProperty("岗位")
    private String job;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
