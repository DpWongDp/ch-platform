package com.sn.platform.module.rules.service.ruleexecute;

import cn.hutool.core.lang.Assert;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecutePageReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteUpdateReqVO;
import com.sn.platform.module.rules.convert.ruleexecute.RuleExecuteConvert;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.dal.mysql.ruleexecute.RuleExecuteMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.RULE_EXECUTE_NOT_EXISTS;

/**
 * 规则配置执行记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@CacheConfig(cacheNames = RuleExecuteServiceImpl.REDIS_CACHE_PREFIX)
public class RuleExecuteServiceImpl implements RuleExecuteService {
    
    public static final String REDIS_CACHE_PREFIX = "ruleExecuteCache";
    
    @Resource
    private RuleExecuteMapper ruleExecuteMapper;
    
    @CacheEvict(allEntries = true)
    @Override
    public String createRuleExecute(RuleExecuteCreateReqVO createReqVO) {
        // 插入
        RuleExecuteDO ruleExecute = RuleExecuteConvert.INSTANCE.convert(createReqVO);
        ruleExecuteMapper.insert(ruleExecute);
        // 返回
        return ruleExecute.getId();
    }
    
    @CacheEvict(allEntries = true)
    @Override
    public void updateRuleExecute(RuleExecuteUpdateReqVO updateReqVO) {
        // 校验存在
        validateRuleExecuteExists(updateReqVO.getId());
        // 更新
        RuleExecuteDO updateObj = RuleExecuteConvert.INSTANCE.convert(updateReqVO);
        ruleExecuteMapper.updateById(updateObj);
    }
    
    @CacheEvict(key = "#id")
    @Override
    public void deleteRuleExecute(String id) {
        // 校验存在
        validateRuleExecuteExists(id);
        // 删除
        ruleExecuteMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private RuleExecuteDO validateRuleExecuteExists(String id) {
        RuleExecuteDO result = ruleExecuteMapper.selectById(id);
        if (result == null) {
            throw exception(RULE_EXECUTE_NOT_EXISTS);
        }
        return result;
    }
    
    @CacheEvict(allEntries = true)
    @Override
    public void deleteBatchRuleExecute(Set<String> ids) {
        // 校验存在
        validateRuleExecuteExists(ids);
        // 删除
        ruleExecuteMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<RuleExecuteDO> validateRuleExecuteExists(Set<String> ids) {
        List<RuleExecuteDO> resultList = ruleExecuteMapper
                .selectList(RuleExecuteDO::getId, ids);
        Set<String> idResult = resultList
                .stream()
                .map(RuleExecuteDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    RULE_EXECUTE_NOT_EXISTS.getCode(),
                    RULE_EXECUTE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Cacheable(key = "#id")
    @Override
    public RuleExecuteDO getRuleExecute(String id) {
        return ruleExecuteMapper.selectById(id);
    }
    
    @Cacheable(key = "#ids")
    @Override
    public List<RuleExecuteDO> getRuleExecuteList(Collection<String> ids) {
        return ruleExecuteMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<RuleExecuteDO> getRuleExecutePage(RuleExecutePageReqVO pageReqVO) {
        return ruleExecuteMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<RuleExecuteDO> getRuleExecuteList(RuleExecuteExportReqVO exportReqVO) {
        return ruleExecuteMapper.selectList(exportReqVO);
    }
    
    @Cacheable(key = "allList")
    @Override
    public List<RuleExecuteDO> getAllRuleExecuteList() {
        return ruleExecuteMapper.selectList(new RuleExecuteExportReqVO());
    }
    
    @CacheEvict(allEntries = true)
    @Override
    public BaseMapperX<RuleExecuteDO> getBaseMapper() {
        return ruleExecuteMapper;
    }
    
    @CacheEvict(allEntries = true)
    @Override
    public void deleteRuleExecuteListByIds(Collection<String> configIds) {
        Assert.notEmpty(configIds, "[configIds] 不能为空");
        ruleExecuteMapper.delete(
                Wrappers.<RuleExecuteDO>lambdaQuery()
                        .in(RuleExecuteDO::getConfigId, configIds)
        );
    }
    
}
