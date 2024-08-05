package com.sn.platform.module.rules.components;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * <h1>流程参数处理节点</h1>
 * 处理和格式化数据
 * @author laona
 * @since 2024-07-23
 */
@Slf4j
@LiteflowComponent(name = "流程参数处理节点")
public class ProcessDataNode extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        RuleModelContext ruleModelContext = this.getContextBean(RuleModelContext.class);
        Message message = ruleModelContext.getMessage();
        if (!message.isLegalParam()) {
            log.warn("非法消息: [{}]", message);
            endOfThisComponent();
        }
        
        // 上报的物模型
        Map<String, Object> payload = message.getPayload();
        if (CollectionUtil.isEmpty(payload)) {
            log.warn("设备: [{}] 上报的物模型 payload 为空", message.getThingId());
            endOfThisComponent();
        }
    }
    
    // 执行完当前节点，结束整个流程
    private void endOfThisComponent() {
        setIsEnd(true);
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        super.onError(e);
        log.error("[ProcessDataNode] 发生异常: [{}]", e.getLocalizedMessage());
        endOfThisComponent();
    }
    
}
