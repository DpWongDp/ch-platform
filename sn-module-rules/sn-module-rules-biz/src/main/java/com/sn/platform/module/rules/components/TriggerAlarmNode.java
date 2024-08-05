package com.sn.platform.module.rules.components;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * <h1>告警触发节点</h1>
 * @author laona
 * @since 2024-07-23
 */
@Slf4j
@LiteflowComponent(name = "告警触发节点")
public class TriggerAlarmNode extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        RuleModelContext ruleModelContext = this.getContextBean(RuleModelContext.class);
        
        List<?> result = ruleModelContext.getResult();
        if (CollectionUtil.isEmpty(result)) {
            return;
        }
        log.info("result:{}", result);
    }
    
}
