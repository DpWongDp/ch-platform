package com.sn.platform.module.security.controller.admin.parkingrecord.vo.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 停车场过车记录新增/修改 Request VO")
@Data
public class ParkingRecordSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20689")
    private String id;

    @Schema(description = "停车场名称", example = "李四")
    private String parkName;

    @Schema(description = "停车场编号")
    private String parkCode;

    @Schema(description = "车牌号")
    private String carNumber;

    @Schema(description = "车辆类型/停车类型(0:月保车辆;1:临时车辆)", example = "1")
    private Integer carType;

    @Schema(description = "进出类型(0:出;1:进)",example = "1")
    private Integer accessType;

    @Schema(description = "入场时间")
    private LocalDateTime inTime;

    @Schema(description = "入场图片路径")
    private String inCarPhoto;

    @Schema(description = "入场通行位置")
    private String inAccessLocation;

    @Schema(description = "出场时间")
    private LocalDateTime outTime;

    @Schema(description = "出场图片路径")
    private String outCarPhoto;

    @Schema(description = "出场通行位置")
    private String outAccessLocation;

    @Schema(description = "入场卡口相机通道编码")
    private String enterItcDevChnid;

    @Schema(description = "出场卡口相机通道编码")
    private String exitItcDevChnid;

    @Schema(description = "相机通道名称")
    private String channelName;
}