package com.sn.platform.module.rules.components;

import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * <h1>数据存储节点</h1>
 * @author laona
 * @since 2024-07-23
 */
@Slf4j
@LiteflowComponent(name = "数据存储节点")
public class StoreDataNode extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        RuleModelContext context = this.getContextBean(RuleModelContext.class);
        Message message = context.getMessage();
        List<?> result = context.getResult();
        List<RuleDO> ruleList = context.getRuleList();
        log.info("store log ====>>> message:[{}], ruleList:[{}], resultList: [{}]", message, ruleList, result);
    }
    
}
