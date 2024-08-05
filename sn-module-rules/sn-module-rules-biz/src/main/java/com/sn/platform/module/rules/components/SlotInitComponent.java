package com.sn.platform.module.rules.components;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.message.Message;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.Resource;

/**
 * <h1>节点初始化组件</h1>
 * 当前节点会对数据进行初始化和检查。
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "initCmp", name = "插槽初始化")
public class SlotInitComponent extends NodeComponent {
    
    @Resource
    private RuleExecuteService executeService;
    
    @Override
    public void process() throws Exception {
        this.getRequestData();
        this.getContextBean(RulesContext.class);
        // RuleDO ruleDO = this.getContextBean(RuleDO.class);
        // RuleExecuteDO executeDO = this.getContextBean(RuleExecuteDO.class);
        // RulesConfigDetailContext detailContext = this.getContextBean(RulesConfigDetailContext.class);
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("插槽初始化: [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
    }
    
    @Override
    public boolean isEnd() {
        Message message = this.getRequestData();
        return ObjectUtil.isNull(message);
    }
}
