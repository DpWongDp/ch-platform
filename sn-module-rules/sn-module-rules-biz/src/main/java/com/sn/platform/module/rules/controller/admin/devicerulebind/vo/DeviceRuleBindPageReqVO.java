package com.sn.platform.module.rules.controller.admin.devicerulebind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备规则绑定关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRuleBindPageReqVO extends PageParam {

    @Schema(description = "设备规则ID", example = "17357")
    private Long deviceRuleId;

    @Schema(description = "设备规则名称", example = "赵六")
    private String deviceRuleName;

    @Schema(description = "规则ID", example = "19582")
    private Long ruleId;

    @Schema(description = "规则名称", example = "王五")
    private String ruleName;

}
