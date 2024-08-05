package com.sn.platform.module.risk.controller.admin.reform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险-隐患整改 Excel 导出 Request VO，参数和 ReformPageReqVO 是一致的")
@Data
public class ReformExportReqVO {

    @Schema(description = "名称", example = "赵六")
    private String name;

    @Schema(description = "部门id", example = "19908")
    private Long deptId;

    @Schema(description = "部门名称", example = "李四")
    private String deptName;

    @Schema(description = "整改负责人ID", example = "27931")
    private Long reformId;

    @Schema(description = "整改负责人姓名", example = "王五")
    private String reformName;

    @Schema(description = "验收负责人ID", example = "11754")
    private Long acceptanceId;

    @Schema(description = "验收负责人姓名", example = "芋艿")
    private String acceptanceName;

    @Schema(description = "复查负责人ID", example = "13392")
    private Long reviewId;

    @Schema(description = "复查负责人姓名", example = "赵六")
    private String reviewName;

    @Schema(description = "整改期限，参见 ReformTimeLimitEnum 枚举", example = "3天")
    private Integer timeLimit;

    @Schema(description = "描述(200字)")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
