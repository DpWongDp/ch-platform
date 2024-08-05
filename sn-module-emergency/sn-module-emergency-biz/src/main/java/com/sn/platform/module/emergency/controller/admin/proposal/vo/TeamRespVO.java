package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 应急队伍 Response VO")
@Data
@ToString(callSuper = true)
public class TeamRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19672")
    private Long id;

    @Schema(description = "队伍类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String teamType;
    @Schema(description = "队伍类型名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String teamTypeName;
    @Schema(description = "队伍名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    private String teamName;
    @Schema(description = "负责人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17886")
    private Long majorPeopleId;
    @Schema(description = "负责人名字")
    private String majorPeopleName;
    @Schema(description = "负责人电话", requiredMode = Schema.RequiredMode.REQUIRED)
    private String majorPeopleTel;

    @Schema(description = "分管负责人id", example = "1117")
    private Long deputyPeopleId;
    @Schema(description = "分管负责人名字")
    private String deputyPeopleName;

    @Schema(description = "分管负责人电话")
    private String deputyPeopleTel;
}
