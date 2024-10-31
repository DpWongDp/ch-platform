package com.sn.platform.module.security.controller.admin.cockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 基础统计入参VO
 * @author LLD
 * @date 2024/10/31
 */
@Data
public class BaseCountVO {

    @Schema(description = "时间类型")
    private Integer interval;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;


}
