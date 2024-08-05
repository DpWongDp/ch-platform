package com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 人员与人脸组关系 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PersonnelGroupRelationRespVO extends PersonnelGroupRelationBaseVO {

    @Schema(description = "人脸组id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2626")
    private String groupId;

    @Schema(description = "人员id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21337")
    private String personnelId;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
