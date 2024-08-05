package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 能效目标管理 Response VO")
@Data
@ToString(callSuper = true)
public class EfficiencyDeviceAnalysisRespVO {

    @Schema(description = "实际能耗")
    private BigDecimal actualPlanTotal;
    @Schema(description = "能耗盈亏")
    private BigDecimal actualplanUnitValue;
    @Schema(description = "实际单耗环比上月")
    private BigDecimal actualChainValue;
    @Schema(description = "实际单耗同比去年")
    private BigDecimal actualComparedValue;
    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime statisticsTime;

    @Schema(description = "统计能源类型对象(energy_type)", example = "1")
    private Integer type;

    @Schema(description = "计划能耗")
    private BigDecimal planTotal;
    @Schema(description = "设备信息")
    private DeviceRespDTO deviceRespDTO;
    @Schema(description = "设备id")
    private Long deviceId;
    @Schema(description = "统计时间")
    private String convertTime;
    @Schema(description = "设备编号")
    private String  deviceCode;
    @Schema(description = "设备名字")
    private String  deviceName;
    @Schema(description = "能源类型")
    private String typeName;
    /**
     * 计划名称
     */
    @Schema(description = "计划名称")
    private String planName;
    /**
     * 配置选项id(如区域id,设备id)
     */
    @Schema(description = "配置选项id(如区域id,设备id)")
    private String configId;
    /**
     * 碳排因子
     */
    @Schema(description = "碳排因子")
    private BigDecimal carbonDioxide;
}
