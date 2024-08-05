package com.sn.platform.module.energy.controller.admin.carbontarget.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳目标管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonTargetBaseVO {

    @Schema(description = "目标年份")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime targetYears;

    @Schema(description = "上年碳目标")
    private BigDecimal lastTargetCarbon;

    @Schema(description = "本年碳目标")
    private BigDecimal thisTargetCarbon;

    @Schema(description = "本年实际碳排量")
    private BigDecimal thisActualCarbon;

    @Schema(description = "单位面积碳排放")
    private BigDecimal areaCarbon;

    @Schema(description = "人均碳排放")
    private BigDecimal capitaCarbon;

    @Schema(description = "本年减排量")
    private BigDecimal thisReduceCarbon;

    @Schema(description = "本年碳交易")
    private BigDecimal thisTradingCarbon;

    @Schema(description = "本年盈缺")
    private BigDecimal thisProfitCarbon;

}
