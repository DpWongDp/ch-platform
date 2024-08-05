package com.sn.platform.module.rules.service.mq;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rules.message.Message;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Consumer;

@Slf4j
// @Component
public class TestReceiveConsumer implements Consumer<Message> {

    @Override
    public void accept(Message message) {
        log.info("收到消息: [{}]", JSONUtil.toJsonStr(message));
    }
}