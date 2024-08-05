package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 计量工具 Excel 导出 Request VO，参数和 MeteringToolPageReqVO 是一致的")
@Data
public class MeteringToolExportReqVO {

    @Schema(description = "仪器名称", example = "李四")
    private String name;

    @Schema(description = "管理编号")
    private String manageCode;

    @Schema(description = "机身编号")
    private String robotCode;

    @Schema(description = "规格型号")
    private String spec;

    @Schema(description = "制造厂家", example = "芋艿")
    private String makeName;

    @Schema(description = "有效日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] vaildTime;

    @Schema(description = "位置ID", example = "30671")
    private Long spaceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
