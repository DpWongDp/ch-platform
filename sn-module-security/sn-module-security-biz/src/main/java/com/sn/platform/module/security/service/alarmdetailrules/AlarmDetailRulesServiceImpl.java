package com.sn.platform.module.security.service.alarmdetailrules;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesUpdateReqVO;
import com.sn.platform.module.security.convert.alarmdetailrules.AlarmDetailRulesConvert;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import com.sn.platform.module.security.dal.mysql.alarmdetailrules.AlarmDetailRulesMapper;
import com.sn.platform.module.security.enums.security.GeneratorCodeEnum;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_DETAIL_RULES_NOT_EXISTS;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_DETAIL_RULES_REPEAT;

/**
 * 告警类型接收规则 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class AlarmDetailRulesServiceImpl implements AlarmDetailRulesService {

    @Resource
    private AlarmDetailRulesMapper alarmDetailRulesMapper;

    @Override
    public Long createAlarmDetailRules(AlarmDetailRulesCreateReqVO createReqVO) {
        // 插入
        AlarmDetailRulesDO alarmDetailRules = AlarmDetailRulesConvert.INSTANCE.convert(createReqVO);
        alarmDetailRules.setRuleCode(GeneratorCodeEnum.GJ.toString().concat("DE").concat(String.valueOf(System.currentTimeMillis())));
        validateRepeat(alarmDetailRules);
        alarmDetailRulesMapper.insert(alarmDetailRules);
        // 返回
        return alarmDetailRules.getId();
    }

    @Override
    public void updateAlarmDetailRules(AlarmDetailRulesUpdateReqVO updateReqVO) {
        // 校验存在
        validateAlarmDetailRulesExists(updateReqVO.getId());
        // 更新
        AlarmDetailRulesDO updateObj = AlarmDetailRulesConvert.INSTANCE.convert(updateReqVO);
        validateRepeat(updateObj);
        alarmDetailRulesMapper.updateById(updateObj);
    }

    @Override
    public void deleteAlarmDetailRules(Long id) {
        // 校验存在
        validateAlarmDetailRulesExists(id);
        // 删除
        alarmDetailRulesMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private AlarmDetailRulesDO validateAlarmDetailRulesExists(Long id) {
        AlarmDetailRulesDO result = alarmDetailRulesMapper.selectById(id);
        if (result == null) {
            throw exception(ALARM_DETAIL_RULES_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchAlarmDetailRules(Set<Long> ids) {
        // 校验存在
        validateAlarmDetailRulesExists(ids);
        // 删除
        alarmDetailRulesMapper.deleteByIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<AlarmDetailRulesDO> validateAlarmDetailRulesExists(Set<Long> ids) {
        List<AlarmDetailRulesDO> resultList = alarmDetailRulesMapper
            .selectList(AlarmDetailRulesDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(AlarmDetailRulesDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ALARM_DETAIL_RULES_NOT_EXISTS.getCode(),
            ALARM_DETAIL_RULES_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AlarmDetailRulesDO getAlarmDetailRules(Long id) {
        return alarmDetailRulesMapper.selectById(id);
    }

    @Override
    public List<AlarmDetailRulesDO> getAlarmDetailRulesList(Collection<Long> ids) {
        return alarmDetailRulesMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AlarmDetailRulesDO> getAlarmDetailRulesPage(AlarmDetailRulesPageReqVO pageReqVO) {
        return alarmDetailRulesMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmDetailRulesDO> getAlarmDetailRulesList(AlarmDetailRulesExportReqVO exportReqVO) {
        return alarmDetailRulesMapper.selectList(exportReqVO);
    }

    @Override
    public List<AlarmDetailRulesDO> getAllAlarmDetailRulesList() {
        return alarmDetailRulesMapper.selectList(new AlarmDetailRulesExportReqVO());
    }

    private void validateRepeat(AlarmDetailRulesDO alarmParamDO) {
        List<AlarmDetailRulesDO> alarmDetailRulesDOS = alarmDetailRulesMapper.selectList(new LambdaQueryWrapperX<AlarmDetailRulesDO>()
                .eqIfPresent(AlarmDetailRulesDO::getStatus, 1)
                .eqIfPresent(AlarmDetailRulesDO::getAlarmType, alarmParamDO.getAlarmType()));
        if (CollUtil.isNotEmpty(alarmDetailRulesDOS)) {
            Optional<AlarmDetailRulesDO> any = alarmDetailRulesDOS.stream().filter(a -> !a.getId().equals(alarmParamDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(ALARM_DETAIL_RULES_REPEAT);
            }
        }
    }

}
