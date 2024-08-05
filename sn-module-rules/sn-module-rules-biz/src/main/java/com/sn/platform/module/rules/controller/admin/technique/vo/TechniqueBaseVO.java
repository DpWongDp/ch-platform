package com.sn.platform.module.rules.controller.admin.technique.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 生产工艺 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TechniqueBaseVO {

    @Schema(description = "工程编号")
    private String code;

    @Schema(description = "工程名称", example = "赵六")
    private String name;

    @Schema(description = "工程种类")
    private String projectCategoryCode;

    @Schema(description = "经营订单编号")
    private String orderCode;

    @Schema(description = "经营订单名称", example = "李四")
    private String orderName;

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "王五")
    private String planDetailName;

    @Schema(description = "计划审核状态", example = "2")
    private String approvalStatus;

    @Schema(description = "计划执行状态", example = "1")
    private String planDetailStatus;

    @Schema(description = "机位号")
    private String seatCode;

    @Schema(description = "管段号")
    private String pipeCode;

    @Schema(description = "管节号")
    private String pipeJointCode;

    @Schema(description = "关联工序")
    private String projectTechnology;

    @Schema(description = "关联设备名称（多个）", example = "芋艿")
    private String correlationDeviceName;

    @Schema(description = "计划开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "计划完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "实际开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime respStartTime;

    @Schema(description = "实际完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime respEndTime;

    @Schema(description = "周期（天）")
    private Integer cycle;

    @Schema(description = "责任人", example = "赵六")
    private String respUserName;

    @Schema(description = "责任部门")
    private String responsibleDept;

    @Schema(description = "主物量名称")
    private String mainVolumeFlag;

    @Schema(description = "关联设备id（多个）", example = "8672")
    private String correlationDeviceId;

}
