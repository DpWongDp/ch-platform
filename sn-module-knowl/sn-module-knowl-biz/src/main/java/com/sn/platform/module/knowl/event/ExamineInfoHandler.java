package com.sn.platform.module.knowl.event;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.knowl.event.examineinfo.ExamineInfoEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 考核处理类
 * @author LLD
 * @date 2024/1/31
 */
@Slf4j
@Component
public class ExamineInfoHandler {

    private final CenterOrderApi centerOrderApi;

    public ExamineInfoHandler(CenterOrderApi centerOrderApi) {
        this.centerOrderApi = centerOrderApi;
    }

    /**
     * 推送考核到事件中心
     * @param event
     */
    @Async
    @EventListener
    public void pushToEvent(ExamineInfoEvent event) {
        // 推送到事件中心
        CenterOrderBusinessReqDTO reqDTO = new CenterOrderBusinessReqDTO();
        reqDTO.setEventType(EventTypeEnum.SAFETY_EXAM.getValue());
        reqDTO.setStatus(event.getState());
        reqDTO.setBusinessKey(String.valueOf(event.getId()));
        reqDTO.setUserId(event.getCreator());
        reqDTO.setExtended(event.getExtended());
        CommonResult<String> result = centerOrderApi.updateBusiness(reqDTO);
        if (result.isError()) {
            log.error("事件推送到事件中心失败: [{}], [{}], [{}]",
                    result.getMsg(), JSONObject.toJSON(event), JSONObject.toJSON(reqDTO));
        }
    }
}
