package com.sn.platform.module.emergency.controller.admin.proposaluser.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 应急预案关联人员 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProposalUserBaseVO {

    @Schema(description = "应急预案编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4825")
    @NotNull(message = "应急预案编号不能为空")
    private Long emergencyProposalId;

    @Schema(description = "人员编号", example = "4646")
    private Long userId;

    @Schema(description = "人员电话或者")
    private String userTel;

    @Schema(description = "参与单位名称", example = "赵六")
    private String joinUnitName;

    @Schema(description = "参与单位主要负责人")
    private String joinUnitUser;

    @Schema(description = "人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)不能为空")
    private String type;

    @Schema(description = "参与单位主要负责人电话")
    private String joinUnitTel;

    @Schema(description = "关联应急物资或者应急队伍的id", example = "31194")
    private Long relationId;

}
