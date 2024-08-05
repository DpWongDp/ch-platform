package com.sn.platform.module.rules.service.rule;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RulePageReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleUpdateReqVO;
import com.sn.platform.module.rules.convert.rule.RuleConvert;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.mysql.rule.RuleMapper;
import com.sn.platform.module.rules.service.configrulebind.ConfigRuleBindService;
import com.sn.platform.module.rules.util.IdGenerateUtil;
import org.apache.commons.collections4.SetUtils;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_NOT_EXISTS;

/**
 * 规则设置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@CacheConfig(cacheNames = RuleServiceImpl.CACHE_KEY)
public class RuleServiceImpl implements RuleService {
    /**
     * Redis 缓存键
     */
    public static final String CACHE_KEY = "ruleCache";
    
    @Resource
    private RuleMapper ruleMapper;
    @Resource
    @Lazy
    private ConfigRuleBindService ruleBindService;
    
    @CacheEvict(cacheNames = CACHE_KEY, allEntries = true)
    @Override
    public String createRule(RuleCreateReqVO createReqVO) {
        // 插入
        RuleDO rule = RuleConvert.INSTANCE.convert(createReqVO);
        rule.setCode(IdGenerateUtil.generateRuleCode());
        ruleMapper.insert(rule);
        // 返回
        return rule.getId();
    }
    
    @CacheEvict(cacheNames = CACHE_KEY, allEntries = true)
    @Override
    public void updateRule(RuleUpdateReqVO updateReqVO) {
        // 校验存在
        validateRuleExists(updateReqVO.getId());
        // 校验是否存在引用
        validateReferenceExists(updateReqVO.getId());
        // 更新
        RuleDO updateObj = RuleConvert.INSTANCE.convert(updateReqVO);
        ruleMapper.updateById(updateObj);
    }
    
    @CacheEvict(cacheNames = CACHE_KEY, allEntries = true)
    @Override
    public void deleteRule(String id) {
        // 校验存在
        validateRuleExists(id);
        // 校验是否存在引用
        validateReferenceExists(id);
        // 删除
        ruleMapper.deleteById(id);
    }
    
    /**
     * 引用关系判断
     */
    private void validateReferenceExists(Set<String> ruleIds) {
        for (String ruleId : ruleIds) {
            validateReferenceExists(ruleId);
        }
    }
    
    /**
     * 引用关系判断
     */
    private void validateReferenceExists(String ruleId) {
        boolean exists = ruleBindService.getBaseMapper()
                .exists(
                        Wrappers.<ConfigRuleBindDO>lambdaQuery()
                                .eq(ConfigRuleBindDO::getRuleId, ruleId)
                );
        if (exists) {
            throw ServiceExceptionUtil.exception("存在引用关系，不能进行操作`");
        }
    }
    
    @SuppressWarnings("ALL")
    public RuleDO validateRuleExists(String id) {
        RuleDO result = ruleMapper.selectById(id);
        if (result == null) {
            throw exception(RULE_NOT_EXISTS);
        }
        return result;
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "'deviceId:'.concat(#deviceId)")
    @Override
    public List<RuleDO> getRuleByDeviceId(String deviceId) {
        return ruleMapper.selectList(RuleDO::getDeviceId, deviceId);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "'thingId:'.concat(#thingId)")
    @Override
    public List<RuleDO> getRuleByDevice(String thingId) {
        return ruleMapper.selectWorkRule(thingId);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "'deviceId:'.concat(#deviceId)")
    @Override
    public List<RuleDO> selectWorkRule(String deviceId) {
        return ruleMapper.selectWorkRule(deviceId);
    }
    
    @CacheEvict(cacheNames = CACHE_KEY, allEntries = true)
    @Override
    public void deleteBatchRule(Set<String> ids) {
        // 校验存在
        validateRuleExists(ids);
        // 校验是否存在引用
        validateReferenceExists(ids);
        // 删除
        ruleMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    public List<RuleDO> validateRuleExists(Set<String> ids) {
        List<RuleDO> resultList = ruleMapper
                .selectList(RuleDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(RuleDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    RULE_NOT_EXISTS.getCode(),
                    RULE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "'id:'.concat(#id)")
    @Override
    public RuleDO getRule(String id) {
        return ruleMapper.selectById(id);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "'ids:'.concat(#ids)")
    @Override
    public List<RuleDO> getRuleList(Collection<String> ids) {
        return ruleMapper.selectBatchIds(ids);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "#pageReqVO")
    @Override
    public PageResult<RuleDO> getRulePage(RulePageReqVO pageReqVO) {
        return ruleMapper.selectPage(pageReqVO);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "#exportReqVO")
    @Override
    public List<RuleDO> getRuleList(RuleExportReqVO exportReqVO) {
        return ruleMapper.selectList(exportReqVO);
    }
    
    @Cacheable(cacheNames = CACHE_KEY, key = "#root.methodName")
    @Override
    public List<RuleDO> getAllRuleList() {
        RuleExportReqVO reqVO = new RuleExportReqVO();
        reqVO.setEnabled(1);
        return ruleMapper.selectList(reqVO);
    }
    
    @Override
    public BaseMapperX<RuleDO> getBaseMapper() {
        return ruleMapper;
    }
}
