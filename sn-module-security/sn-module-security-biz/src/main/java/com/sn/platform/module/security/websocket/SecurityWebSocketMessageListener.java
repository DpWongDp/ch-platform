package com.sn.platform.module.security.websocket;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.websocket.config.WebSocketProperties;
import com.sn.platform.framework.websocket.core.listener.WebSocketMessageListener;
import com.sn.platform.framework.websocket.core.sender.WebSocketMessageSender;
import com.sn.platform.module.security.websocket.message.AlarmRecordMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

/**
 * <h1>安全消息 websocket 发送者</h1>
 * @author laona
 * @since 2025/5/26
 */
@Slf4j
@Component
public class SecurityWebSocketMessageListener implements WebSocketMessageListener<AlarmRecordMessage> {

    @Resource
    private WebSocketProperties webSocketProperties;
    @Resource
    private WebSocketMessageSender webSocketMessageSender;

    @Override
    public void onMessage(WebSocketSession session, AlarmRecordMessage message) {
        if (ObjectUtil.isNull(message)) {
            log.warn("[onMessage] receive message from sessionId:[{}] is null", session.getId());
            return;
        }
        webSocketMessageSender.sendObject("alarm-record-to-bim", JSONUtil.toJsonStr(message));
    }

    @Override
    public String getType() {
        return webSocketProperties.getPrefix() + "alarm-record-message-receive";
    }
}
