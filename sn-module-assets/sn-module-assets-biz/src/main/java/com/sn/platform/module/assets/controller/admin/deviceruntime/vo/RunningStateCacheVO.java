package com.sn.platform.module.assets.controller.admin.deviceruntime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 运行状态缓存VO
 * @author LLD
 * @date 2024/3/19
 */
@Data
@Schema(description = "运行状态缓存VO")
public class RunningStateCacheVO {

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "是否活动")
    private Boolean action;

    @Schema(description = "开始时间")
    private Date startTime;

    @Schema(description = "结束时间")
    private Date endTime;
}
