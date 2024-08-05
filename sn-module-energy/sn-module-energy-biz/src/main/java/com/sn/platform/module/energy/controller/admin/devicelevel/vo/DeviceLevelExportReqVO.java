package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 仪表层级配置管理 Excel 导出 Request VO，参数和 DeviceLevelPageReqVO 是一致的")
@Data
public class DeviceLevelExportReqVO {

    @Schema(description = "设备ID", example = "4123")
    private Long deviceId;

    @Schema(description = "设备名称", example = "张三")
    private String deviceName;

    @Schema(description = "父节点ID", example = "8858")
    private Long parentId;

    @Schema(description = "父节点名称", example = "芋艿")
    private String parentName;

    @Schema(description = "设备类型(1电表，2水表)", example = "1")
    private Integer type;

    @Schema(description = "设备用途")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "设备code")
    private String deviceCode;
}
