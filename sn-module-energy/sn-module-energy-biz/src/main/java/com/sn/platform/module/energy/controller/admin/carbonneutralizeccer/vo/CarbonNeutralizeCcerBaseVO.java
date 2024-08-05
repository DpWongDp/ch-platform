package com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳中和CCER Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonNeutralizeCcerBaseVO {

    @Schema(description = "证书编号")
    private String certificateCode;

    @Schema(description = "项目名称", example = "王五")
    private String projectName;

    @Schema(description = "项目年限")
    private BigDecimal projectYears;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "证书图片")
    private String certificateImg;

    @Schema(description = "累计碳量总数")
    private BigDecimal carbonTotal;

}
