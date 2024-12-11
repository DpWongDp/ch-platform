package com.sn.platform.module.assets.util.message;

import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

/**
 * <h1>设备反控接口</h1>
 * @author laona
 * @since 2024/12/9
 */
@Slf4j
@Component
public class FunctionInvokeUtil {

    @Resource
    private MqttMessageGatewayUtil messageGatewayUtil;

    public String sendWithResponse(String topic, DeviceControlReqMessageDTO reqMessageDTO) {
        if (!StringUtils.hasText(topic)) {
            log.warn("[sendWithResponse] 发送 topic 不能为空, message: [{}]", reqMessageDTO);
            return null;
        }
        if (ObjectUtils.isEmpty(reqMessageDTO) || !StringUtils.hasText(reqMessageDTO.getMessageId())) {
            log.warn("[sendWithResponse] messageId 不能为空, message: [{}]", reqMessageDTO);
            return null;
        }
        return null;
    }
}
