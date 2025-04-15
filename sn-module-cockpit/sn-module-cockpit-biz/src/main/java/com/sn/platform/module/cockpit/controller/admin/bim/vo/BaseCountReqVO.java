package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 入参统计维度基础DTO
 * @author LLD
 * @date 2024/12/2
 */
@Data
public class BaseCountReqVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "1园区，F房建，D洞库")
    private String deviceLocationCode;

    @Schema(description = "能源类型（1电2水）")
    private Integer energyType;

    @Schema(description = "查询范围(0:今日,1：本月,3:本年)")
    private Integer interval;
}
