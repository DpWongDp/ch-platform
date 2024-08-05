package com.sn.platform.module.rules.service.devicerule;

import cn.hutool.core.lang.Assert;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.*;
import com.sn.platform.module.rules.convert.devicerule.DeviceRuleConvert;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.mysql.devicerule.DeviceRuleMapper;
import com.sn.platform.module.rules.service.devicerulebind.DeviceRuleBindService;
import com.sn.platform.module.rules.service.rule.RuleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.DEVICE_RULE_NOT_EXISTS;

/**
 * 设备规则 Service 实现类
 *
 * @author 超级管理员
 */
@Slf4j
@Service
@Validated
public class DeviceRuleServiceImpl implements DeviceRuleService {
    
    @Resource
    private DeviceRuleMapper deviceRuleMapper;
    @Resource
    private DeviceRuleBindService deviceRuleBindService;
    @Resource
    private RuleService ruleService;
    
    @Override
    public Long createDeviceRule(DeviceRuleCreateReqVO createReqVO) {
        // 插入
        DeviceRuleDO deviceRule = DeviceRuleConvert.INSTANCE.convert(createReqVO);
        deviceRuleMapper.insert(deviceRule);
        // 返回
        return deviceRule.getId();
    }
    
    @Override
    public void updateDeviceRule(DeviceRuleUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRuleExists(updateReqVO.getId());
        // 更新
        DeviceRuleDO updateObj = DeviceRuleConvert.INSTANCE.convert(updateReqVO);
        deviceRuleMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteDeviceRule(Long id) {
        // 校验存在
        validateDeviceRuleExists(id);
        // 删除
        deviceRuleMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private DeviceRuleDO validateDeviceRuleExists(Long id) {
        DeviceRuleDO result = deviceRuleMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_RULE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchDeviceRule(Set<Long> ids) {
        // 校验存在
        validateDeviceRuleExists(ids);
        // 删除
        deviceRuleMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<DeviceRuleDO> validateDeviceRuleExists(Set<Long> ids) {
        List<DeviceRuleDO> resultList = deviceRuleMapper
                .selectList(DeviceRuleDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(DeviceRuleDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    DEVICE_RULE_NOT_EXISTS.getCode(),
                    DEVICE_RULE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public DeviceRuleDO getDeviceRule(Long id) {
        return deviceRuleMapper.selectById(id);
    }
    
    @Override
    public List<DeviceRuleDO> getDeviceRuleList(Collection<Long> ids) {
        return deviceRuleMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<DeviceRuleDO> getDeviceRulePage(DeviceRulePageReqVO pageReqVO) {
        return deviceRuleMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<DeviceRuleDO> getDeviceRuleList(DeviceRuleExportReqVO exportReqVO) {
        return deviceRuleMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<DeviceRuleDO> getAllDeviceRuleList() {
        return deviceRuleMapper.selectList(new DeviceRuleExportReqVO());
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public List<Long> bindDeviceRules(DeviceRuleBindReqVO bindReqVO) {
        Long deviceRuleId = bindReqVO.getDeviceRuleId();
        DeviceRuleDO deviceRuleDO = validateDeviceRuleExists(deviceRuleId);
        Assert.notNull(deviceRuleDO, "deviceRuleDO is null");
        Assert.notEmpty(bindReqVO.getRuleParams(), "ruleParams is empty");
        // delete exists binding
        deviceRuleBindService.deleteByDeviceRuleId(deviceRuleId);
        return bindReqVO.getRuleParams()
                .stream()
                .map(param -> ruleService.validateRuleExists(param.getRuleId()))
                .map(rule -> DeviceRuleConvert.INSTANCE.convert(deviceRuleDO, rule))
                .map(deviceRuleBindService::createDeviceRuleBind)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<RuleDO> getDeviceRuleListByDeviceAndModels(String deviceCode, Set<String> modelCodes) {
        return deviceRuleMapper.selectDeviceRuleListByDeviceAndModels(deviceCode, modelCodes);
    }
    
    @Override
    public List<RuleDO> getDeviceRuleListByDeviceAndModel(String deviceCode, String modelCode) {
        return deviceRuleMapper.selectDeviceRuleListByDeviceAndModel(deviceCode, modelCode);
    }
    
}
