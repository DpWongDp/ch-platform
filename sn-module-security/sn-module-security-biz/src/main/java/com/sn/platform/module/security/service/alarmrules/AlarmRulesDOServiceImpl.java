package com.sn.platform.module.security.service.alarmrules;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOUpdateReqVO;
import com.sn.platform.module.security.convert.alarmrules.AlarmRulesDOConvert;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import com.sn.platform.module.security.dal.mysql.alarmrules.AlarmRulesDOMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_RULES_DO_NOT_EXISTS;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_RULES_REPEAT;

/**
 * 告警规则 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class AlarmRulesDOServiceImpl implements AlarmRulesDOService {

    @Resource
    private AlarmRulesDOMapper alarmRulesDOMapper;

    @Override
    public String createAlarmRulesDO(AlarmRulesDOCreateReqVO createReqVO) {
        // 插入
        AlarmRulesDO alarmRulesDO = AlarmRulesDOConvert.INSTANCE.convert(createReqVO);
        alarmRulesDO.setRuleCode(GeneratorCodeEnum.CL.toString().concat(String.valueOf(System.currentTimeMillis())));
        validateRepeat(alarmRulesDO);
        alarmRulesDOMapper.insert(alarmRulesDO);
        // 返回
        return alarmRulesDO.getId();
    }

    @Override
    public void updateAlarmRulesDO(AlarmRulesDOUpdateReqVO updateReqVO) {
        // 校验存在
        validateAlarmRulesDOExists(updateReqVO.getId());
        // 更新
        AlarmRulesDO updateObj = AlarmRulesDOConvert.INSTANCE.convert(updateReqVO);
        validateRepeat(updateObj);
        alarmRulesDOMapper.updateById(updateObj);
    }

    @Override
    public void deleteAlarmRulesDO(String id) {
        // 校验存在
        validateAlarmRulesDOExists(id);
        // 删除
        alarmRulesDOMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private AlarmRulesDO validateAlarmRulesDOExists(String id) {
        AlarmRulesDO result = alarmRulesDOMapper.selectById(id);
        if (result == null) {
            throw exception(ALARM_RULES_DO_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchAlarmRulesDO(Set<String> ids) {
        // 校验存在
        validateAlarmRulesDOExists(ids);
        // 删除
        alarmRulesDOMapper.deleteByIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<AlarmRulesDO> validateAlarmRulesDOExists(Set<String> ids) {
        List<AlarmRulesDO> resultList = alarmRulesDOMapper
            .selectList(AlarmRulesDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(AlarmRulesDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ALARM_RULES_DO_NOT_EXISTS.getCode(),
            ALARM_RULES_DO_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AlarmRulesDO getAlarmRulesDO(String id) {
        return alarmRulesDOMapper.selectById(id);
    }

    @Override
    public List<AlarmRulesDO> getAlarmRulesDOList(Collection<String> ids) {
        return alarmRulesDOMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AlarmRulesDO> getAlarmRulesDOPage(AlarmRulesDOPageReqVO pageReqVO) {
        return alarmRulesDOMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmRulesDO> getAlarmRulesDOList(AlarmRulesDOExportReqVO exportReqVO) {
        return alarmRulesDOMapper.selectList(exportReqVO);
    }

    @Override
    public List<AlarmRulesDO> getAllAlarmRulesDOList() {
        return alarmRulesDOMapper.selectList(new AlarmRulesDOExportReqVO());
    }

    private void validateRepeat(AlarmRulesDO alarmParamDO) {
        List<AlarmRulesDO> alarmRulesDOS = alarmRulesDOMapper.selectList(new LambdaQueryWrapperX<AlarmRulesDO>()
                .eqIfPresent(AlarmRulesDO::getStatus, 1)
                .eqIfPresent(AlarmRulesDO::getOrderType, alarmParamDO.getOrderType()));
        if (CollectionUtil.isNotEmpty(alarmRulesDOS)) {
            Optional<AlarmRulesDO> any = alarmRulesDOS.stream().filter(a -> !a.getId().equals(alarmParamDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(ALARM_RULES_REPEAT);
            }
        }
    }

}
