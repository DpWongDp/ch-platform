package com.sn.platform.module.security.controller.admin.trafficrecord.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.security.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 通行记录 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class TrafficRecordExcelVO {

    @ExcelProperty("人员姓名")
    private String personName;

    @ExcelProperty(value = "人员类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRAFFIC_USER_TYPE)
    private Integer userType;

    @ExcelProperty("所属部门")
    private String personDept;

    @ExcelProperty(value = "进出类型（0出 1进）", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.IN_AND_OUT_TYPE)
    private Integer inAndOutType;

    @ExcelProperty("通行时间")
    private LocalDateTime eventTime;

    @ExcelProperty("通行位置")
    private String crossPlace;

    @ExcelProperty("抓拍图片url")
    private String picUri;

    @ExcelProperty("事件名称")
    private String eventName;

    @ExcelProperty("门禁点位置")
    private String doorName;

    @ExcelProperty("事件日期")
    private String eventDate;

}
