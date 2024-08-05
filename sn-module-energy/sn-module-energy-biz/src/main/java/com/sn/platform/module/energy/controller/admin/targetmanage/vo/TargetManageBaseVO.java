package com.sn.platform.module.energy.controller.admin.targetmanage.vo;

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
public class TargetManageBaseVO {

    @Schema(description = "统计日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime statisticDate;

    @Schema(description = "统计类型", example = "1")
    private String statisticType;

    @Schema(description = "能源类型", example = "能源类型(1电,2水,3气)")
    private String energyType;

    @Schema(description = "所属区域ID", example = "28004")
    private Long locationId;

    @Schema(description = "所属区域名称", example = "张三")
    private String locationName;

    @Schema(description = "设备ID列表")
    private String deviceIds;

    @Schema(description = "设备名称列表", example = "李四")
    private String deviceName;

    @Schema(description = "计划能耗")
    private BigDecimal planConsume;

    @Schema(description = "计划产值(万元)")
    private BigDecimal planValue;

    @Schema(description = "计划单位能耗")
    private BigDecimal planUnitConsume;

}
