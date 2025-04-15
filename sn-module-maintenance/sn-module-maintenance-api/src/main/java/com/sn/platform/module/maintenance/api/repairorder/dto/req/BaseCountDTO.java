package com.sn.platform.module.maintenance.api.repairorder.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 入参统计维度基础DTO
 * @author LLD
 * @date 2024/12/2
 */
@Data
public class BaseCountDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "租户Id")
    private Long tenantId;

    @Schema(description = "能源类型（1电2水）")
    private Integer energyType;

    @Schema(description = "系统名称")
    private List<String> systemCategoryName;

    @NotNull(message = "查询维度不能为null")
    @Schema(description = "查询范围(0:今日,1：本月,3:本年)")
    private Integer interval;

}
