package com.sn.platform.module.emergency.controller.admin.team.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 应急队伍 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TeamBaseVO {

    @Schema(description = "负责人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17886")
    @NotNull(message = "负责人id不能为空")
    private Long majorPeopleId;

    @Schema(description = "负责人电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "负责人电话不能为空")
    private String majorPeopleTel;

    @Schema(description = "分管负责人id", example = "1117")
    private Long deputyPeopleId;
    @Schema(description = "分管负责人电话")
    private String deputyPeopleTel;

    @Schema(description = "文件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "队伍类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "队伍类型不能为空")
    private int teamType;
    @Schema(description = "队伍名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "队伍名称不能为空")
    private String teamName;



}
