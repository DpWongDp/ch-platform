package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 应急预案管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalRespVO extends ProposalBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19672")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "指挥长名字")
    private String majorPeopleName;

    @Schema(description = "应急预案类型名字")
    private String emergencyProposalTypeName;

    @Schema(description = "事故类型名字")
    private String accidentTypeName;
    @Schema(description = "副指挥官列表")
    private List<ProposalUserDO> deputPeopleList;
    @Schema(description = "其他人员列表")
    private List<ProposalUserDO> orderPeopleList;
    @Schema(description = "参加单位列表")
    private List<ProposalUserDO> joinUnitList;
    @Schema(description = "物资列表")
    private List<SuppliesDO> suppliesList;
    @Schema(description = "队伍列表")
    private List<TeamDO> teamList;
    @Schema(description = "文件列表")
    private List<FileResultRespVO> fileList;
}
