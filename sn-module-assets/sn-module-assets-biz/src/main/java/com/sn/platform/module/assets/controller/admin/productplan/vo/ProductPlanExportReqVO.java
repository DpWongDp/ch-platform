package com.sn.platform.module.assets.controller.admin.productplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产计划 Excel 导出 Request VO，参数和 ProductPlanPageReqVO 是一致的")
@Data
public class ProductPlanExportReqVO {

    @Schema(description = "工艺类型（参考process_type）", example = "1")
    private Integer processType;

    @Schema(description = "工艺类型列表查询", example = "1")
    private  List<Integer> processTypes;

    @Schema(description = "工程名称", example = "赵六")
    private String projectName;

    @Schema(description = "计划名称", example = "赵六")
    private String planName;

    @Schema(description = "关联设备产品类型（逗号分割）")
    private String productCodes;

    @Schema(description = "物量类型", example = "1")
    private String quantityType;

    @Schema(description = "计划产量")
    private String plannedOutput;

    @Schema(description = "已完成")
    private String finish;

    @Schema(description = "待完成")
    private String toFinish;

    @Schema(description = "生产进度")
    private String productProgress;

    @Schema(description = "时间进度")
    private String timeProgress;

    @Schema(description = "计划周期")
    private Integer planCycle;

    @Schema(description = "计划周期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] planCycleBeginTime;

    @Schema(description = "计划周期结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] planCycleEndTime;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "实际周期开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] actualBeginTime;

    @Schema(description = "实际周期结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] actualEndTime;

    @Schema(description = "是否宏观查询", example = "1")
    private Boolean isMacro;

}
