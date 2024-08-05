package com.sn.platform.module.security.controller.admin.videobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class VideoBindListVO {

    @Schema(description = "轮询时间")
    private Integer pollTime ;
    /**
     * 第三方编号
     */
    @Schema(description = "绑定设备列表", example = "17717")
    private List<String> videoList;
}
