package com.sn.platform.module.risk.controller.admin.casualphoto.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 随手拍创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CasualPhotoCreateReqVO extends CasualPhotoBaseVO {

}
