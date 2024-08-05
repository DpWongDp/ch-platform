package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <h1>报修处理 Request VO</h1>
 * @author 林桂
 * @since 2023/11/30
 */
@Schema(description = "管理后台 - 维保处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairOrderHandlingReqVo extends BpmTaskHandleReqDTO {
    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.MAINTENANCE_REPAIR_TASK;
    }
}
