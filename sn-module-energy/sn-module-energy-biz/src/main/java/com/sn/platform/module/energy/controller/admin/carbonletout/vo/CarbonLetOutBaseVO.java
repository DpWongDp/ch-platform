package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 碳排放管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CarbonLetOutBaseVO {

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime countTime;

    @Schema(description = "设备类型", example = "2")
    private Integer deviceType;

    @Schema(description = "能源类型", example = "2")
    private Integer energyType;

    @Schema(description = "范围类型", example = "1")
    private Integer radiusType;

    @Schema(description = "排放类型", example = "1")
    private Integer letOutType;

    @Schema(description = "本期消耗量")
    private BigDecimal thisEnergyExpend;

    @Schema(description = "碳排因子")
    private BigDecimal carbonDivisor;

    @Schema(description = "本年碳排量")
    private BigDecimal thisCarbon;

    @Schema(description = "人均碳排放")
    private BigDecimal capitaCarbon;

}
