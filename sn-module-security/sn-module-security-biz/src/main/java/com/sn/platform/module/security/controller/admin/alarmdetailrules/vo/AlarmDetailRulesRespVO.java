package com.sn.platform.module.security.controller.admin.alarmdetailrules.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 告警类型接收规则 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmDetailRulesRespVO extends AlarmDetailRulesBaseVO {

    @Schema(description = "规则id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8268")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
