package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 报修工单评价管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class RepairEvaluationBaseVO {

    @Schema(description = "响应效率评价分")
    private Double responseEfficiency;

    @Schema(description = "服务质量评价分")
    private Double serviceQuality;

    @Schema(description = "满意度评价分")
    private Double satisfaction;

    @Schema(description = "备注", example = "你猜")
    private String remark;
    @Schema(description = "工单id", example = "27301")
    private Long orderId;
}
