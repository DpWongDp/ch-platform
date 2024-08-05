package com.sn.platform.module.rules.components;

import cn.hutool.json.JSONUtil;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.enums.rule.RuleConditionTypeEnum;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

/**
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "channelNumCmp", name = "数值分支组件")
public class ChannelNumComponent extends NodeComponent {
    
    private static String convertQlExpress(RuleDO rule) {
        RuleConditionTypeEnum conditionTypeEnum = RuleConditionTypeEnum.of(rule.getModelExpress());
        if (RuleConditionTypeEnum.btw.equals(conditionTypeEnum)) {
            String[] values = rule.getModelValue().split(",");
            return String.format(
                    "Integer.parseInt(String.valueOf(%s)) >= Integer.parseInt(String.valueOf(%s)) && Integer.parseInt(String.valueOf(%s)) <= Integer.parseInt(String.valueOf(%s))",
                    rule.getModelCode(),
                    values[0].trim(),
                    rule.getModelCode(),
                    values[1].trim()
            );
        }
        if (RuleConditionTypeEnum.nbtw.equals(conditionTypeEnum)) {
            String[] values = rule.getModelValue().split(",");
            return String.format(
                    "Integer.parseInt(String.valueOf(%s)) < Integer.parseInt(String.valueOf(%s)) || Integer.parseInt(String.valueOf(%s)) > Integer.parseInt(String.valueOf(%s))",
                    rule.getModelCode(),
                    values[0].trim(),
                    rule.getModelCode(),
                    values[1].trim()
            );
        }
        if (RuleConditionTypeEnum.eq.equals(conditionTypeEnum)) {
            return String.format(
                    "Objects.equals(Integer.parseInt(String.valueOf(%s)), Integer.parseInt(String.valueOf(%s)))",
                    rule.getModelCode(),
                    rule.getModelValue()
            );
        }
        return String.format(
                "Integer.parseInt(String.valueOf(%s)) %s Integer.parseInt(String.valueOf(%s))",
                rule.getModelCode(),
                conditionTypeEnum.getCondition(),
                rule.getModelValue()
        );
    }
    
    @Override
    public void process() throws Exception {
        RulesContext context = this.getContextBean(RulesContext.class);
        log.debug("数值分支组件 - 接受参数: [{}]", JSONUtil.toJsonStr(context));
        
        Message message = this.getRequestData();
        RuleDO rule = context.getRuleDO();
        
        DefaultContext<String, Object> valueContext = new DefaultContext<>();
        valueContext.putAll(message.getPayload());
        ExpressRunner runner = new ExpressRunner();
        String expressStr = convertQlExpress(rule);
        Boolean result = (Boolean) runner.execute(expressStr, valueContext, null, false, true);
        log.info("数值分支组件 -- QL 表达式处理结果: [{}]", result);
        
        // 结果为 true 表示符合规则(需要处理结果)， false 表示不符合规则(不需要处理结果)
        this.setIsEnd(!result);
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("数值分支组件: [{}]", e.getLocalizedMessage(), e);
        this.setIsEnd(true);
        super.onError(e);
    }
    
}
