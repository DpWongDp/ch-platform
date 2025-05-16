package com.sn.platform.module.security.controller.admin.alarmrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 告警记录处理 Request VO")
@Data
public class AlarmRecordHandleReqVO {

    @Schema(description = "ids", example = "25042")
    private List<String> ids;

    @Schema(description = "处理结果,详见字典(alarm_handle_result)")
    private Integer handleResult;

    @Schema(description = "处理意见")
    private String handleSuggestion;

    @Schema(description = "处理人ID")
    private String handlerId;

    @Schema(description = "处理人名字")
    private String handlerName;
}