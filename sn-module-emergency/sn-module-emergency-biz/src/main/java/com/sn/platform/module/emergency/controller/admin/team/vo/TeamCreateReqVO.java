package com.sn.platform.module.emergency.controller.admin.team.vo;

import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 应急队伍创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamCreateReqVO extends TeamBaseVO {
    @Schema(description = "队伍人员列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TeamUserDO> teamPropleList;

}
