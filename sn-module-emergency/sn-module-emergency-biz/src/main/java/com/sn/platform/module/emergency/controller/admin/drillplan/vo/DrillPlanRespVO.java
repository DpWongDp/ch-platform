package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 应急演练计划管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DrillPlanRespVO extends DrillPlanBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29744")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "应急预案类型名称")
    private String emergencyProposalTypeName;

    @Schema(description = "发布状态名字")
    private String statusName;

    @Schema(description = "负责人名字")
    private String majorPeopleName;

    @Schema(description = "演练级别名字")
    private String emergencyDrilTypeName;

    @Schema(description = "演练频率名字")
    private String emergencyDrilFrequencyTypeName;
    @Schema(description = "文件列表")
    private List<FileResultRespVO> fileList;
    @Schema(description = "部门名字")
    private String departmentName;
    /**
     * 演练日期列表展示字段
     */
    @Schema(description = "时间列表展示字段")
    private String emergencyDrilTimeName;
}
