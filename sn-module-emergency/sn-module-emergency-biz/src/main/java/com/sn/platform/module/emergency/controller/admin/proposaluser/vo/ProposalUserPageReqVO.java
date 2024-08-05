package com.sn.platform.module.emergency.controller.admin.proposaluser.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急预案关联人员分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProposalUserPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "应急预案编号", example = "4825")
    private Long emergencyProposalId;

    @Schema(description = "人员编号", example = "4646")
    private Long userId;

    @Schema(description = "人员电话或者")
    private String userTel;

    @Schema(description = "参与单位名称", example = "赵六")
    private String joinUnitName;

    @Schema(description = "参与单位主要负责人")
    private String joinUnitUser;

    @Schema(description = "人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)", example = "2")
    private String type;

    @Schema(description = "参与单位主要负责人电话")
    private String joinUnitTel;

    @Schema(description = "关联应急物资或者应急队伍的id", example = "31194")
    private Long relationId;

}
