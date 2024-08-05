package com.sn.platform.module.rules.components;

import cn.hutool.json.JSONUtil;
import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

/**
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "channelBoolCmp", name = "布尔分支组件")
public class ChannelBoolComponent extends NodeComponent {

    @Override
    public void process() throws Exception {
        RulesContext context = this.getContextBean(RulesContext.class);
        log.info("布尔分支组件 -- 参数: [{}]", JSONUtil.toJsonStr(context));
        Message message = this.getRequestData();
        RuleDO rule = context.getRuleDO();
        DefaultContext<String, Object> valueContext = new DefaultContext<>();
        valueContext.putAll(message.getPayload());
        ExpressRunner runner = new ExpressRunner();
        Boolean result = (Boolean) runner.execute(
                String.format(
                        "Objects.equals(Boolean.parseBoolean(String.valueOf(%s)), Boolean.parseBoolean(String.valueOf(%s)))",
                        rule.getModelCode(),
                        rule.getModelValue()
                ),
                valueContext, null, false, true);
        log.info("布尔分支组件 -- QL 表达式处理结果: [{}]", result);
        
        // 结果为 true 表示符合规则(需要处理结果)， false 表示不符合规则(不需要处理结果)
        this.setIsEnd(!result);
    }
    
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("布尔分支组件 : [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
    }
}
