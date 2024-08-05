package com.sn.platform.module.assets.controller.admin.productplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产计划 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class ProductPlanExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工艺类型（参考process_type）")
    private Integer processType;

    @ExcelProperty("工程名称")
    private String projectName;

    @ExcelProperty("计划名称")
    private String planName;

    @ExcelProperty("关联设备产品类型（逗号分割）")
    private String productCodes;

    @ExcelProperty("物量类型")
    private String quantityType;

    @ExcelProperty("计划产量")
    private String plannedOutput;

    @ExcelProperty("已完成")
    private String finish;

    @ExcelProperty("待完成")
    private String toFinish;

    @ExcelProperty("生产进度")
    private String productProgress;

    @ExcelProperty("时间进度")
    private String timeProgress;

    @ExcelProperty("计划周期")
    private Integer planCycle;

    @ExcelProperty("计划周期开始时间")
    private LocalDateTime planCycleBeginTime;

    @ExcelProperty("计划周期结束时间")
    private LocalDateTime planCycleEndTime;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
