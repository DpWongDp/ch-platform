package com.sn.platform.module.security.controller.admin.videobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 安全管理摄像绑定更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VideoBindConfigUpdateReqVO extends VideoBindBaseVO {
}
