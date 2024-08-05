package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <h1>维保处理 Request VO</h1>
 * @author 林桂
 * @since 2023/11/11
 */
@Schema(description = "管理后台 - 维保处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TemplateOrderHandlingReqVo extends BpmTaskHandleReqDTO {
    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.MAINTENANCE_TASK;
    }

    @Schema(description = "bpm任务编号", example = "16995")
    private String procTaskId;
}
