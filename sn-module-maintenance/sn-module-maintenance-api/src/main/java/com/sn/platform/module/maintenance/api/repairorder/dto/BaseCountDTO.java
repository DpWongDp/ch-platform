package com.sn.platform.module.maintenance.api.repairorder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(description = "1园区，F房建，D洞库")
    private String deviceLocationCode;

    @Schema(description = "能源类型（1电2水）")
    private Integer energyType;

    @Schema(description = "deviceLocationCode转换后的租户ID列表")
    private List<String> tenantIds;
}
