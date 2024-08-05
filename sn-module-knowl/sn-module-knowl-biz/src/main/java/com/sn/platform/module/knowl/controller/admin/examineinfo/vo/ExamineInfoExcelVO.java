package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 培训考试计划 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ExamineInfoExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("考试名称")
    private String name;

    @ExcelProperty("考试类型")
    private Integer type;

    @ExcelProperty("考试开始时间")
    private LocalDateTime startTime;

    @ExcelProperty("考试结束时间")
    private LocalDateTime endTime;

    @ExcelProperty("组织部门Id")
    private Long deptId;

    @ExcelProperty("试卷Id")
    private Long papersId;

    @ExcelProperty("发布状态，0未发布 1已发布 ")
    private Integer publishState;

    @ExcelProperty("考核状态，0未开始 1进行中 2已结束")
    private Integer examineState;

    @ExcelProperty("考试总人数")
    private Integer peopleTotal;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
