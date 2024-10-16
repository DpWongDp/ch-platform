package com.sn.platform.module.rule.dal.mysql.ruleinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规则 Mapper
 *
 * @author laona
 */
@Mapper
public interface RuleInfoMapper extends BaseMapperX<RuleInfoDO> {

    default PageResult<RuleInfoDO> selectPage(RuleInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RuleInfoDO>()
                .likeIfPresent(RuleInfoDO::getName, reqVO.getName())
                .eqIfPresent(RuleInfoDO::getType, reqVO.getType())
                .eqIfPresent(RuleInfoDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(RuleInfoDO::getFrequency, reqVO.getFrequency())
                .eqIfPresent(RuleInfoDO::getProductId, reqVO.getProductId())
                .eqIfPresent(RuleInfoDO::getDevices, reqVO.getDevices())
                .eqIfPresent(RuleInfoDO::getTriggerType, reqVO.getTriggerType())
                .eqIfPresent(RuleInfoDO::getTriggers, reqVO.getTriggers())
                .eqIfPresent(RuleInfoDO::getLevelId, reqVO.getLevelId())
                .eqIfPresent(RuleInfoDO::getAutoCancel, reqVO.getAutoCancel())
                .eqIfPresent(RuleInfoDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(RuleInfoDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(RuleInfoDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(RuleInfoDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(RuleInfoDO::getId));
    }
    
    default List<RuleInfoDO> selectList(RuleInfoPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RuleInfoDO>()
                .likeIfPresent(RuleInfoDO::getName, reqVO.getName())
                .eqIfPresent(RuleInfoDO::getType, reqVO.getType())
                .eqIfPresent(RuleInfoDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(RuleInfoDO::getFrequency, reqVO.getFrequency())
                .eqIfPresent(RuleInfoDO::getProductId, reqVO.getProductId())
                .eqIfPresent(RuleInfoDO::getDevices, reqVO.getDevices())
                .eqIfPresent(RuleInfoDO::getTriggerType, reqVO.getTriggerType())
                .eqIfPresent(RuleInfoDO::getTriggers, reqVO.getTriggers())
                .eqIfPresent(RuleInfoDO::getLevelId, reqVO.getLevelId())
                .eqIfPresent(RuleInfoDO::getAutoCancel, reqVO.getAutoCancel())
                .eqIfPresent(RuleInfoDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(RuleInfoDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(RuleInfoDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(RuleInfoDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(RuleInfoDO::getId));
    }

}