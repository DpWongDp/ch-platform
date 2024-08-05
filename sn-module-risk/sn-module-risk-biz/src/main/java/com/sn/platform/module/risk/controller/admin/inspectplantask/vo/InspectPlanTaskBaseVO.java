package com.sn.platform.module.risk.controller.admin.inspectplantask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 检查计划任务 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class InspectPlanTaskBaseVO {

    @Schema(description = "计划编号", example = "9915")
    private Long planId;

    @Schema(description = "年")
    private Integer yearNum;

    @Schema(description = "月")
    private Integer monthNum;

    @Schema(description = "日")
    private Integer dayNum;

    @Schema(description = "时")
    private Integer hourNum;

    @Schema(description = "分")
    private Integer minuteNum;

    @Schema(description = "秒")
    private Integer secondNum;

    @Schema(description = "时间格式化(yyyyMMddHHmmss)")
    private Long timeNum;

    @Schema(description = "定时任务ID", example = "24268")
    private Long jobId;

    @Schema(description = "生成记录ID列表", example = "3588")
    private String recordId;

    @Schema(description = "状态(0未操作，1已经生成记录)")
    private Integer state;

}
