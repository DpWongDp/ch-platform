package com.sn.platform.module.security.controller.admin.alarmorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Schema(description = "管理后台 - 告警工单新增/修改 Request VO")
@Data
public class AlarmOrderSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22989")
    private String id;

    @Schema(description = "告警记录ID", example = "27682")
    @NotBlank(message = "告警记录不能为空")
    private String alarmRecordId;

    @Schema(description = "工单名称", example = "赵六")
    private String name;

    @Schema(description = "工单编号")
    private String code;

    @Schema(description = "工单内容")
    private String content;

    @Schema(description = "处理人ID", example = "22337")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    private String handlerName;

    @Schema(description = "处理人电话")
    private String handlerMobile;

    @Schema(description = "附件url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "流程实例ID", example = "12904")
    private String instanceId;

    @Schema(description = "工单状态，详见字典(security_alarm_order_state)")
    private Integer state;

    @Schema(description = "是否解决，0 未解决 1已解决")
    private Integer solve;

    @Schema(description = "备注")
    private String remarks;

}