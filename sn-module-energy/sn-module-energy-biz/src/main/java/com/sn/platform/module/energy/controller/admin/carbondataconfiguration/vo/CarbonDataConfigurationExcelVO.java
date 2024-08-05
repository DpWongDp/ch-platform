package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 碳数据配置关联 Excel VO
 *
 * @author 广西文船
 */
@Data
public class CarbonDataConfigurationExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("适用时间")
    @JSONField(format = "yyyy-MM")
    @JsonFormat(pattern = "yyyy-MM", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM")
    private Date appliyTime;

    @ExcelProperty("能源名称")
    private String name;

    @ExcelProperty("拆标准煤")
    private String standardCoal;

    @ExcelProperty("碳排因子（二氧化碳）")
    private String carbonDioxide;

    @ExcelProperty("碳排系数")
    private String carbonCoefficient;

    @ExcelProperty("启停状态(0关闭,1启动)")
    private Integer status;

    @ExcelProperty("能源类型(1水表,2电表)")
    private Integer type;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
