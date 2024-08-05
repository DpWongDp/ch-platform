package com.sn.platform.module.rules.components;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.enums.rule.RuleConditionTypeEnum;
import com.sn.platform.module.rules.enums.rule.RuleDataTypeEnum;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeSwitchComponent;
import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.Resource;

/**
 * <h1>分支选择器</h1>
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "channelSelectorCmp", name = "分支选择器")
public class ChannelSelectorComponent extends NodeSwitchComponent {
    
    @Resource
    private RuleService ruleService;
    
    @Override
    public String processSwitch() throws Exception {
        
        RuleExecuteDO ruleExecuteDO = this.getCurrLoopObj();
        RuleDO rule = ruleService.getBaseMapper()
                .selectOne(
                        Wrappers.<RuleDO>lambdaQuery()
                                .eq(RuleDO::getId, ruleExecuteDO.getRuleId())
                                .eq(RuleDO::getEnabled, 1)
                );
        
        // 没有查询到规则就停止
        if (ObjectUtil.isNull(rule)) {
            log.warn("规则为空: [{}], [{}]", ruleExecuteDO.getRuleId(), ruleExecuteDO.getRuleName());
            setIsEnd(true);
            return StrUtil.EMPTY;
        }
        
        // 将物模型表达转换一下
        RuleConditionTypeEnum conditionTypeEnum = RuleConditionTypeEnum.of(rule.getModelExpress());
        rule.setModelExpress(conditionTypeEnum.getCondition());
        
        // 填充上下文，传递到下一个节点
        RulesContext rulesContext = this.getContextBean(RulesContext.class);
        rulesContext.setRuleDO(rule);
        rulesContext.setExecuteDO(ruleExecuteDO);
        
        Assert.notBlank(rule.getModelType(), "物模型类型不能为空");
        // 选择逻辑
        return covertToChannelComponent(rule.getModelType());
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("分支选择器 - 发生错误: [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
        // 发生异常则结束整个流程
        setIsEnd(true);
    }
    
    /**
     * 根据数据类型决定对应的类型选择
     * @param dataType 数据类型
     * @return channel组件
     */
    private String covertToChannelComponent(String dataType) {
        if (RuleDataTypeEnum.number.name().equals(dataType)) {
            return "channelNumCmp";
        } else if (RuleDataTypeEnum.bool.name().equals(dataType)) {
            return "channelBoolCmp";
        }
        return StrUtil.EMPTY;
    }
}
