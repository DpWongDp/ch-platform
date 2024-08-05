package com.sn.platform.module.bpm.service.task.handler;

import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.task.BpmTaskEventTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * <h1>随手拍结果处理</h1>
 * @author laona
 * @since 2023/11/2
 */
@Component
@Slf4j
public class CasualPhotoBizHolderImpl extends BizHandler {

    // FIXME RPC注入问题
//    @Resource
//    private CasualPhotoApi casualPhotoApi;

    @Override
    boolean handler(TaskRespResultDTO result) {
        // TODO 具体业务处理方法
        return false;
    }

    @Override
    BpmTaskEventTypeEnum getEventType() {
        return BpmTaskEventTypeEnum.RISK_CASUAL_PHOTO_TASK;
    }
}
