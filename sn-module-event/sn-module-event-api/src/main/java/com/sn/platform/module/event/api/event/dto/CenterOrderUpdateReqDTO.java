package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "事件管理 - 事件中心更新 Request VO")
@Data
@ToString(callSuper = true)
public class CenterOrderUpdateReqDTO {

    @Schema(description = "事件产生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime eventTime;

    @Schema(description = "事件类型(详见字典event_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "事件类型(详见字典event_type)不能为空")
    private Integer eventType;

    @Schema(description = "事件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String eventCode;

    @Schema(description = "处理状态 0待处理 1处理中 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0待处理 1处理中 2已处理不能为空")
    private Integer status;

    @Schema(description = "发起人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4553")
    private String originId;

    @Schema(description = "处理人", example = "23952")
    private String handlerId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "事件名称", example = "王五")
    private String eventName;

    @Schema(description = "发起人部门id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String originDeptId;

    @Schema(description = "发起人名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String originName;

    @Schema(description = "发起人部门名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String originDeptName;

    @Schema(description = "事件id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6030")
    private String id;

    @Schema(description = "业务的唯一标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "业务的唯一标识")
    private String businessKey;
}
