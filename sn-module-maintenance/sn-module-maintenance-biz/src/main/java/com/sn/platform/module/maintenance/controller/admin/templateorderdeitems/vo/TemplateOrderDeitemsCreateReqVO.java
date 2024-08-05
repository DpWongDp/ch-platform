package com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 工单关联设备填写管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderDeitemsCreateReqVO extends TemplateOrderDeitemsBaseVO {

}
