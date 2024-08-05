package com.sn.platform.module.knowl.api.traininfo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 安全教育 DTO
 * @author LLD
 * @date 2024/1/18
 */
@Data
public class SafetyEducationCountDTO {

    @Schema(description = "培训总数")
    private Long trainInfoTotal;

    @Schema(description = "培训已完成总数")
    private Long trainCompletedTotal;

    @Schema(description = "培训未完成总数")
    private Long trainUncompletedTotal;

    @Schema(description = "考核总数")
    private Long examineInfoTotal;

    @Schema(description = "考核已完成总数")
    private Long examineCompletedTotal;

    @Schema(description = "考核未完成总数")
    private Long examineUncompletedTotal;

}
