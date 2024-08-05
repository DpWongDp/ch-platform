package com.sn.platform.module.security.controller.admin.videobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 安全管理摄像绑定 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class VideoBindBaseVO {

    @Schema(description = "工单类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "工单类型不能为空")
    private Integer orderType;

    @Schema(description = "设备编号", example = "17717")
    private String deviceId;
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

    @Schema(description = "轮询时间")
    @NotNull(message = "轮询时间不能为空")
    private Integer pollTime ;

    @Schema(description = "用户id", example = "17717")
    private String userId;
}
