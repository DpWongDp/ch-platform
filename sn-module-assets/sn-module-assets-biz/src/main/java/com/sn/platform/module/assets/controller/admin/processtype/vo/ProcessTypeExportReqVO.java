package com.sn.platform.module.assets.controller.admin.processtype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产工艺类型宏观 Excel 导出 Request VO，参数和 ProcessTypePageReqVO 是一致的")
@Data
public class ProcessTypeExportReqVO {

    @Schema(description = "工艺名称", example = "芋艿")
    private String processName;

    @Schema(description = "工艺编码", example = "你猜")
    private String processCode;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
