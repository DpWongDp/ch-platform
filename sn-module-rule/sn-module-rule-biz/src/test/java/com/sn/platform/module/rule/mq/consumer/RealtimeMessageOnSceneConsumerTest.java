package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.rule.enums.MessageTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import reactor.core.publisher.Flux;

import java.util.Map;

@Slf4j
@SpringBootTest
class RealtimeMessageOnSceneConsumerTest {

    @Autowired
    private RealtimeMessageOnSceneConsumer realtimeMessageOnSceneConsumer;

    @Test
    void accept() throws InterruptedException {
        Flux<Message<CustomMessage>> messageFlux = Flux.just(new Message<>() {
            @Override
            public CustomMessage getPayload() {
                String jsonStr = """
                                            {
                                "messageId": "message_id_tesssssssssssssssssst",
                                "thingId": "test_electricity",
                                "payload": {
                                    "WP": "30"
                                },
                                "timestamp": 1737008544696,
                                "tenantId": 1873561897519247362
                            }""";
                CustomMessage message = JSONUtil.toBean(jsonStr, CustomMessage.class);
                message.setMessageType(MessageTypeEnum.RULE_MESSAGE);
                return message;
            }

            @Override
            public MessageHeaders getHeaders() {
                return new MessageHeaders(Map.of());
            }
        });
        // realtimeMessageOnSceneConsumer.accept(messageFlux);

        // Thread.sleep(20000);
    }


    @BeforeEach
    public void init() {
        final Long testerId = 1873561899075334146L;
        final Long testerTenantId = 1873561897519247362L;
        TenantContextHolder.setTenantId(testerTenantId);
        LoginUser loginUser = new LoginUser();
        loginUser.setTenantId(testerTenantId);
        loginUser.setId(testerId);
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
    }

}