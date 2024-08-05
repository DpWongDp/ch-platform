package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 风险评估任务创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskCreateReqVO extends AssessTaskBaseVO {

    @Schema(description = "风险范围列表")
    @NotNull(message = "风险范围列表不能为空")
    private List<RiskRangeVO> rangeList;
}
