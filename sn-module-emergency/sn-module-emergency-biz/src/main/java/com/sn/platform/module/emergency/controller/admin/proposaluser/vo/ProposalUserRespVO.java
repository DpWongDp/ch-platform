package com.sn.platform.module.emergency.controller.admin.proposaluser.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 应急预案关联人员 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalUserRespVO extends ProposalUserBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10875")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
