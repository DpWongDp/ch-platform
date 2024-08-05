package com.sn.platform.module.cockpit.controller.admin.cockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * <h1>驾驶舱-生产安全事件统计-安全检查记录响应 VO</h1>
 * @author laona
 * @since 2023/12/4
 */
@Schema(description = "驾驶舱-生产安全事件统计-安全检查记录响应 VO")
@Data
public class InspectRecordTaskRespVO implements Serializable {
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
     * 创建默认 InspectRecordTaskRespVO 对象
     */
    public static InspectRecordTaskRespVO defaultInspectRecordTaskRespVO() {
        InspectRecordTaskRespVO respVO = new InspectRecordTaskRespVO();
        respVO.setChecked(0L);
        respVO.setUnchecked(0L);
        respVO.setTotal(0L);
        return respVO;
    }
}
