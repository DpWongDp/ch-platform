package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险评估任务-风险清单 Excel VO
 *
 * @author 广西文船
 */
@Data
public class AssessTaskRiskExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("风险评估任务id")
    private Long assessTaskId;

    @ExcelProperty("风险清单id")
    private Long riskId;

    @ExcelProperty("风险清单版本")
    private Integer riskVersion;

    @ExcelProperty("风险清单类型，1风险范围 2风险对象 3风险清单")
    private Integer riskType;

    @ExcelProperty("发派人id")
    private Long dispatcherId;

    @ExcelProperty("发派人名称")
    private String dispatcherName;

    @ExcelProperty("流程id")
    private String instanceId;

    @ExcelProperty("流程状态")
    private Integer state;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
