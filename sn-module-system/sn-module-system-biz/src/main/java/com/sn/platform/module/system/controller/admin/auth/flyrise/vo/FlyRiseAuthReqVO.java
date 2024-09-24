package com.sn.platform.module.system.controller.admin.auth.flyrise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LLD
 */
@Schema(description = "管理后台 - 飞企 Token登录 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlyRiseAuthReqVO {

    @NotBlank(message = "Token不能为空")
    @Schema(description = "Token")
    private String token;
}
