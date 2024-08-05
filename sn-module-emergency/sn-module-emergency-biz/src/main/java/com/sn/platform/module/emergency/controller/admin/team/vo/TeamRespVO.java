package com.sn.platform.module.emergency.controller.admin.team.vo;

import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 应急队伍 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamRespVO extends TeamBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32374")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "负责人名字")
    private String majorPeopleName;
    @Schema(description = "分管负责人名字")
    private String deputyPeopleName;
    @Schema(description = "队伍类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String teamTypeName;
    @Schema(description = "文件列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<FileResultRespVO> fileResultList;
    @Schema(description = "队伍人员列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<TeamUserDO> teamPropleList;
}
