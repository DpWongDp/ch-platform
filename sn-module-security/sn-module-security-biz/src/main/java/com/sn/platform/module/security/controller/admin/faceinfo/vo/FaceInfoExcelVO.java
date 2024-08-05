package com.sn.platform.module.security.controller.admin.faceinfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.security.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人脸信息 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class FaceInfoExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("布控名称")
    private String name;

    @ExcelProperty("任务类型")
    private String taskType;

    @ExcelProperty("人员信息id")
    private String personnelId;

    @ExcelProperty("相似度(0-100)")
    private String similarity;

    @ExcelProperty("告警级别")
    private String alarmLevel;

    @ExcelProperty("告警类型")
    private String alarmType;

    @ExcelProperty("所属人脸组ID")
    private String listId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty(value = "黑名单/白名单", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.GROUP_TYPE)
    private Integer groupType;

    @ExcelProperty("布控开始时间")
    private LocalDateTime startTime;

    @ExcelProperty("布控结束时间")
    private LocalDateTime endTime;

}
