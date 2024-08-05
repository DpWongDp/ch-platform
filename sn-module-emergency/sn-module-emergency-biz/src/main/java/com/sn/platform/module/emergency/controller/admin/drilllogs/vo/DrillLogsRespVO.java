package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - 应急演练记录管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DrillLogsRespVO extends DrillLogsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29609")
    private Long id;
    @Schema(description = "应急演练计划名称")
    private String emergencyDrilName;
    @Schema(description = "计划演练日期")
    private Date emergencyDrilTime;
    /**
     * 演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级
     */
    private Integer emergencyDrilType;
    /**
     * 应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案
     */
    private Integer emergencyProposalType;
    @Schema(description = "负责部门名字")
    private String departmentName;
    @Schema(description = "负责人名字")
    private String majorPeopleName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "演练照片上传id列表")
    private List<FileResultRespVO> emergencyDrilPictureList;

    @Schema(description = "演练评估上传文件列表")
    private List<FileResultRespVO> emergencyDrilFileList;
    @Schema(description = "应急预案上传文件列表")
    private List<FileResultRespVO> proposalTypeDrilFileList;

}
