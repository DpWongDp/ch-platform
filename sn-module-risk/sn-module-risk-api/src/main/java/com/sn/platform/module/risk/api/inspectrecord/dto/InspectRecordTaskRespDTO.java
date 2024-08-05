package com.sn.platform.module.risk.api.inspectrecord.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * <h1>安全检查记录响应 DTO</h1>
 * @author laona
 * @since 2023/12/4
 */
@Schema(description = "RPC 服务 - 安全检查记录响应 DTO")
@Data
public class InspectRecordTaskRespDTO implements Serializable {
    private static final long serialVersionUID = -5461327994261627129L;
    /**
     * 总数
     */
    @Schema(description = "总数")
    private Long total;
    
    /**
     * 已检查
     */
    @Schema(description = "已检查")
    private Long checked;
    
    /**
     * 未检查
     */
    @Schema(description = "未检查")
    private Long unchecked;
    
    /**
     * 创建默认 InspectRecordTaskRespDTO 对象
     */
    public static InspectRecordTaskRespDTO defaultInspectRecordTaskRespDTO() {
        InspectRecordTaskRespDTO respDTO = new InspectRecordTaskRespDTO();
        respDTO.setChecked(0L);
        respDTO.setUnchecked(0L);
        respDTO.setTotal(0L);
        return respDTO;
    }
}
