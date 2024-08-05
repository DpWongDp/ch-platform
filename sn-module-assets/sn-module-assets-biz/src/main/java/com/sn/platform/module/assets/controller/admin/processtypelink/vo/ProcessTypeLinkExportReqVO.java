package com.sn.platform.module.assets.controller.admin.processtypelink.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产工艺映射 Excel 导出 Request VO，参数和 ProcessTypeLinkPageReqVO 是一致的")
@Data
public class ProcessTypeLinkExportReqVO {

    @Schema(description = "工艺类型id宏观", example = "28470")
    private Long processTypeId;

    @Schema(description = "工艺类型id微观", example = "22261")
    private Long processTypeDeId;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
