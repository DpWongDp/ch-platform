package com.sn.platform.module.risk.event;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventStatusEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.risk.enums.inspectrecord.InspectRecordResultEnum;
import com.sn.platform.module.risk.event.inspectrecord.InspectRecordEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * <h1>安全检查记录处理类</h1>
 * @author laona
 * @since 2023/12/13
 */
@Slf4j
@Component
public class InspectRecordHandler {
    
    @Resource
    private CenterOrderApi centerOrderApi;
    
    @Async
    @EventListener
    public void inspectRecordToOrderCenterEventHandler(InspectRecordEvent event) {
        // 推送到事件中心
        CenterOrderBusinessReqDTO reqDTO = new CenterOrderBusinessReqDTO();
        reqDTO.setEventType(EventTypeEnum.SAFETY_INSPECTION.getValue());
        reqDTO.setStatus(convertInspectRecordResultToEventStatus(event.getInspectState()));
        reqDTO.setBusinessKey(String.valueOf(event.getId()));
        reqDTO.setUserId(event.getCreator());
        CommonResult<String> result = centerOrderApi.updateBusiness(reqDTO);
        if (result.isError()) {
            log.error("事件推送到事件中心失败: [{}], [{}], [{}]",
                    result.getMsg(), JSONObject.toJSON(event), JSONObject.toJSON(reqDTO));
        }
    }
    
    
    /**
     * 安全检查记录结果转成事件状态
     * <p>
     * 详细见: {@linkplain EventStatusEnum 事件中心状态}，{@linkplain InspectRecordResultEnum 安全检查记录结果}
     * 待处理(未检查)→已处理(已检查)
     * @param inspectResult 检查结果
     * @return {@linkplain EventStatusEnum 事件中心状态} 数值
     */
    private Integer convertInspectRecordResultToEventStatus(Byte inspectResult) {
        if (ObjectUtil.isNull(inspectResult)) {
            return EventStatusEnum.PENDING.getValue();
        }
        // 不及格跟及格都是完成状态
        if (InspectRecordResultEnum.UNQUALIFIED.ordinal() == inspectResult
                || InspectRecordResultEnum.QUALIFIED.ordinal() == inspectResult) {
            return EventStatusEnum.FIN.getValue();
        }
        log.error("隐患汇总记录状态转成事件状态失败: [{}]", inspectResult);
        throw ServiceExceptionUtil.exception("状态转换失败");
    }
}
