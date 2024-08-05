package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 安全管理默认摄像选择创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DefaultVideoBindCreateReqVO extends DefaultVideoBindBaseVO {

}
