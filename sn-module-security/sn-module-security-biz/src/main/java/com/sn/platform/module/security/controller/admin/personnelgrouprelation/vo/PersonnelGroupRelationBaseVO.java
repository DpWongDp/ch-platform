package com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 人员与人脸组关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PersonnelGroupRelationBaseVO {

    @Schema(description = "人脸组id")
    private String groupId;

    @Schema(description = "人员id")
    private String personnelId;
}
