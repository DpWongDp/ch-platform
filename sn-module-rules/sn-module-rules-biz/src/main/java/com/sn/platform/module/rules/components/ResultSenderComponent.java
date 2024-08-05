package com.sn.platform.module.rules.components;

import cn.hutool.core.text.StrFormatter;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.enums.rule.RuleAlarmLevelEnum;
import com.sn.platform.module.rules.service.alarmtype.AlarmTypeService;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.EventAlarmBusinessCreateDTO;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <h1>结果转发组件</h1>
 *
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "resultSenderCmp", name = "结果转发组件")
public class ResultSenderComponent extends NodeComponent {
    
    @Resource
    private SecurityApi securityApi;
    @Resource
    private AlarmTypeService alarmTypeService;
    
    @Override
    public void process() throws Exception {
        RulesContext context = this.getContextBean(RulesContext.class);
        RuleDO rule = context.getRuleDO();
        RuleExecuteDO executeDO = context.getExecuteDO();
        
        RuleAlarmLevelEnum ruleAlarmLevelEnum = RuleAlarmLevelEnum.of(rule.getLevel());
        if (ObjectUtil.isNull(ruleAlarmLevelEnum)) {
            throw exception(StrFormatter.format("规则等级错误: {}", rule.getLevel()));
        }
        
        // 异步生成告警事件
        this.sendResultToRPC(rule, executeDO);
    }
    
    @Async
    protected void sendResultToRPC(RuleDO rule, RuleExecuteDO executeDO) {
        EventAlarmBusinessCreateDTO createDTO = new EventAlarmBusinessCreateDTO();
        createDTO.setAlarmTime(LocalDateTime.now());
        Optional.ofNullable(RuleAlarmLevelEnum.of(rule.getLevel()))
                .map(RuleAlarmLevelEnum::ordinal).ifPresent(createDTO::setAlarmLevel);
        createDTO.setDeviceCode(rule.getDeviceCode());
        createDTO.setAlarmDesc(rule.getDescription());
        createDTO.setAlarmRules(rule.getName());
        createDTO.setRelatedProcesses(executeDO.getProjectTechnology());
        createDTO.setTriggerAttr(rule.getModelCode());
        createDTO.setAttrUnit(rule.getModelUnit());
        createDTO.setAlarmValue(rule.getModelValue());
        createDTO.setTriggerCon(rule.getModelExpress());
        createDTO.setDeAlarmType(rule.getAlarmTypeName());
        
        // 2024年5月6日：添加告警记录父级类型
        Optional.ofNullable(alarmTypeService.getAlarmType(rule.getAlarmTypeId()))
                .map(AlarmTypeDO::getParentType)
                .ifPresent(createDTO::setAlarmType);
        
        CommonResult<String> result = securityApi.updateBusiness(createDTO);
        log.info("异步生成告警事件: [{}]", result.getCheckedData());
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("结果转发组件: [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
    }
}
