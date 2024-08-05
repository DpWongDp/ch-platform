package com.sn.platform.module.rules.components.context;

import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author laona
 * @since 2024/1/12
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor(staticName = "of")
public class RuleIteratorContext {
    
    /**
     * 规则
     */
    private RuleDO rule;
    
    /**
     * 基础数据
     */
    private Message message;
}
