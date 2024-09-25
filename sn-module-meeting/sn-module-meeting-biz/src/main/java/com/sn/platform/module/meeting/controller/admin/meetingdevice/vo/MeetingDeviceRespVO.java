package com.sn.platform.module.meeting.controller.admin.meetingdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 会议室设备绑定关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MeetingDeviceRespVO {

    @Schema(description = "会议室设备绑定关系id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12802")
    @ExcelProperty("会议室设备绑定关系id")
    private Long id;

    @Schema(description = "会议室id", example = "11032")
    @ExcelProperty("会议室id")
    private String meetingId;

    @Schema(description = "设备名称", example = "张三")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备code")
    @ExcelProperty("设备code")
    private String deviceCode;

    @Schema(description = "设备id", example = "2800")
    @ExcelProperty("设备id")
    private String deviceId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "所属产品")
    @ExcelProperty("所属产品")
    private String productName;

    @Schema(description = "安装位置")
    @ExcelProperty("安装位置")
    private String devicePlace;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

}