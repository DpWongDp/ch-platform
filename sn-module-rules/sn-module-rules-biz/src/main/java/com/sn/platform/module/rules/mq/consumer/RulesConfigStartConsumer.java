package com.sn.platform.module.rules.mq.consumer;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.service.configrulebind.ConfigRuleBindService;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.sn.platform.module.rules.service.ruleconfig.RuleConfigService;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.function.Consumer;

/**
 * <h1>启动规则配置消费者</h1>
 * 消费队列
 * @author laona
 * @since 2024/4/22
 */
@Slf4j
@Component
@SuppressWarnings("Duplicates")
public class RulesConfigStartConsumer implements Consumer<RuleConfigDO> {
    
    @Resource
    private RuleExecuteService executeService;
    @Resource
    private RuleConfigService configService;
    @Resource
    private ConfigRuleBindService ruleBindService;
    @Resource
    private RuleService ruleService;
    
    @Override
    public void accept(RuleConfigDO message) {
        if (ObjectUtil.isNull(message) && message.getRespStartTime().isBefore(LocalDateTimeUtil.now())) {
            log.info("当前消息不能被处理: [{}]", JSONUtil.toJsonStr(message));
            return;
        }
        RuleConfigDO ruleConfigDO = configService.getBaseMapper().selectById(message.getId());
        ruleBindService.getBaseMapper()
                .selectList(Wrappers.<ConfigRuleBindDO>lambdaQuery()
                        .eq(ConfigRuleBindDO::getConfigId, ruleConfigDO.getId())
                )
                .parallelStream()
                .map(bind -> ruleService.getBaseMapper().selectById(bind.getRuleId()))
                .map(rule -> getRuleExecuteCreateReqVO(rule, ruleConfigDO))
                .peek(this::deleteRuleExecute)
                .forEach(executeService::createRuleExecute);
    }
    
    
    /**
     * 通过规则记录和规则配置记录创建规则执行创建 VO
     *
     * @param rule         规则记录
     * @param ruleConfigDO 规则配置记录
     * @return 规则执行创建 VO
     */
    private @NotNull RuleExecuteCreateReqVO getRuleExecuteCreateReqVO(RuleDO rule, RuleConfigDO ruleConfigDO) {
        RuleExecuteCreateReqVO createReqVO = new RuleExecuteCreateReqVO();
        createReqVO.setConfigId(ruleConfigDO.getId());
        createReqVO.setConfigName(ruleConfigDO.getName());
        createReqVO.setProjectTechnology(ruleConfigDO.getProjectTechnology());
        createReqVO.setPlanDetailCode(ruleConfigDO.getPlanDetailCode());
        createReqVO.setRuleId(rule.getId());
        createReqVO.setRuleName(rule.getName());
        createReqVO.setDeviceCode(rule.getDeviceCode());
        createReqVO.setDeviceName(rule.getDeviceName());
        createReqVO.setModelCode(rule.getModelCode());
        createReqVO.setModelName(rule.getModelName());
        return createReqVO;
    }
    
    /**
     * 删除已经存在的数据
     */
    private void deleteRuleExecute(RuleExecuteCreateReqVO createReqVO) {
        executeService
                .getBaseMapper()
                .delete(
                        Wrappers.<RuleExecuteDO>lambdaQuery()
                                .eq(RuleExecuteDO::getConfigId, createReqVO.getConfigId())
                                .eq(RuleExecuteDO::getRuleId, createReqVO.getRuleId())
                                .eq(RuleExecuteDO::getDeviceCode, createReqVO.getDeviceCode())
                                .eq(RuleExecuteDO::getModelCode, createReqVO.getModelCode())
                );
    }
    
}
