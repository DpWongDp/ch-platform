package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2024/12/3
 */
@Data
public class BimResultVO {

    @Schema(description = "返回编号，200正常")
    private String code;

    @Schema(description = "返回结果")
    private Object msg;
}
