package com.sn.platform.module.energy.controller.admin.carbontarget.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 碳目标管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonTargetPageReqVO extends PageParam {

    @Schema(description = "目标年份", example = "2024")
    private String targetYears;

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
