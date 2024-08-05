package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急预案管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalPageReqVO extends PageParam {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19672")
    private Long id;
    @Schema(description = "文件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "指挥长id", example = "26010")
    private Long majorPeopleId;

    @Schema(description = "指挥长电话")
    private String majorPeopleTel;

    @Schema(description = "采取措施")
    private String measures;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "应急预案编号", example = "3607")
    private String emergencyProposalCode;

    @Schema(description = "应急预案名称", example = "芋艿")
    private String emergencyProposalName;

    @Schema(description = "应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案", example = "2")
    private Integer emergencyProposalType;

    @Schema(description = "事故类型(knowl_incident_type) 0 其他爆炸,1 起重伤害,2 火灾", example = "1")
    private Integer accidentType;

    @Schema(description = "状态(emergency_record_state)0 不备案,1 备案", example = "2")
    private Integer status;

}
