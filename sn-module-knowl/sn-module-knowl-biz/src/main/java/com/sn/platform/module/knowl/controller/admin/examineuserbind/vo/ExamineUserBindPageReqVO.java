package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 考试用户绑定分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ExamineUserBindPageReqVO extends PageParam {

    @Schema(description = "考试计划id", example = "80")
    private Long examineInfoId;

    @Schema(description = "考试名称")
    private String examineInfoName;

    @Schema(description = "试卷id", example = "28014")
    private Long papersId;

    @Schema(description = "用户id", example = "4869")
    private Long userId;

    @Schema(description = "考试状态: 0缺考 1参考")
    private Integer examineState;

    @Schema(description = "考试结果: 0不合格 1合格")
    private Integer examineResult;

    @Schema(description = "考试成绩")
    private Integer resultNum;

    @Schema(description = "试卷内容,以json字符串存储")
    private String papersContent;

    private Long loginUserId;

    @Schema(description = "id")
    private Long id;

    @Schema(description = "考核开始时间")
    private String examineStartTime;

    @Schema(description = "考核结束时间")
    private String examineEndTime;

}
