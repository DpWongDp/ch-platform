package com.sn.platform.module.security.controller.admin.alarm.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.security.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全管理告警 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class AlarmDtEventExcelVO {

    @ExcelProperty("告警规则")
    private String alarmRules;


    @ExcelProperty("关联工艺")
    private String relatedProcesses;

    @ExcelProperty("触发属性")
    private String triggerAttr;

    @ExcelProperty("属性单位")
    private String attrUnit;

    @ExcelProperty("告警数值")
    private String alarmValue;

    @ExcelProperty("触发条件")
    private String triggerCon;

    @ExcelProperty(value = "一体化平台确认" , converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PLAT_CONFIRM)
    private Boolean platConfirm;

    @ExcelProperty(value = "低碳平台确认", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.DT_CONFIRM)
    private Boolean dtConfirm;

    @ExcelProperty("设备规则引擎告警类型")
    private String deAlarmType;

    @ExcelProperty("id")
    private String id;

    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @ExcelProperty(value ="告警等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ALARM_LEVEL)
    private String alarmLevel;

    @ExcelProperty("事件编码")
    private String eventCode;

    @ExcelProperty("设备id")
    private String deviceId;

    @ExcelProperty("设备code")
    private String deviceCode;

    @ExcelProperty(value ="是否生成工单 true转换成1，false转换成0", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.IS_ORDER)
    private Byte isOrder;

    @ExcelProperty(value ="是否误报 1正常 2误报", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.IS_FALSE)
    private Integer isFalse;

    @ExcelProperty("处理人")
    private String handlerId;

    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @ExcelProperty("处理结果")
    private String handleResult;

    @ExcelProperty("告警地点")
    private String alarmAddress;

    @ExcelProperty("创建人")
    private String createBy;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("告警描述")
    private String alarmDesc;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("告警图片URL")
    private String photoUrl;

    @ExcelProperty("流程id")
    private String flowId;

    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty(value ="工单类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ORDER_TYPE)
    private Integer orderType;

    @ExcelProperty("工单名称")
    private String orderName;

    @ExcelProperty("处理图片URL")
    private String handleUrl;

    @ExcelProperty("设备位置")
    private String devicePlace;

    @ExcelProperty( "录像回放地址")
    private String videoBackUrl;

    @ExcelProperty("第三方标识")
    private String deviceNameEn;

    @ExcelProperty(value ="处理方式（0人工处理 1仅做记录）", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.DEAL_TYPE)
    private Integer dealType;

}
