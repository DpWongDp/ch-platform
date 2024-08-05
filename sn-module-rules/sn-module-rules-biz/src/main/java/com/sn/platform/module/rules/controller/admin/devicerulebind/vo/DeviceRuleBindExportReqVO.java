package com.sn.platform.module.rules.controller.admin.devicerulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 设备规则绑定关系 Excel 导出 Request VO，参数和 DeviceRuleBindPageReqVO 是一致的")
@Data
public class DeviceRuleBindExportReqVO {

    @Schema(description = "设备规则ID", example = "17357")
    private Long deviceRuleId;

    @Schema(description = "设备规则名称", example = "赵六")
    private String deviceRuleName;

    @Schema(description = "规则ID", example = "19582")
    private Long ruleId;

    @Schema(description = "规则名称", example = "王五")
    private String ruleName;

}
