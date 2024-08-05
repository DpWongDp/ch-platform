package com.sn.platform.module.security.dal.mysql.alarmdetailrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesPageReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 告警类型接收规则 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface AlarmDetailRulesMapper extends BaseMapperX<AlarmDetailRulesDO> {

    default PageResult<AlarmDetailRulesDO> selectPage(AlarmDetailRulesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmDetailRulesDO>()
                .likeIfPresent(AlarmDetailRulesDO::getRuleCode, reqVO.getRuleCode())
                .eqIfPresent(AlarmDetailRulesDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmDetailRulesDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AlarmDetailRulesDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AlarmDetailRulesDO::getThresholdUp, reqVO.getThresholdUp())
                .eqIfPresent(AlarmDetailRulesDO::getThresholdDown, reqVO.getThresholdDown())
                .eqIfPresent(AlarmDetailRulesDO::getIsReceive, reqVO.getIsReceive())
                .betweenIfPresent(AlarmDetailRulesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmDetailRulesDO::getId));
    }

    default List<AlarmDetailRulesDO> selectList(AlarmDetailRulesExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmDetailRulesDO>()
                .likeIfPresent(AlarmDetailRulesDO::getRuleCode, reqVO.getRuleCode())
                .eqIfPresent(AlarmDetailRulesDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(AlarmDetailRulesDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AlarmDetailRulesDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AlarmDetailRulesDO::getThresholdUp, reqVO.getThresholdUp())
                .eqIfPresent(AlarmDetailRulesDO::getThresholdDown, reqVO.getThresholdDown())
                .eqIfPresent(AlarmDetailRulesDO::getIsReceive, reqVO.getIsReceive())
                .betweenIfPresent(AlarmDetailRulesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmDetailRulesDO::getId));
    }

}
