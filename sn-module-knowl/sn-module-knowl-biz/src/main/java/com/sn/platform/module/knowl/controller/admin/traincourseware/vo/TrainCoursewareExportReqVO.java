package com.sn.platform.module.knowl.controller.admin.traincourseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训课件 Excel 导出 Request VO，参数和 TrainCoursewarePageReqVO 是一致的")
@Data
public class TrainCoursewareExportReqVO {

    @Schema(description = "课件名称", example = "李四")
    private String name;

    @Schema(description = "课件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
