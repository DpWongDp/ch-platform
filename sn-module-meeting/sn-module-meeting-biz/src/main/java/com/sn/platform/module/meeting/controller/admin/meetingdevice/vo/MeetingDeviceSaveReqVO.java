package com.sn.platform.module.meeting.controller.admin.meetingdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 会议室设备绑定关系新增/修改 Request VO")
@Data
public class MeetingDeviceSaveReqVO {

    @Schema(description = "会议室设备绑定关系id", example = "12802")
    private Long id;

    @Schema(description = "会议室id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11032")
    private String meetingId;

    @Schema(description = "设备ids逗号分隔开", requiredMode = Schema.RequiredMode.REQUIRED, example = "2800")
    private String deviceIds;

    @Schema(description = "备注")
    private String remarks;

}