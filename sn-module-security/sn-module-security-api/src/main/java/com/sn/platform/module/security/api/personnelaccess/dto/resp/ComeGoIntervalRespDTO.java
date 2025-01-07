package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 按日统计人员通行数量Response DTO对象
 * @date 2025/1/6
 */
@Data
@Builder
public class ComeGoIntervalRespDTO {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "数值")
    private Long value;

}
