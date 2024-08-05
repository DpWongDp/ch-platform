package com.sn.platform.module.rules.dal.mysql.ruleexecute;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecutePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规则配置执行记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleExecuteMapper extends BaseMapperX<RuleExecuteDO> {

    default PageResult<RuleExecuteDO> selectPage(RuleExecutePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RuleExecuteDO>()
                .eqIfPresent(RuleExecuteDO::getConfigId, reqVO.getConfigId())
                .likeIfPresent(RuleExecuteDO::getConfigName, reqVO.getConfigName())
                .eqIfPresent(RuleExecuteDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(RuleExecuteDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .eqIfPresent(RuleExecuteDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(RuleExecuteDO::getRuleName, reqVO.getRuleName())
                .betweenIfPresent(RuleExecuteDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RuleExecuteDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(RuleExecuteDO::getModelCode, reqVO.getModelCode())
                .likeIfPresent(RuleExecuteDO::getDeviceName, reqVO.getDeviceName())
                .likeIfPresent(RuleExecuteDO::getModelName, reqVO.getModelName())
                .orderByDesc(RuleExecuteDO::getId));
    }

    default List<RuleExecuteDO> selectList(RuleExecuteExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RuleExecuteDO>()
                .eqIfPresent(RuleExecuteDO::getConfigId, reqVO.getConfigId())
                .likeIfPresent(RuleExecuteDO::getConfigName, reqVO.getConfigName())
                .eqIfPresent(RuleExecuteDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(RuleExecuteDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .eqIfPresent(RuleExecuteDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(RuleExecuteDO::getRuleName, reqVO.getRuleName())
                .betweenIfPresent(RuleExecuteDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RuleExecuteDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(RuleExecuteDO::getModelCode, reqVO.getModelCode())
                .likeIfPresent(RuleExecuteDO::getDeviceName, reqVO.getDeviceName())
                .likeIfPresent(RuleExecuteDO::getModelName, reqVO.getModelName())
                .orderByDesc(RuleExecuteDO::getId));
    }

}
