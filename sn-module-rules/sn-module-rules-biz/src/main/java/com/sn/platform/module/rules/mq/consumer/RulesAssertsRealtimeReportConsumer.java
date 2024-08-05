package com.sn.platform.module.rules.mq.consumer;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.core.FlowExecutor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.function.Consumer;

/**
 * <h1> 处理设备实时上报数据 </h1>
 * 处理资产模块推送到 MQ 的消息队列，当前消费者主要是将子系统实时上报的数据对规则引擎的 MQ 队列进行饲喂
 * @author laona
 * @since 2024/3/22
 */
@Slf4j
@Component
public class RulesAssertsRealtimeReportConsumer implements Consumer<Message> {
    
    @Resource
    private FlowExecutor flowExecutor;
    
    /**
     * 消费者： 当前数据只进行判断，如果 redis 中存在当前数据的规则，则将数据推送到MQ
     * @param message the input argument
     */
    @Override
    public void accept(Message message) {
        log.info("处理设备实时上报数据: [{}]", JSONUtil.toJsonStr(message));
        // 1. 判断消息有效性
        if (ObjectUtil.isNull(message) || !message.isLegalParam()) {
            log.debug("设备实时消息无效: [{}]", JSONUtil.toJsonStr(message));
            return;
        }
  
        // liteflow 执行
        flowExecutor.execute2Resp("modelRuleChain", message, RulesContext.class);
    }
    
}
