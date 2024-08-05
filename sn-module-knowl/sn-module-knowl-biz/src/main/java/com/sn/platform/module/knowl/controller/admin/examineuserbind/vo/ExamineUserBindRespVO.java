package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 考试用户绑定 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ExamineUserBindRespVO extends ExamineUserBindBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "24259")
    private Long id;

    @Schema(description = "考试名称")
    private String examineInfoName;

    @Schema(description = "考试类型")
    private Integer examineInfoType;

    @Schema(description = "组织部门id")
    private Long deptId;

    @Schema(description = "组织部门名称")
    private String deptName;

    @Schema(description = "考试人数")
    private Long userNumber;

    @Schema(description = "考试开始时间")
    private LocalDateTime examineStartTime;

    @Schema(description = "考试结束时间")
    private LocalDateTime examineEndTime;

    @Schema(description = "考试时限(单位:分钟)")
    private Integer timeLimit;

    @Schema(description = "试卷信息")
    private TrainPapersBaseVO papersInfo;
}
