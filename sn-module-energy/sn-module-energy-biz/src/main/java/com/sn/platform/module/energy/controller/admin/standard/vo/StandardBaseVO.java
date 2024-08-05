package com.sn.platform.module.energy.controller.admin.standard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 基准值配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class StandardBaseVO {

    @Schema(description = "基准名称", example = "芋艿")
    private String standardName;

    @Schema(description = "基准值")
    private Double standardValue;

    @Schema(description = "基准单位")
    private String unit;

    @Schema(description = "启用状态", example = "2")
    private int status;

    @Schema(description = "备注")
    private String remarks;
    @Schema(description = "时间类型", example = "2")
    private Integer timeType;

    @Schema(description = "基准值统计对象", example = "2")
    private Integer standardType;
    /**
     * 基准值类型(standard_child_type)
     */
    private Integer standardChildType;
}
