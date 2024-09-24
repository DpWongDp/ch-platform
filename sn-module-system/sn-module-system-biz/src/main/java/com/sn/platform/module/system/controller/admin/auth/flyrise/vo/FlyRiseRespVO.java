package com.sn.platform.module.system.controller.admin.auth.flyrise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author LLD
 * @date 2024/9/23
 **/
@Data
@Builder
public class FlyRiseRespVO implements Serializable {

    @Serial
    private static final long serialVersionUID = -8587545841560799609L;

    private String code;

    @Schema(description = "请求成功标识")
    private Boolean success;

    private String msg;

    @Schema(description = "内容")
    private FlyRiseDataRespVO data;
}
