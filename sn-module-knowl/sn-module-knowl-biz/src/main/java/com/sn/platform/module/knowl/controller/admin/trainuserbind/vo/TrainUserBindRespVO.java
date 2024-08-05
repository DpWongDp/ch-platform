package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 培训用户绑定 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainUserBindRespVO extends TrainUserBindBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6919")
    private Long id;

    @Schema(description = "培训计划id")
    private Long trainInfoId;

    @Schema(description = "培训计划名称")
    private String trainInfoName;

    @Schema(description = "培训计划类型")
    private Integer trainInfoType;

    @Schema(description = "培训形式")
    private Integer trainForm;

    @Schema(description = "培训部门")
    private Long deptId;

    @Schema(description = "培训名称")
    private String deptName;

    @Schema(description = "培训人数")
    private Long userNumber;

    @Schema(description = "培训开始时间")
    private LocalDateTime trainStartTime;

    @Schema(description = "培训结束时间")
    private LocalDateTime trainEndTime;

    @Schema(description = "培训地址")
    private String trainAddr;

    @Schema(description = "学习时长")
    private String learnTime;

    @Schema(description = "培训级别")
    private Integer trainInfoLevel;

    @Schema(description = "培训介绍")
    private String introduce;

    @Schema(description = "考核计划id")
    private Long examineInfoId;

    @Schema(description = "考核计划信息")
    private ExamineInfoBaseVO examineInfo;

}
