package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 按日统计人员通行数量Response DTO对象
 * @date 2025/1/6
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ComeGoIntervalRespDTO {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "数值")
    private Long value;

}
