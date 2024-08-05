package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 能效目标管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EfficiencyConfigPageReqVO extends PageParam {

    @Schema(description = "统计时间")
    private String statisticsTime;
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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "开始时间")
    private String startTime;
    @Schema(description = "结束时间")
    private String endTime;
    @Schema(description = "开始时间(LocalDateTime)")
    private LocalDateTime startLocalTime;
    @Schema(description = "结束时间(LocalDateTime)")
    private LocalDateTime endLocalTime;
    @Schema(description = "0:能耗/1:能效")
    private String switchType;
    @Schema(description = "设备id")
    private Long deviceId;
}
