package com.sn.platform.module.risk.api.inspectproject.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>安全检查项目比率响应 DTO</h1>
 * @author laona
 * @since 2023/12/4
 */
@Schema(description = "RPC 服务 - 安全检查项目比率响应 DTO")
@Data
public class InspectProjectRateRespDTO implements Serializable {
    private static final long serialVersionUID = 5210017145583612008L;
    
    /**
     * 项目比率(小数)
     */
    @Schema(description = "项目比率(4位小数)")
    private BigDecimal projectRate;
    
    /**
     * 项目数量日环比(小数)
     */
    @Schema(description = "日环比(2位小数)")
    private BigDecimal ringRate;
    
    /**
     * 构建默认对象
     */
    public static InspectProjectRateRespDTO defaultDTO() {
        InspectProjectRateRespDTO respDTO = new InspectProjectRateRespDTO();
        respDTO.setRingRate(BigDecimal.ONE);
        respDTO.setProjectRate(BigDecimal.ONE);
        return respDTO;
    }
}
