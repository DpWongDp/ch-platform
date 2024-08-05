package com.sn.platform.module.rules.components;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <h1>规则匹配节点</h1>
 * 根据预定义规则检查数据是否满足触发条件
 *
 * @author laona
 * @since 2024-07-23
 */
@Slf4j
@LiteflowComponent(name = "规则匹配节点")
public class MatchRulesNode extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        RuleModelContext ruleModelContext = this.getContextBean(RuleModelContext.class);
        Message message = ruleModelContext.getMessage();
        List<RuleDO> ruleList = ruleModelContext.getRuleList();
        
        Map<String, Object> payload = message.getPayload();
        final List<String> errList = new ArrayList<>();
        final List<String> resultList = new ArrayList<>();
        ruleList.forEach(rule -> matchModelWithMessage(rule, payload, errList, resultList));
        if (log.isDebugEnabled() && !errList.isEmpty()) {
            log.warn("express rule error:{}", errList);
        }
        if (log.isDebugEnabled() && !resultList.isEmpty()) {
            log.info("express rule result:{}", resultList);
        }
        if (CollectionUtil.isEmpty(resultList)) {
            if (log.isDebugEnabled()) {
                log.warn("express rule result is empty");
            }
            endingOfCurrentNode();
            return;
        }
        // 结果
        ruleModelContext.setResult(resultList);
    }
    
    private void matchModelWithMessage(RuleDO rule,
                                       Map<String, Object> payload,
                                       List<String> errList,
                                       List<String> resultList) {
        String modelCode = rule.getModelCode();
        String modelExpress = rule.getModelExpress();
        String modelValue = rule.getModelValue();
        Object modelKey = payload.get(modelCode);
        if (StrUtil.isBlankIfStr(modelKey)) {
            if (log.isDebugEnabled()) {
                log.info("[matchModelWithMessage] payload property:[{}] is empty", modelCode);
            }
            endingOfCurrentNode();
            return;
        }
        String express = modelCode + modelExpress + modelValue;
        if (log.isDebugEnabled()) {
            log.info("express: [{}]", express);
        }
        ExpressRunner runner = new ExpressRunner(false, true);
        // context.putAll(payload);
        try {
            Boolean needHandle = (Boolean) runner.execute(express, new DefaultContext<>(), errList, true, true);
            if (needHandle) {
                resultList.add(rule.getId());
            }
        } catch (Exception e) {
            log.error("express rule error", e);
        }
    }
    
    private void endingOfCurrentNode() {
        setIsEnd(true);
    }
}
