package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanRespVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 安全检查记录 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectRecordRespVO extends InspectRecordBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28233")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "检查项目/内容")
    private List<CheckProjectRespVO> projectList;
    /**
     * 检查隐患占比=检查项目结果不合格数/检查项目总数
     */
    @Schema(description = "检查隐患占比")
    private String vulnerabilityRate;
    
    @Schema(description = "检查计划")
    private InspectPlanRespVO inspectPlan;
}
