package com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 维保标准关联项目表(保养,巡检) Excel 导出 Request VO，参数和 PatrolStandardItemsPageReqVO 是一致的")
@Data
public class PatrolStandardItemsExportReqVO {

    @Schema(description = "巡检项目标题", example = "李四")
    private String emergencyProjectName;

    @Schema(description = "巡检标准id", example = "16350")
    private Long templateId;

    @Schema(description = "答案C")
    private String column3;

    @Schema(description = "答案D")
    private String column4;

    @Schema(description = "答案E")
    private String column5;

    @Schema(description = "答案A")
    private String column1;

    @Schema(description = "答案B")
    private String column2;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
