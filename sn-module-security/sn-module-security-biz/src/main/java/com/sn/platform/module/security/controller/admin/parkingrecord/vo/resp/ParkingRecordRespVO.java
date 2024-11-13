package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 停车场过车记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ParkingRecordRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20689")
    @ExcelProperty("id")
    private String id;

    @Schema(description = "停车场名称", example = "李四")
    @ExcelProperty("停车场名称")
    private String parkName;

    @Schema(description = "停车场编号")
    @ExcelProperty("停车场编号")
    private String parkCode;

    @Schema(description = "车牌号")
    @ExcelProperty("车牌号")
    private String carNumber;

    @Schema(description = "车辆类型/停车类型(0:月保车辆;1:临时车辆)", example = "1")
    @ExcelProperty("车辆类型/停车类型(0:月保车辆;1:临时车辆)")
    private Integer carType;

    @Schema(description = "进出类型(0:出;1:进)",example = "1")
    @ExcelProperty("进出类型(0:出;1:进)")
    private Integer accessType;

    @Schema(description = "入场时间")
    @ExcelProperty("入场时间")
    private LocalDateTime inTime;

    @Schema(description = "入场图片路径")
    @ExcelProperty("入场图片路径")
    private String inCarPhoto;

    @Schema(description = "入场通行位置")
    @ExcelProperty("入场通行位置")
    private String inAccessLocation;

    @Schema(description = "出场时间")
    @ExcelProperty("出场时间")
    private LocalDateTime outTime;

    @Schema(description = "出场图片路径")
    @ExcelProperty("出场图片路径")
    private String outCarPhoto;

    @Schema(description = "出场通行位置")
    @ExcelProperty("出场通行位置")
    private String outAccessLocation;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}