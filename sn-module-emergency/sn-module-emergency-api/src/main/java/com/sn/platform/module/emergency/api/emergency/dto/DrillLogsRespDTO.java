package com.sn.platform.module.emergency.api.emergency.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "管理后台 - 应急演练记录管理 Response VO")
@Data
@ToString(callSuper = true)
public class DrillLogsRespDTO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29609")
    private Long id;
    @Schema(description = "应急演练计划名称")
    private String emergencyDrilName;
    @Schema(description = "计划演练日期")
    private Date emergencyDrilTime;
    /**
     * 演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级
     */
    private int emergencyDrilType;
    /**
     * 应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案
     */
    private int emergencyProposalType;
    @Schema(description = "负责部门名字")
    private String departmentName;
    @Schema(description = "负责人名字")
    private String majorPeopleName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

//    @Schema(description = "演练照片上传id列表")
//    private List<FileResultRespVO> emergencyDrilPictureList;
//
//    @Schema(description = "演练评估上传文件列表")
//    private List<FileResultRespVO> emergencyDrilFileList;
//    @Schema(description = "应急预案上传文件列表")
//    private List<FileResultRespVO> proposalTypeDrilFileList;
    @Schema(description = "应急演练计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20502")
    @NotNull(message = "应急演练计划id不能为空")
    private String emergencyDrilId;

    @Schema(description = "演练计划(emergency_dril_logs_type) 0 未演练,1 演练", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "演练计划(emergency_dril_logs_type) 0 未演练,1 演练不能为空")
    private int emergencyDrilLogsType;

    @Schema(description = "实际演练时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "实际演练时间不能为空")
    @JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date realityTime;

    @Schema(description = "演练地点", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练地点不能为空")
    private String emergencyDrilLocation;

    @Schema(description = "演练人数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练人数不能为空")
    private Long emergencyDrilNum;

    @Schema(description = "演练内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "演练内容不能为空")
    private String emergencyDrilContent;
    @Schema(description = "演练照片上传id列表")
    private String emergencyDrilPicture;

    @Schema(description = "演练评估上传文件列表")
    private String emergencyDrilFile;

}
