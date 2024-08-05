package com.sn.platform.module.emergency.api.emergency.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
/**
 * bim应急统计 Response DTO
 *
 * @author ""
 */
@Data
public class EmergencyMiddleInfoRespDTO {
    @Schema(description = "左上数量")
    private String leftTopAreaNum;
    @Schema(description = "类型名字")
    private String leftTopAreaName;
    @Schema(description = "左下数量")
    private String leftBotAreaNum;

    private String leftBotAreaUnit;
    @Schema(description = "类型名字")
    private String leftBotAreaName;
    private List<EmergencyMiddleInfoRespVO> data;
}
