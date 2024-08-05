package com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 维保标准关联项目表(保养,巡检)创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolStandardItemsCreateReqVO extends PatrolStandardItemsBaseVO {

}
