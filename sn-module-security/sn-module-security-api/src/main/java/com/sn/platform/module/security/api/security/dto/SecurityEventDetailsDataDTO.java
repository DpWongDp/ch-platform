package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class SecurityEventDetailsDataDTO {


    @Schema(description = "事件源编号，物理设备是资源编号\t是\t64")
    private String srcIndex;

    @Schema(description = "事件源类型\t是\t64")
    private String srcType;

    @Schema(description = "事件源名称\t否\t64")
    private String srcName;

    @Schema(description = "事件类型\t是\t32")
    private Integer eventType;

}
