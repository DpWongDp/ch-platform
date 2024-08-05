package com.sn.platform.module.risk.controller.admin.check.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险-检查类型 Excel 导出 Request VO，参数和 CheckTypePageReqVO 是一致的")
@Data
public class CheckTypeExportReqVO {

    @Schema(description = "检查类型编码")
    private String code;

    @Schema(description = "名称", example = "赵六")
    private String name;

    @Schema(description = "签到(1需要, 0不需要)")
    private Boolean sign;

    @Schema(description = "描述(200字)")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
