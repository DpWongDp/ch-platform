package com.sn.platform.module.rules.controller.admin.ruleexecute.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 规则配置执行记录 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleExecuteRespVO extends RuleExecuteBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1809")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
