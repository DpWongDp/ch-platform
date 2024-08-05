package com.sn.platform.module.assets.controller.admin.quantitytype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 物量类型宏观创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class QuantityTypeCreateReqVO extends QuantityTypeBaseVO {

}
