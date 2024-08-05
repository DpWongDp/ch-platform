package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author LLD
 * @date 2023/11/6
 */
@Schema(description = "管理后台 - 风险评估任务处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessTaskRiskHandleReqVO extends BpmTaskHandleReqDTO {

    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.RISK_ASSESSMENT_TASK_RISK;
    }

}
