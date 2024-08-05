package com.sn.platform.module.rules.service.devicerulebind;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindPageReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindUpdateReqVO;
import com.sn.platform.module.rules.convert.devicerulebind.DeviceRuleBindConvert;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import com.sn.platform.module.rules.dal.mysql.devicerulebind.DeviceRuleBindMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.DEVICE_RULE_BIND_NOT_EXISTS;

/**
 * 设备规则绑定关系 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DeviceRuleBindServiceImpl implements DeviceRuleBindService {

    @Resource
    private DeviceRuleBindMapper deviceRuleBindMapper;

    @Override
    public Long createDeviceRuleBind(DeviceRuleBindCreateReqVO createReqVO) {
        // 插入
        DeviceRuleBindDO deviceRuleBind = DeviceRuleBindConvert.INSTANCE.convert(createReqVO);
        deviceRuleBindMapper.insert(deviceRuleBind);
        // 返回
        return deviceRuleBind.getId();
    }

    @Override
    public void updateDeviceRuleBind(DeviceRuleBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceRuleBindExists(updateReqVO.getId());
        // 更新
        DeviceRuleBindDO updateObj = DeviceRuleBindConvert.INSTANCE.convert(updateReqVO);
        deviceRuleBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceRuleBind(Long id) {
        // 校验存在
        validateDeviceRuleBindExists(id);
        // 删除
        deviceRuleBindMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceRuleBindDO validateDeviceRuleBindExists(Long id) {
        DeviceRuleBindDO result = deviceRuleBindMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_RULE_BIND_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceRuleBind(Set<Long> ids) {
        // 校验存在
        validateDeviceRuleBindExists(ids);
        // 删除
        deviceRuleBindMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceRuleBindDO> validateDeviceRuleBindExists(Set<Long> ids) {
        List<DeviceRuleBindDO> resultList = deviceRuleBindMapper
            .selectList(DeviceRuleBindDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DeviceRuleBindDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEVICE_RULE_BIND_NOT_EXISTS.getCode(),
            DEVICE_RULE_BIND_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceRuleBindDO getDeviceRuleBind(Long id) {
        return deviceRuleBindMapper.selectById(id);
    }

    @Override
    public List<DeviceRuleBindDO> getDeviceRuleBindList(Collection<Long> ids) {
        return deviceRuleBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceRuleBindDO> getDeviceRuleBindPage(DeviceRuleBindPageReqVO pageReqVO) {
        return deviceRuleBindMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DeviceRuleBindDO> getDeviceRuleBindList(DeviceRuleBindExportReqVO exportReqVO) {
        return deviceRuleBindMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceRuleBindDO> getAllDeviceRuleBindList() {
        return deviceRuleBindMapper.selectList(new DeviceRuleBindExportReqVO());
    }
    
    @Override
    public Boolean deleteByDeviceRuleId(Long deviceRuleId) {
        deviceRuleBindMapper.delete(Wrappers.<DeviceRuleBindDO>lambdaQuery()
                .eq(DeviceRuleBindDO::getDeviceRuleId, deviceRuleId));
        return true;
    }
    
}
