package com.sn.platform.module.assets.controller.admin.deviceruntime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备运行时长记录 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceRunTimeBaseVO {

    @Schema(description = "类型,online在线 offline离线 running运行 fault故障", example = "1")
    private String type;

    @Schema(description = "设备名称", example = "赵六")
    private String deviceName;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "运行状态,0未启动 1运行中")
    private Integer runState;

    @Schema(description = "年")
    private Integer year;

    @Schema(description = "月")
    private Integer month;

    @Schema(description = "日")
    private Integer day;

    @Schema(description = "小时")
    private Integer hour;

    @Schema(description = "分")
    private Integer minute;

}
