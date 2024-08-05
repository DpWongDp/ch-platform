package com.sn.platform.module.rules.components.context;

import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * <h1>规则上下文</h1>
 *
 * @author laona
 * @since 2024/4/15
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor(staticName = "of")
public class RulesContext {
    
    /**
     * 当前匹配规则
     */
    private RuleDO ruleDO;
    /**
     * 规则执行
     */
    private RuleExecuteDO executeDO;
    /**
     * 规则明细(内含工艺计划)
     */
    private RulesConfigDetailContext detailContext;
    
    /**
     * 是否需要处理结果（默认不处理）
     * true 会进行结果处理， false 不进行结果处理
     */
    private Boolean toSendResult = false;
}
