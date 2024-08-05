package com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 巡检工单关联设备填写管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderDeitemsCreateReqVO extends PatrolOrderDeitemsBaseVO {

}
