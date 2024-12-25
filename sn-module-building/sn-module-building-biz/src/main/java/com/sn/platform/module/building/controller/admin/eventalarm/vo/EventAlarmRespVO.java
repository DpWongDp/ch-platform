package com.sn.platform.module.building.controller.admin.eventalarm.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产类型信息管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EventAlarmRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14549")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "任务编号")
    @ExcelProperty("任务编号")
    private String orderCode;

    @Schema(description = "任务名称", example = "王五")
    @ExcelProperty("任务名称")
    private String orderName;
    @Schema(description = "告警编号")
    @ExcelProperty("告警编号")
    private String alarmCode;
    @Schema(description = "告警类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("告警类型")
    private Integer alarmType;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警等级")
    private Integer alarmLevel;

    @Schema(description = "巡更时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("巡更时间")
    private LocalDateTime keepWatchTime;

    @Schema(description = "抓拍时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("抓拍时间")
    private LocalDateTime snapTime;

    @Schema(description = "汇报时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("汇报时间")
    private LocalDateTime reportTime;

    @Schema(description = "汇报人")
    @ExcelProperty("汇报人")
    private String reportUser;

    @Schema(description = "告警内容")
    @ExcelProperty("告警内容")
    private String alarmContent;
    /**
     * 汇报人名字
     */
    @Schema(description = "汇报人名字")
    @ExcelProperty("汇报人名字")
    private String reportUserName;
    @Schema(description = "抓拍图片")
    @ExcelProperty("抓拍图片")
    private String snapPicture;

    @Schema(description = "告警工单状态", example = "1")
    @ExcelProperty("告警工单状态")
    private String status;
    /**
     * 资产id
     */
    @Schema(description = "资产id", example = "1")
    @ExcelProperty("资产id")
    private Long assetId;
    @Schema(description = "资产编号")
    @ExcelProperty("资产编号")
    private String assetNumber;

    @Schema(description = "资产名称", example = "张三")
    @ExcelProperty("资产名称")
    private String assetName;

    @Schema(description = "处理人")
    @ExcelProperty("处理人")
    private String handleUser;
    @Schema(description = "处理人名字")
    @ExcelProperty("处理人名字")
    private String handleUserName;
    @Schema(description = "处理人电话")
    @ExcelProperty("处理人电话")
    private String handlePhone;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    @ExcelProperty("处理图片URL")
    private String handleUrl;

    @Schema(description = "说明")
    @ExcelProperty("说明")
    private String handleRemarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "摄像头列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("摄像头列表")
    private List<DeviceRespDTO> list;
}