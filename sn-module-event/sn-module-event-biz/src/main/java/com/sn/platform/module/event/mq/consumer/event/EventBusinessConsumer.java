package com.sn.platform.module.event.mq.consumer.event;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.event.controller.admin.centerorder.vo.CenterOrderUpdateReqVO;
import com.sn.platform.module.event.convert.centerorder.CenterOrderConvert;
import com.sn.platform.module.event.mq.message.event.EventBusinessSendMessage;
import com.sn.platform.module.event.service.centerorder.CenterOrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.function.Consumer;

@Slf4j
@Component
public class EventBusinessConsumer implements Consumer<EventBusinessSendMessage> {

    @Resource
    CenterOrderService centerOrderService;

    @Override
    public void accept(EventBusinessSendMessage eventBusinessSendMessage) {
        log.info("收到事件消息: [{}]", JSONUtil.toJsonStr(eventBusinessSendMessage));
        CenterOrderUpdateReqVO updateReqVO = CenterOrderConvert.INSTANCE.convertYwMessDo(eventBusinessSendMessage);
        centerOrderService.updateBusiness(updateReqVO);
    }

}
