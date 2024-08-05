package com.sn.platform.module.knowl.controller.admin.incident.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.knowl.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全知识事故案例库 Excel VO
 *
 * @author 广西文船
 */
@Data
public class IncidentExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("事故名称")
    private String name;

    @ExcelProperty("案例编号")
    private String code;

    @ExcelProperty("发生时间")
    private LocalDateTime happenTime;

    @ExcelProperty(value = "事故类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.KNOWL_INCIDENT_TYPE)
    private Integer incidentType;

    @ExcelProperty(value = "事故等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.KNOWL_INCIDENT_LEVEL)
    private Integer incidentLevel;

    @ExcelProperty("附件Url")
    private String fileUrl;

    @ExcelProperty("事故描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
