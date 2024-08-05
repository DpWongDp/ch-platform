package com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 人员与人脸组关系更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PersonnelGroupRelationUpdateReqVO extends PersonnelGroupRelationBaseVO {

    @Schema(description = "人脸组id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2626")
    @NotNull(message = "人脸组id不能为空")
    private String groupId;

    @Schema(description = "人员id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21337")
    @NotNull(message = "人员id不能为空")
    private String personnelId;

}
