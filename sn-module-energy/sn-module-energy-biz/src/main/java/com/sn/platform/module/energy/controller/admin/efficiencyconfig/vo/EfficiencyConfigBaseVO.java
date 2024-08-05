package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 能效目标管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class EfficiencyConfigBaseVO {

    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime statisticsTime;
    @Schema(description = "转换时间(yyyy-MM)")
    private String convertTime;
    @Schema(description = "计划产值")
    private Double planValue;

    @Schema(description = "计划名称")
    private String planName;

    @Schema(description = "统计能源类型对象(energy_type)", example = "1")
    private Integer type;

    @Schema(description = "计划总能耗")
    private Double planTotal;

    @Schema(description = "配置选项id(如区域id,设备id)", example = "6443")
    private String configId;

    @Schema(description = "配置选项(energy_config_type)", example = "29752")
    private Integer configTypeId;

    @Schema(description = "计划单位能耗")
    private Double planUnitValue;

    @Schema(description = "碳排因子", example = "2")
    private BigDecimal carbonDioxide;

    @Schema(description = "备注")
    private String remarks;

}
