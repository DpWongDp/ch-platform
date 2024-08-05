package com.sn.platform.module.rules.service.ruleconfig;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.components.context.RulesConfigDetailContext;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleRespVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.*;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.convert.configrulebind.ConfigRuleBindConvert;
import com.sn.platform.module.rules.convert.rule.RuleConvert;
import com.sn.platform.module.rules.convert.ruleconfig.RuleConfigConvert;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import com.sn.platform.module.rules.dal.mysql.ruleconfig.RuleConfigMapper;
import com.sn.platform.module.rules.service.configrulebind.ConfigRuleBindService;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_CONFIG_NOT_EXISTS;

/**
 * 告警规则配置 Service 实现类
 *
 * @author 超级管理员
 */
@Slf4j
@Service
@Validated
public class RuleConfigServiceImpl implements RuleConfigService {

    @Resource
    private RuleConfigMapper ruleConfigMapper;
    @Lazy
    @Resource
    private ConfigRuleBindService bindService;
    @Lazy
    @Resource
    private RuleService ruleService;
    @Lazy
    @Resource
    private RuleExecuteService executeService;

    @Override
    public String createRuleConfig(RuleConfigCreateReqVO createReqVO) {
        // 插入
        RuleConfigDO ruleConfig = RuleConfigConvert.INSTANCE.convert(createReqVO);
        ruleConfigMapper.insert(ruleConfig);
        // 返回
        return ruleConfig.getId();
    }

    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    @Override
    public void updateRuleConfig(RuleConfigUpdateReqVO updateReqVO) {
        // 校验存在
        validateRuleConfigExists(updateReqVO.getId());
        // 更新
        RuleConfigDO updateObj = RuleConfigConvert.INSTANCE.convert(updateReqVO);
        ruleConfigMapper.updateById(updateObj);
        // 规则配置启动了，绑定的启用规则，则需要添加到 execute 表
        if (updateObj.getEnabled() == 0) {
            if (log.isDebugEnabled()) {
                log.debug("[{}] 没有启动的规则", Thread.currentThread().getStackTrace()[0].getMethodName());
            }
            // 删除 execute 表的执行数据
            executeService.deleteRuleExecuteListByIds(Collections.singletonList(updateReqVO.getId()));
            return;
        }
        RuleConfigDO ruleConfigDO = validateRuleConfigExists(updateReqVO.getId());
        // 获取绑定关系
        List<ConfigRuleBindDO> bindDOList = bindService.getBindRuleConfigListByConfigId(updateObj.getId());
        if (CollectionUtil.isNotEmpty(bindDOList)) {
            Set<String> ruleIds = bindDOList.stream().map(ConfigRuleBindDO::getRuleId).collect(Collectors.toSet());
            if (CollectionUtil.isEmpty(ruleIds)) {
                if (log.isDebugEnabled()) {
                    log.debug("[{}] ruleIds is empty", Thread.currentThread().getStackTrace()[0].getMethodName());
                }
                return;
            }
            List<RuleDO> ruleList = ruleService.getBaseMapper()
                    .selectList(
                            Wrappers.<RuleDO>lambdaQuery()
                                    .in(RuleDO::getId,ruleIds)
                                    .eq(RuleDO::getEnabled, 1)
                    );
            // 删除 execute 表的执行数据
            executeService.deleteRuleExecuteListByIds(Collections.singletonList(updateReqVO.getId()));
            ruleList.stream()
                    .map(rule -> RuleExecuteCreateReqVO.parse(ruleConfigDO, rule))
                    .forEach(executeService::createRuleExecute);
        }
    }

    @Override
    public void deleteRuleConfig(String id) {
        // 校验存在
        validateRuleConfigExists(id);
        // 删除
        ruleConfigMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    public RuleConfigDO validateRuleConfigExists(String id) {
        RuleConfigDO result = ruleConfigMapper.selectById(id);
        if (result == null) {
            throw exception(RULE_CONFIG_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchRuleConfig(Set<String> ids) {
        // 校验存在
        validateRuleConfigExists(ids);
        // 删除
        ruleConfigMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    public List<RuleConfigDO> validateRuleConfigExists(Set<String> ids) {
        List<RuleConfigDO> resultList = ruleConfigMapper
                .selectList(RuleConfigDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(RuleConfigDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    RULE_CONFIG_NOT_EXISTS.getCode(),
                    RULE_CONFIG_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public RuleConfigDO getRuleConfig(String id) {
        return ruleConfigMapper.selectById(id);
    }

    @Override
    public List<RuleConfigDO> getRuleConfigList(Collection<String> ids) {
        return ruleConfigMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RuleConfigDO> getRuleConfigPage(RuleConfigPageReqVO pageReqVO) {
        return ruleConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RuleConfigDO> getRuleConfigList(RuleConfigExportReqVO exportReqVO) {
        return ruleConfigMapper.selectList(exportReqVO);
    }

    @Override
    public List<RuleConfigDO> getAllRuleConfigList() {
        RuleConfigExportReqVO reqVO = new RuleConfigExportReqVO();
        reqVO.setEnabled(1);
        return ruleConfigMapper.selectList(reqVO);
    }
    
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    @Override
    public List<String> bindRuleConfig(RuleConfigBindReqVO bindReqVO) {
        String configId = bindReqVO.getConfigId();
        // 判断规则配置是否存在
        RuleConfigDO ruleConfigDO = validateRuleConfigExists(configId);
        if (ObjectUtil.isNull(ruleConfigDO)) {
            throw exception(RULE_CONFIG_NOT_EXISTS);
        }
        // 判断规则参数是否存在
        List<RuleConfigBindReqVO.RuleParam> ruleParams = bindReqVO.getRuleParams();
        Assert.notEmpty(ruleParams, "[ruleParams] is not empty");
        executeService.deleteRuleExecuteListByIds(Collections.singletonList(configId));
        List<RuleDO> ruleDOStream = ruleParams.stream()
                .map(RuleConfigBindReqVO.RuleParam::getRuleId)
                .map(ruleService::validateRuleExists)
                .collect(Collectors.toList());
        // 当前规则配置是已经启动，则需要添加到规则 execute 表
        if (ruleConfigDO.getEnabled() == 1) {
            // 添加到规则执行表
            ruleDOStream.stream()
                    .filter(rule -> rule.getEnabled() == 1)
                    .map(rule -> RuleExecuteCreateReqVO.parse(ruleConfigDO, rule))
                    .forEach(executeService::createRuleExecute);
        }
        // 绑定关系
        return ruleDOStream.stream()
                .map(rule -> ConfigRuleBindConvert.INSTANCE.convert(ruleConfigDO, rule))
                .map(bindService::createConfigRuleBind)
                .collect(Collectors.toList());
    }
    
    @Override
    public BaseMapperX<RuleConfigDO> getBaseMapper() {
        return ruleConfigMapper;
    }
    
    @Override
    public List<RulesConfigDetailContext> getAllConfigDetailList() {
        return ruleConfigMapper.listConfigAndRulesOnWork();
    }
    
    @Override
    public List<RuleRespVO> getRulesById(String configId) {
        RuleConfigDO ruleConfigDO = validateRuleConfigExists(configId);
        List<ConfigRuleBindDO> configRuleBindDOS = bindService.getBindRuleConfigListByConfigId(ruleConfigDO.getId());
        return configRuleBindDOS.stream().map(ConfigRuleBindDO::getRuleId)
                .map(ruleService::getRule)
                .map(RuleConvert.INSTANCE::convert)
                .collect(Collectors.toList());
    }
}
