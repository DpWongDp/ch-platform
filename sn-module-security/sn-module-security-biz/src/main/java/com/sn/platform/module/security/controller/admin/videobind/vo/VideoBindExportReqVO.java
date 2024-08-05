package com.sn.platform.module.security.controller.admin.videobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 安全管理摄像绑定 Excel 导出 Request VO，参数和 VideoBindPageReqVO 是一致的")
@Data
public class VideoBindExportReqVO {

    @Schema(description = "工单类型", example = "1")
    @NotNull(message = "工单类型不能为空")
    private Integer orderType;

    @Schema(description = "设备编号", example = "17717")
    private String deviceId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    /**
     * 设备编号
     */
    @Schema(description = "设备名称", example = "17717")
    private String deviceName;
    /**
     * 视频流地址
     */
    @Schema(description = "视频流地址", example = "17717")
    private String videoUrl;
    /**
     * 第三方编号
     */
    @Schema(description = "第三方编号", example = "17717")
    private String deviceNameEn;
    /**
     * 用户id
     */
    @Schema(description = "用户id", example = "17717")
    private String userId;
}
