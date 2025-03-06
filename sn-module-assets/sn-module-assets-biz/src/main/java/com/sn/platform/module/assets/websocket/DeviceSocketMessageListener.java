package com.sn.platform.module.assets.websocket;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.websocket.config.WebSocketProperties;
import com.sn.platform.framework.websocket.core.listener.WebSocketMessageListener;
import com.sn.platform.framework.websocket.core.sender.WebSocketMessageSender;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceMetaReqVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceMetaVO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.websocket.message.DeviceReqMessage;
import com.sn.platform.module.assets.websocket.message.DeviceRespMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import java.util.Collections;
import java.util.List;

/**
 * <h1> WebSocket 处理器</h1>
 * @author laona
 * @since 2024/12/24
 */
@Slf4j
@Component
public class DeviceSocketMessageListener implements WebSocketMessageListener<DeviceReqMessage> {

    private static final String REPLY_TOPIC = "assets-device-realtime-message-reply";
    @Resource
    private WebSocketMessageSender webSocketMessageSender;
    @Resource
    private DeviceService deviceService;
    @Resource
    private WebSocketProperties webSocketProperties;

    @Override
    public void onMessage(WebSocketSession session, DeviceReqMessage reqMessage) {
        if (ObjectUtil.isNull(reqMessage)) {
            log.debug("[onMessage] receive message from sessionId:[{}] is null", session.getId());
            return;
        }
        DeviceMetaReqVO deviceMetaReqVO = new DeviceMetaReqVO();
        deviceMetaReqVO.setDeviceId(Long.valueOf(reqMessage.getDeviceId()));
        deviceMetaReqVO.setProperty(Collections.singletonList(reqMessage.getProperty()));
        Long oldTenantId = TenantContextHolder.getTenantId();
        TenantContextHolder.setIgnore(true);
        List<DeviceMetaVO> deviceMetaList = deviceService.getDeviceMetaList(deviceMetaReqVO);
        TenantContextHolder.setTenantId(oldTenantId);
        if (CollectionUtils.isEmpty(deviceMetaList)) {
            log.debug("[onMessage] receive device meta list is null");
            return;
        }
        deviceMetaList.stream().findFirst().ifPresent(deviceMeta -> {
            DeviceRespMessage respMessage = BeanUtil.toBean(reqMessage, DeviceRespMessage.class);
            respMessage.setTimestamp(deviceMeta.getTimestamp());
            respMessage.setValue(deviceMeta.getValue());
            respMessage.setFormatValue(deviceMeta.getValue());
            respMessage.setProperty(deviceMeta.getProperty());
            respMessage.setDeviceCode(deviceMeta.getDeviceCode());
            respMessage.setDeviceName(deviceMeta.getDeviceName());
            respMessage.setThirdId(deviceMeta.getThirdId());
            // 发送给所有用户
            webSocketMessageSender.sendObject(session.getId(), webSocketProperties.getPrefix() + REPLY_TOPIC, respMessage);
        });
    }

    @Override
    public String getType() {
        return webSocketProperties.getPrefix() + "assets-device-realtime-message-request";
    }
}
