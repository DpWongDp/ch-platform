package com.sn.platform.module.rules.components.context;

import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * <h1>物模型处理上下文</h1>
 * @author laona
 * @since 2024/1/11
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor(staticName = "of")
public class RuleModelContext {
    
    /**
     * 规则列表
     */
    private List<RuleDO> ruleList;
    /**
     * 处理结果集
     */
    private List<?> result;
    /**
     * 基础数据
     */
    private Message message;
}
