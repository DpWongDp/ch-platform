package com.sn.platform.module.emergency.controller.admin.teamuser.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 应急队伍关联人员 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TeamUserBaseVO {

    @Schema(description = "人员编号", example = "8613")
    private Integer userId;

    @Schema(description = "应急队伍编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7881")
    @NotNull(message = "应急队伍编号不能为空")
    private Long emergencyTeamId;

    @Schema(description = "人员电话")
    private String userTel;

}
