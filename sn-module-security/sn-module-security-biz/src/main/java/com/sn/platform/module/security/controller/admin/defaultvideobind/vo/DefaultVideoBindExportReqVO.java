package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 安全管理默认摄像选择 Excel 导出 Request VO，参数和 DefaultVideoBindPageReqVO 是一致的")
@Data
public class DefaultVideoBindExportReqVO {

    @Schema(description = "工单类型", example = "1")
    private Integer orderType;

    @Schema(description = "默认显示视频设备编号", example = "26405")
    private String defaultShowIds;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
