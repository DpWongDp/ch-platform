package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用能预警配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class WarningConfigBaseVO {

    @Schema(description = "策略编号")
    private String strategyCode;

    @Schema(description = "策略名称", example = "张三")
    private String strategyName;

    @Schema(description = "能源类型,1电 2水", example = "1")
    private Integer energyType;

    @Schema(description = "是否启用,0未启用 1已启用")
    private Integer enable;

    @Schema(description = "监测类型,month:月", example = "1")
    private String monitorType;
    @Schema(description = "备注", example = "1")
    private String remarks;
}
