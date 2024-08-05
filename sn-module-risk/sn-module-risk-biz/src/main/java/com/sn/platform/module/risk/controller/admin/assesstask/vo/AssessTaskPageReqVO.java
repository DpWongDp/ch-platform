package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险评估任务分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskPageReqVO extends PageParam {

    @Schema(description = "风险清单名称", example = "李四")
    private String name;

    @Schema(description = "应用年度")
    private String year;

    @Schema(description = "截至提交时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime commitTime;

    @Schema(description = "流程Id", example = "4967")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)")
    private Integer rangeType;

    @Schema(description = "风险范围名称")
    private String rangeName;

    @Schema(description = "发派人名称")
    private String dispatcherName;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "部门负责人Id")
    private Long deptMasterId;

}
