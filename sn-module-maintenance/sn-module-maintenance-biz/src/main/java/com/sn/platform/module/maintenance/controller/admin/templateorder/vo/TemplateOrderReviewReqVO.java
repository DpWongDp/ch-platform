package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 审核工单 Request VO")
@Data
public class TemplateOrderReviewReqVO {
    @Schema(description = "工单id")
    @NotNull(message = "主键不能为空")
    private String id;
    @Schema(description = "审核意见")
    private String reason;
    @Schema(description = "    负责人/审批人参数字段")
    private String assignsId;
}
