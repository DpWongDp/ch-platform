package com.sn.platform.module.rules.service.alarmtype;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeExportReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypePageReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeUpdateReqVO;
import com.sn.platform.module.rules.convert.alarmtype.AlarmTypeConvert;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.dal.mysql.alarmtype.AlarmTypeMapper;
import com.sn.platform.module.rules.service.rule.RuleService;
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
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.ALARM_TYPE_NOT_EXISTS;

/**
 * 规则告警类型 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class AlarmTypeServiceImpl implements AlarmTypeService {

    @Resource
    private AlarmTypeMapper alarmTypeMapper;
    @Resource
    @Lazy
    private RuleService ruleService;

    @Override
    public String createAlarmType(AlarmTypeCreateReqVO createReqVO) {
        // 插入
        AlarmTypeDO alarmType = AlarmTypeConvert.INSTANCE.convert(createReqVO);
        alarmTypeMapper.insert(alarmType);
        // 返回
        return alarmType.getId();
    }

    @Override
    public void updateAlarmType(AlarmTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateAlarmTypeExists(updateReqVO.getId());
        // 更新
        AlarmTypeDO updateObj = AlarmTypeConvert.INSTANCE.convert(updateReqVO);
        alarmTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteAlarmType(String id) {
        // 校验存在
        validateAlarmTypeExists(id);
        // 判断是否存在引用
        validateReferenceExists(id);
        // 删除
        alarmTypeMapper.deleteById(id);
    }
    
    /**
     * 判断是否存在引用关系存在
     */
    private void validateReferenceExists(String typeId) {
        boolean exists = ruleService.getBaseMapper()
                .exists(
                        Wrappers.<RuleDO>lambdaQuery()
                                .eq(RuleDO::getAlarmTypeId, typeId)
                );
        if (exists) {
            throw ServiceExceptionUtil.exception("存在引用关系，不能删除");
        }
    }
    
    @SuppressWarnings("ALL")
    private AlarmTypeDO validateAlarmTypeExists(String id) {
        AlarmTypeDO result = alarmTypeMapper.selectById(id);
        if (result == null) {
            throw exception(ALARM_TYPE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchAlarmType(Set<String> ids) {
        // 校验存在
        validateAlarmTypeExists(ids);
        // 删除
        alarmTypeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<AlarmTypeDO> validateAlarmTypeExists(Set<String> ids) {
        List<AlarmTypeDO> resultList = alarmTypeMapper
            .selectList(AlarmTypeDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(AlarmTypeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ALARM_TYPE_NOT_EXISTS.getCode(),
            ALARM_TYPE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AlarmTypeDO getAlarmType(String id) {
        return alarmTypeMapper.selectById(id);
    }

    @Override
    public List<AlarmTypeDO> getAlarmTypeList(Collection<String> ids) {
        return alarmTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AlarmTypeDO> getAlarmTypePage(AlarmTypePageReqVO pageReqVO) {
        return alarmTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmTypeDO> getAlarmTypeList(AlarmTypeExportReqVO exportReqVO) {
        return alarmTypeMapper.selectList(exportReqVO);
    }

    @Override
    public List<AlarmTypeDO> getAllAlarmTypeList() {
        return alarmTypeMapper.selectList(new AlarmTypeExportReqVO());
    }

}
