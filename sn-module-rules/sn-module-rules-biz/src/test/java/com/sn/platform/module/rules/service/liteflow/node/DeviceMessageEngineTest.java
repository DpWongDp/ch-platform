package com.sn.platform.module.rules.service.liteflow.node;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.enums.MessageTypeEnum;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.flow.LiteflowResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

/**
 * @author laona
 * @since 2024-07-29
 */
@Slf4j
@SpringBootTest
public class DeviceMessageEngineTest {
    
    @Autowired
    private FlowExecutor flowExecutor;
    
    @Test
    void contentLoad() {
        Message message = new Message();
        message.setThingId("db006");
        message.setMessageId(IdUtil.simpleUUID());
        message.setPayload(MapUtil.of("ONLINE", 1));
        message.setMessageType(MessageTypeEnum.RULE_MESSAGE);
        message.setTimestamp(LocalDateTimeUtils.getTimestamp());
        RuleModelContext ruleModelContext = RuleModelContext.of(
                new ArrayList<>(), new ArrayList<>(), message
        );
        
        LiteflowResponse response = flowExecutor.execute2Resp("deviceRuleChain", null, ruleModelContext);
        log.info("response: {}", response);
    }
}
