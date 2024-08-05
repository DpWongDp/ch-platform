package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "事件管理 - 事件中心业务传入更新 Request DTO")
@Data
@ToString(callSuper = true)
public class CenterOrderBusinessReqDTO {

    @Schema(description = "事件类型(详见字典event_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "事件类型(详见字典event_type)不能为空")
    private Integer eventType;

    @Schema(description = "根据实际业务传入", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 根据实际业务传入 不能为空")
    private Integer status;

    @Schema(description = "业务的唯一标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "业务的唯一标识")
    private String businessKey;

    @Schema(description = "发起人用户Id")
    private Long userId;

    @Schema(description = "deviceCode")
    private String deviceCode;

    @Schema(description = "deviceId")
    private String deviceId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "事件名称")
    private String eventName;

    @Schema(description = "事件级别")
    private Integer eventLevel;

    @Schema(description = "扩展字段")
    private String extended;

    @Schema(description = "事件产生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime eventTime;

    @Schema(description = "发起人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4553")
    private String originId;
}
