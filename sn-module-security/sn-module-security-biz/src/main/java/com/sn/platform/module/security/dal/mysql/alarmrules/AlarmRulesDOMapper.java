package com.sn.platform.module.security.dal.mysql.alarmrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOPageReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 告警规则 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmRulesDOMapper extends BaseMapperX<AlarmRulesDO> {

    default PageResult<AlarmRulesDO> selectPage(AlarmRulesDOPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmRulesDO>()
                .eqIfPresent(AlarmRulesDO::getRuleCode, reqVO.getRuleCode())
                .likeIfPresent(AlarmRulesDO::getRuleName, reqVO.getRuleName())
                .eqIfPresent(AlarmRulesDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(AlarmRulesDO::getDealType, reqVO.getDealType())
                .eqIfPresent(AlarmRulesDO::getIsPush, reqVO.getIsPush())
                .eqIfPresent(AlarmRulesDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(AlarmRulesDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AlarmRulesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AlarmRulesDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(AlarmRulesDO::getId));
    }

    default List<AlarmRulesDO> selectList(AlarmRulesDOExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmRulesDO>()
                .eqIfPresent(AlarmRulesDO::getRuleCode, reqVO.getRuleCode())
                .likeIfPresent(AlarmRulesDO::getRuleName, reqVO.getRuleName())
                .eqIfPresent(AlarmRulesDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(AlarmRulesDO::getDealType, reqVO.getDealType())
                .eqIfPresent(AlarmRulesDO::getIsPush, reqVO.getIsPush())
                .eqIfPresent(AlarmRulesDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(AlarmRulesDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(AlarmRulesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AlarmRulesDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(AlarmRulesDO::getId));
    }

}
