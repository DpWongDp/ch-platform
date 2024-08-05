package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 事件中心 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CenterOrderBaseVO {

    @Schema(description = "事件产生时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime eventTime;

    @Schema(description = "事件类型(详见字典event_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "事件类型(详见字典event_type)不能为空")
    private Integer eventType;

    @Schema(description = "事件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件编码不能为空")
    private String eventCode;

    @Schema(description = "处理状态 0待处理 1处理中 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0待处理 1处理中 2已处理不能为空")
    private Integer status;

    @Schema(description = "发起人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4553")
    @NotNull(message = "发起人不能为空")
    private String originId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "发起人部门id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发起人部门不能为空")
    private String originDeptId;

    @Schema(description = "发起人名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发起人名称不能为空")
    private String originName;

    @Schema(description = "发起人部门名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "发起人部门名称不能为空")
    private String originDeptName;

    @Schema(description = "业务的唯一标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "业务的唯一标识")
    private String businessKey;

    @Schema(description = "设备id")
    private String deviceId;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "事件名称")
    @NotNull(message = "事件名称")
    private String eventName;

    @Schema(description = "事件级别")
    @NotNull(message = "事件级别")
    private Integer eventLevel;

    @Schema(description = "扩展字段")
    private String extended;
}
