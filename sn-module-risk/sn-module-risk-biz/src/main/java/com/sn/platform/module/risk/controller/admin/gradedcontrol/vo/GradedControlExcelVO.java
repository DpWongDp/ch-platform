package com.sn.platform.module.risk.controller.admin.gradedcontrol.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 风险分级管控 Excel VO
 *
 * @author 广西文船
 */
@Data
public class GradedControlExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("风险级别,1重大风险 2较大风险 3一般风险 4低风险")
    private Integer riskLevel;

    @ExcelProperty("风险范围id")
    private Long rangeId;

    @ExcelProperty("风险范围版本")
    private Integer rangeVersion;

    @ExcelProperty("风险范围名称")
    private String rangeName;

    @ExcelProperty("风险范围类型,1工艺、作业/岗位 2设备设施 3作业活动")
    private Integer rangeType;

    @ExcelProperty("风险对象id")
    private Long objectId;

    @ExcelProperty("风险对象版本")
    private Integer objectVersion;

    @ExcelProperty("风险对象名称")
    private String objectName;

    @ExcelProperty("管控层级和管控措施,以json字符串存储")
    private Map<String, Object> rawData;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
