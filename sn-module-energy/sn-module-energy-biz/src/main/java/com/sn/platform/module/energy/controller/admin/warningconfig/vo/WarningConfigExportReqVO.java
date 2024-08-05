package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 用能预警配置 Excel 导出 Request VO，参数和 WarningConfigPageReqVO 是一致的")
@Data
public class WarningConfigExportReqVO {

    @Schema(description = "策略编号")
    private String strategyCode;

    @Schema(description = "策略名称", example = "张三")
    private String strategyName;

    @Schema(description = "能源类型,1电 2水", example = "1")
    private Integer energyType;

    @Schema(description = "是否启用,0未启用 1已启用")
    private Integer enable;

    @Schema(description = "监测类型,month:月", example = "1")
    private String monitorType;
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "备注", example = "1")
    private String remarks;
}
