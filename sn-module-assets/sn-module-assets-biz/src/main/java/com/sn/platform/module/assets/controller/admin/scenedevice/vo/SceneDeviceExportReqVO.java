package com.sn.platform.module.assets.controller.admin.scenedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产设备场景关联设备管理 Excel 导出 Request VO，参数和 SceneDevicePageReqVO 是一致的")
@Data
public class SceneDeviceExportReqVO {

    @Schema(description = "生产设备场景id", example = "18713")
    private Long assetsSceneId;

    @Schema(description = "设备id", example = "1049")
    private Long deviceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
