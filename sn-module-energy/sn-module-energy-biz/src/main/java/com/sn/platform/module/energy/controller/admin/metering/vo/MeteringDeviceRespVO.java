package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 工单统计管理 Response VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MeteringDeviceRespVO implements Serializable {

    private static final long serialVersionUID = -3918338637233545607L;

    @Schema(description = "维度")
    @ExcelProperty("维度")
    private String dimension;

    @Schema(description = "名称")
    @ExcelProperty("名称")
    private Integer name;

    @ExcelProperty("区域名称")
    private String spaceName;

    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "数值")
    @ExcelProperty("数值")
    private BigDecimal value;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private String endTime;
}
