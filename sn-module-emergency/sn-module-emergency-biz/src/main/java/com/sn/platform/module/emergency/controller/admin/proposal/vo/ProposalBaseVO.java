package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 应急预案管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProposalBaseVO {

    @Schema(description = "文件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "指挥长id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26010")
    @NotNull(message = "指挥长id不能为空")
    private Long majorPeopleId;

    @Schema(description = "指挥长电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "指挥长电话不能为空")
    private String majorPeopleTel;

    @Schema(description = "采取措施")
    private String measures;

    @Schema(description = "应急预案编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3607")
    @NotNull(message = "应急预案编号不能为空")
    private String emergencyProposalCode;

    @Schema(description = "应急预案名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "应急预案名称不能为空")
    private String emergencyProposalName;

    @Schema(description = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案不能为空")
    private int emergencyProposalType;

    @Schema(description = "事故类型(knowl_incident_type) 0 其他爆炸,1 起重伤害,2 火灾", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "事故类型(knowl_incident_type) 0 其他爆炸,1 起重伤害,2 火灾不能为空")
    private int accidentType;

    @Schema(description = "状态(emergency_record_state)0 不备案,1 备案", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态(emergency_record_state)0 不备案,1 备案不能为空")
    private int status;

}
