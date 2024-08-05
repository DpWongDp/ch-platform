package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author lg
 * @description
 * @date 2024/1/17 14:22
 */
@Data
@ToString(callSuper = true)
public class EmergencyInfoRespVO {
    @Schema(description = "类型名字")
    private String from;
    @Schema(description = "数量")
    private String type;
    @Schema(description = "照片url")
    private String imgurl;
}
