package com.sn.platform.module.risk.controller.admin.report.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 风险评估报告分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ReportPageReqVO extends PageParam {

    @Schema(description = "评估报告名称", example = "赵六")
    private String name;

    @Schema(description = "应用年度")
    private String year;

    @Schema(description = "发布状态，0 未发布 1 已发布")
    private Integer pushState;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程id")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "流程状态，多个用','隔开")
    private String states;
}
