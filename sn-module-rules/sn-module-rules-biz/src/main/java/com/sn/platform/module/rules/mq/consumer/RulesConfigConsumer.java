package com.sn.platform.module.rules.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import com.sn.platform.module.rules.service.configrulebind.ConfigRuleBindService;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.sn.platform.module.rules.service.ruleconfig.RuleConfigService;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.jetbrains.annotations.NotNull;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <h1>规则配置定时/延时队列消费者</h1>
 * 消费 MQ 中定时/延时消息，主要是为了更新 RuleExecuteDO 表的实时数据 (删除或者修改)。
 *
 * @author laona
 * @since 2024/4/7
 */
@Slf4j
// @Component
public class RulesConfigConsumer {
    
    /**
     * 规则配置开始 Topic
     */
    private static final String TOPIC_RESP_START_TIME = "tp_rules_resp_start_time";
    /**
     * 规则配置结束 Topic
     */
    private static final String TOPIC_RESP_END_TIME = "tp_rules_resp_end_time";
    
    @Resource
    private RocketMQTemplate rocketMQTemplate;
    @Resource
    private RuleExecuteService executeService;
    @Resource
    private RuleConfigService configService;
    @Resource
    private ConfigRuleBindService ruleBindService;
    @Resource
    private RuleService ruleService;
    
    
    /**
     * 规则开始消费者
     */
    @Transactional(rollbackFor = Exception.class)
    // @Bean
    public void RulesConfigStartConsumer(RuleConfigDO message) {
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
     * @param rule 规则记录
     * @param ruleConfigDO 规则配置记录
     * @return 规则执行创建 VO
     */
    @SuppressWarnings("Duplicates")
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
    
    /**
     * 验证执行表中是否不存在执行规则
     *
     * @param createReqVO 执行表创建数据 VO
     * @return true:数据不存在, false:数据存在
     */
    private Boolean validateRuleExecuteNotExists(RuleExecuteCreateReqVO createReqVO) {
        return !executeService
                .getBaseMapper()
                .exists(
                        Wrappers.<RuleExecuteDO>lambdaQuery()
                                .eq(RuleExecuteDO::getConfigId, createReqVO.getConfigId())
                                .eq(RuleExecuteDO::getRuleId, createReqVO.getRuleId())
                                .eq(RuleExecuteDO::getDeviceCode, createReqVO.getDeviceCode())
                                .eq(RuleExecuteDO::getModelCode, createReqVO.getModelCode())
                );
    }
    
    
    /**
     * <h2>规则开始消费者</h2>
     *
     * @param paramMap 工艺参数
     */
    // @Bean
    public void rulesTechniqueStartTimeConsumer(Map<String, Object> paramMap) {
        TechniqueDO techniqueDO = BeanUtil.toBean(paramMap, TechniqueDO.class);
        
        // 将规则配置添加规则执行表中
        String planDetailCode = techniqueDO.getPlanDetailCode();
        List<RuleConfigDO> ruleConfigDOList = configService.getBaseMapper()
                .selectList(Wrappers.<RuleConfigDO>lambdaQuery()
                        .eq(RuleConfigDO::getPlanDetailCode, planDetailCode)
                        .eq(RuleConfigDO::getEnabled, 1));
        
        List<RuleExecuteCreateReqVO> executeCreateReqVOList = ruleConfigDOList.stream()
                .flatMap(configDO -> {
                    List<ConfigRuleBindDO> configRuleBindDOList = ruleBindService.getBaseMapper()
                            .selectList(Wrappers.<ConfigRuleBindDO>lambdaQuery()
                                    .eq(ConfigRuleBindDO::getConfigId, configDO.getId()));
                    return configRuleBindDOList.stream()
                            .map(bindDO -> {
                                RuleExecuteCreateReqVO createReqVO = new RuleExecuteCreateReqVO();
                                createReqVO.setConfigId(configDO.getId());
                                createReqVO.setConfigName(configDO.getName());
                                createReqVO.setProjectTechnology(configDO.getProjectTechnology());
                                createReqVO.setPlanDetailCode(configDO.getPlanDetailCode());
                                
                                RuleDO ruleDO = ruleService.getRule(bindDO.getRuleId());
                                createReqVO.setRuleId(ruleDO.getId());
                                createReqVO.setRuleName(ruleDO.getName());
                                createReqVO.setModelCode(ruleDO.getModelCode());
                                createReqVO.setModelName(ruleDO.getModelName());
                                createReqVO.setDeviceCode(ruleDO.getDeviceCode());
                                createReqVO.setDeviceName(ruleDO.getDeviceName());
                                return createReqVO;
                            });
                })
                .collect(Collectors.toList());
        
    }
    
    /**
     * <h2>规则结束消费者</h2>
     *
     * @param paramMap 工艺参数
     */
    // @Bean
    public void rulesTechniqueEndTimeConsumer(Map<String, Object> paramMap) {
        TechniqueDO techniqueDO = BeanUtil.toBean(paramMap, TechniqueDO.class);
        
        // TODO: 将规则配置在规则执行表中移除
    }
    
    /**
     * <h2>规则配置开始消费者</h2>
     *
     * @param ruleConfig 规则配置参数
     */
    // @Bean
    public void rulesTechniqueDOConsumer(Map<String, Object> ruleConfig) {
        TechniqueDO techniqueDO = BeanUtil.toBean(ruleConfig, TechniqueDO.class);
        if (ObjectUtil.isNull(techniqueDO)) {
            // 规则配置为空则不进行消费
            return;
        }
        if (ObjectUtil.isAllNotEmpty(techniqueDO.getRespStartTime(), techniqueDO.getRespEndTime())) {
            // 开始时间和结束时间没有则不进行消费
            return;
        }
        
        Map<String, Object> bodyMap = BeanUtil.beanToMap(techniqueDO);
        send(TOPIC_RESP_START_TIME, LocalDateTimeUtils.getTimestamp(techniqueDO.getRespStartTime()), bodyMap);
        send(TOPIC_RESP_END_TIME, LocalDateTimeUtils.getTimestamp(techniqueDO.getRespEndTime()), bodyMap);
    }
    
    /**
     * 发送定时消息
     *
     * @param topic         Topic
     * @param deliverTimeMs 消费 topic 的时间戳
     * @param body          消息体
     * @return {@link SendResult} 发送结果
     */
    private SendResult send(String topic, Long deliverTimeMs, Map<String, Object> body) {
        Message message = new Message();
        message.setTopic(topic);
        message.setDeliverTimeMs(deliverTimeMs);
        message.setBody(JSONUtil.toJsonStr(body).getBytes(StandardCharsets.UTF_8));
        try {
            return getMQProducer().send(message);
        } catch (MQClientException | RemotingException | MQBrokerException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * 获取 MQ 的生产者
     *
     * @return {@link DefaultMQProducer} MQ 生产者
     */
    private DefaultMQProducer getMQProducer() {
        return rocketMQTemplate.getProducer();
    }
}
