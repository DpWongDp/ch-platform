package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险评估任务 Excel VO
 *
 * @author 广西文船
 */
@Data
public class AssessTaskExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("风险清单名称")
    private String name;

    @ExcelProperty("应用年度")
    private LocalDateTime year;

    @ExcelProperty("截至提交时间")
    private LocalDateTime commitTime;

    @ExcelProperty("流程Id")
    private String instanceId;

    @ExcelProperty("流程状态")
    private Integer state;

    @ExcelProperty("排序字段")
    private Integer indexSort;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
