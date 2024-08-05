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
public class EmergencyMiddleInfoRespVO {
    @Schema(description = "数据类型")
    private String name;
    @Schema(description = "数据列表")
    private List<Long> data;
}
