package com.sn.platform.module.rules.service.configrulebind;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.*;
import com.sn.platform.module.rules.convert.configrulebind.ConfigRuleBindConvert;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.mysql.configrulebind.ConfigRuleBindMapper;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.sn.platform.module.rules.service.ruleconfig.RuleConfigService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.CONFIG_RULE_BIND_NOT_EXISTS;

/**
 * 规则配置和规则参数关系 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ConfigRuleBindServiceImpl implements ConfigRuleBindService {
    
    private static final String CACHE_NAME = "configRuleBind";
    
    @Resource
    private ConfigRuleBindMapper configRuleBindMapper;
    @Resource
    @Lazy
    private RuleConfigService configService;
    @Resource
    @Lazy
    private RuleService ruleService;
    
    @Override
    public String createConfigRuleBind(ConfigRuleBindCreateReqVO createReqVO) {
        // 插入
        ConfigRuleBindDO configRuleBind = ConfigRuleBindConvert.INSTANCE.convert(createReqVO);
        configRuleBindMapper.insert(configRuleBind);
        // 返回
        return configRuleBind.getId();
    }
    
    @Override
    public void updateConfigRuleBind(ConfigRuleBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateConfigRuleBindExists(updateReqVO.getId());
        // 更新
        ConfigRuleBindDO updateObj = ConfigRuleBindConvert.INSTANCE.convert(updateReqVO);
        configRuleBindMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteConfigRuleBind(String id) {
        // 校验存在
        validateConfigRuleBindExists(id);
        // 删除
        configRuleBindMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private ConfigRuleBindDO validateConfigRuleBindExists(String id) {
        ConfigRuleBindDO result = configRuleBindMapper.selectById(id);
        if (result == null) {
            throw exception(CONFIG_RULE_BIND_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchConfigRuleBind(Set<String> ids) {
        // 校验存在
        validateConfigRuleBindExists(ids);
        // 删除
        configRuleBindMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<ConfigRuleBindDO> validateConfigRuleBindExists(Set<String> ids) {
        List<ConfigRuleBindDO> resultList = configRuleBindMapper
                .selectList(ConfigRuleBindDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(ConfigRuleBindDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    CONFIG_RULE_BIND_NOT_EXISTS.getCode(),
                    CONFIG_RULE_BIND_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public ConfigRuleBindDO getConfigRuleBind(String id) {
        return configRuleBindMapper.selectById(id);
    }
    
    @Override
    public List<ConfigRuleBindDO> getConfigRuleBindList(Collection<String> ids) {
        return configRuleBindMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<ConfigRuleBindDO> getConfigRuleBindPage(ConfigRuleBindPageReqVO pageReqVO) {
        return configRuleBindMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<ConfigRuleBindDO> getConfigRuleBindList(ConfigRuleBindExportReqVO exportReqVO) {
        return configRuleBindMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<ConfigRuleBindDO> getAllConfigRuleBindList() {
        return configRuleBindMapper.selectList(new ConfigRuleBindExportReqVO());
    }
    
    @Override
    public BaseMapperX<ConfigRuleBindDO> getBaseMapper() {
        return configRuleBindMapper;
    }
    
    @Override
    public String bindRuleConfigRule(ConfigRuleBindsCreateReqVO createReqVO) {
        
        Assert.notEmpty(createReqVO.getRules(), () -> ServiceExceptionUtil.exception("规则参数不能为空"));
        
        // 删除所有已有规则
        configRuleBindMapper.delete(
                Wrappers.<ConfigRuleBindDO>lambdaQuery()
                        .eq(ConfigRuleBindDO::getConfigId, createReqVO.getConfigId())
        );
        
        // 创建最后规则
        createReqVO.getRules()
                .stream()
                .map(r -> {
                    ConfigRuleBindCreateReqVO reqVO = new ConfigRuleBindCreateReqVO();
                    reqVO.setConfigId(createReqVO.getConfigId());
                    reqVO.setConfigName(createReqVO.getConfigName());
                    // 只有规则ID，重新查一遍规则获取规则名称
                    RuleDO rule = ruleService.getRule(r.getRuleId());
                    reqVO.setRuleId(rule.getId());
                    reqVO.setRuleName(rule.getName());
                    return reqVO;
                })
                .forEach(this::createConfigRuleBind);
        
        return StrUtil.EMPTY;
    }
    
    @Override
    public List<ConfigRuleBindDO> getBindRuleConfigListByConfigId(String configId) {
        return configRuleBindMapper.selectList(
                Wrappers.<ConfigRuleBindDO>lambdaQuery()
                        .eq(ConfigRuleBindDO::getConfigId, configId)
        );
    }
    
}
