package com.sn.platform.module.building.controller.admin.depreciationrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产折旧处置记录新增/修改 Request VO")
@Data
public class DepreciationRecordSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27603")
    private String id;

    @Schema(description = "处置单编号")
    private String code;

    @Schema(description = "处置金额")
    private BigDecimal total;

    @Schema(description = "处置原因", example = "不香")
    private String reason;

    @Schema(description = "登记人")
    private Long registrant;

    @Schema(description = "登记时间")
    private LocalDateTime registerTime;

    @Schema(description = "状态(0待审批,1审批通过,2审批驳回)", example = "1")
    private Integer status;

    @Schema(description = "审批人ID")
    private Long approver;

    @Schema(description = "审批人姓名", example = "芋艿")
    private String approverName;

    @Schema(description = "资产ID(逗号分隔)")
    private String accounts;

    @Schema(description = "审批时间")
    private LocalDateTime approveTime;

    @Schema(description = "审批备注")
    private String approveRemarks;
}