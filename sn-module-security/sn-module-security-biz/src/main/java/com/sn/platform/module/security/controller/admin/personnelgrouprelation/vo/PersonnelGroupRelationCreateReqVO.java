package com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 人员与人脸组关系创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PersonnelGroupRelationCreateReqVO extends PersonnelGroupRelationBaseVO {

}
