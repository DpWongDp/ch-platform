package com.sn.platform.module.risk.controller.admin.casualphoto.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <h1>随手拍流程审核通过请求VO</h1>
 * @author laona
 * @since 2023/11/3
 */
@Schema(description = "管理后台 - 随手拍处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CasualPhotoHandleReqVO extends BpmTaskHandleReqDTO {

    @Override
    public BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.RISK_CASUAL_PHOTO_TASK;
    }
}
