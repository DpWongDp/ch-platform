package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class SecurityTrafficRecordDataRespDTO {

    @Schema(description = "王振")
    private String name;

    @Schema(description = "imgurl")
    private String imgurl;

    @Schema(description = "出")
    private String type;

    @Schema(description = "南门")
    private String from;

    @Schema(description = "2023-10-11 00:00:00")
    private String time;

}
