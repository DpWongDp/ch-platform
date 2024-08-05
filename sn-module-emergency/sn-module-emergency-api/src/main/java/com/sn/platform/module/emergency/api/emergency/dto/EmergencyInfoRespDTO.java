package com.sn.platform.module.emergency.api.emergency.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * bim应急记录 Response DTO
 *
 * @author ""
 */
@Data
public class EmergencyInfoRespDTO {
    @Schema(description = "类型名字")
    private String from;
    @Schema(description = "数量")
    private String type;
    @Schema(description = "照片url")
    private String imgurl;
    @Schema(description = "名字")
    private String name;
    @Schema(description = "时间")
    private String time;
}


