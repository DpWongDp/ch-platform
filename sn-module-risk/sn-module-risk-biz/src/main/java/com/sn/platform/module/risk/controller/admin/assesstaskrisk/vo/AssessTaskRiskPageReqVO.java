package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险评估任务-风险清单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskRiskPageReqVO extends PageParam {

    @Schema(description = "风险评估名称")
    private String assessTaskName;

    @Schema(description = "风险评估任务id", example = "18725")
    private Long assessTaskId;

    @Schema(description = "应用年度")
    private String year;

    @Schema(description = "风险对象名称")
    private String objectName;

    @Schema(description = "风险清单id", example = "23987")
    private Long riskId;

    @Schema(description = "风险清单版本")
    private Integer riskVersion;

    @Schema(description = "风险清单类型，1风险范围 2风险对象 3风险清单")
    private Integer riskType;

    @Schema(description = "发派人id")
    private Long dispatcherId;

    @Schema(description = "发派人名称")
    private String dispatcherName;

    @Schema(description = "流程id", example = "30282")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "描述(200个字)")
    private String description;

    @Schema(description = "是否修改，0 未修改 1 已修改")
    private Integer updated;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    private Long loginUserId;

}
