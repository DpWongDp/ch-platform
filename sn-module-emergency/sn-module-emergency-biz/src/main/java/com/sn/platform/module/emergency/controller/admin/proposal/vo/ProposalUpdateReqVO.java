package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 应急预案管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalUpdateReqVO extends ProposalBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19672")
    @NotNull(message = "主键不能为空")
    private Long id;
    @Schema(description = "副指挥长列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProposalUserDO> deputPeopleList;
    @Schema(description = "其他人员列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProposalUserDO> orderPeopleList;
    @Schema(description = "参加单位列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProposalUserDO> joinUnitList;
    @Schema(description = "物资列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProposalUserDO> suppliesList;
    @Schema(description = "队伍列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProposalUserDO> teamList;

}
