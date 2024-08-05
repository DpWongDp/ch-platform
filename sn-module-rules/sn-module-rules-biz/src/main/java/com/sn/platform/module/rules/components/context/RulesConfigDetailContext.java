package com.sn.platform.module.rules.components.context;

import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * <h1>规则配置和规则参数的集合类</h1>
 * 规则配置 + 单条规则参数的 bean，两者关系是 1:1，方便后续统计
 * @author laona
 * @since 2024/4/8
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RulesConfigDetailContext extends RuleDO {
    /**
     * 配置 ID
     */
    private String configId;
    /**
     * 配置名称
     */
    private String configName;
    /**
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 关联工艺
     */
    private String projectTechnology;
}
