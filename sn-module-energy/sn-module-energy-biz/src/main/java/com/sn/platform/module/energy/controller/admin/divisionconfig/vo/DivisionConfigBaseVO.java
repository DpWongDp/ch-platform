package com.sn.platform.module.energy.controller.admin.divisionconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 产值录入管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DivisionConfigBaseVO {

    @Schema(description = "产值")
    private Double divisionValue;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime statisticsTime;
    @Schema(description = "转换时间(yyyy-MM)")
    private String convertTime;
    @Schema(description = "区域id", example = "299")
    private String spaceId;

    @Schema(description = "启用状态(0禁用，1启动)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

}
