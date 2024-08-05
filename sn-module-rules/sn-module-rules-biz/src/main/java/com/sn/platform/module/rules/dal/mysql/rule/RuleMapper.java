package com.sn.platform.module.rules.dal.mysql.rule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RulePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 规则设置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleMapper extends BaseMapperX<RuleDO> {
    
    List<RuleDO> selectWorkRule(@Param("deviceId") String deviceId);
    
    default PageResult<RuleDO> selectPage(RulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RuleDO>()
                .likeIfPresent(RuleDO::getName, reqVO.getName())
                .likeIfPresent(RuleDO::getCode, reqVO.getCode())
                .eqIfPresent(RuleDO::getType, reqVO.getType())
                .eqIfPresent(RuleDO::getExecutorId, reqVO.getExecutorId())
                .likeIfPresent(RuleDO::getExecutorName, reqVO.getExecutorName())
                .eqIfPresent(RuleDO::getExecutorCmp, reqVO.getExecutorCmp())
                .eqIfPresent(RuleDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(RuleDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RuleDO::getExecutorType, reqVO.getExecutorType())
                .eqIfPresent(RuleDO::getAlarmTypeId, reqVO.getAlarmTypeId())
                .likeIfPresent(RuleDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .eqIfPresent(RuleDO::getLevel, reqVO.getLevel())
                .eqIfPresent(RuleDO::getDescription, reqVO.getDescription())
                .eqIfPresent(RuleDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(RuleDO::getDeviceCode, reqVO.getDeviceCode())
                .likeIfPresent(RuleDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(RuleDO::getProductId, reqVO.getProductId())
                .likeIfPresent(RuleDO::getProductName, reqVO.getProductName())
                .eqIfPresent(RuleDO::getModelExpress, reqVO.getModelExpress())
                .eqIfPresent(RuleDO::getModelCode, reqVO.getModelCode())
                .likeIfPresent(RuleDO::getModelName, reqVO.getModelName())
                .eqIfPresent(RuleDO::getModelType, reqVO.getModelType())
                .eqIfPresent(RuleDO::getModelValue, reqVO.getModelValue())
                .eqIfPresent(RuleDO::getModelUnit, reqVO.getModelUnit())
                .orderByDesc(RuleDO::getId));
    }
    
    default List<RuleDO> selectList(RuleExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RuleDO>()
                .likeIfPresent(RuleDO::getName, reqVO.getName())
                .likeIfPresent(RuleDO::getCode, reqVO.getCode())
                .eqIfPresent(RuleDO::getType, reqVO.getType())
                .eqIfPresent(RuleDO::getExecutorId, reqVO.getExecutorId())
                .likeIfPresent(RuleDO::getExecutorName, reqVO.getExecutorName())
                .eqIfPresent(RuleDO::getExecutorCmp, reqVO.getExecutorCmp())
                .eqIfPresent(RuleDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(RuleDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RuleDO::getExecutorType, reqVO.getExecutorType())
                .eqIfPresent(RuleDO::getAlarmTypeId, reqVO.getAlarmTypeId())
                .likeIfPresent(RuleDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .eqIfPresent(RuleDO::getLevel, reqVO.getLevel())
                .eqIfPresent(RuleDO::getDescription, reqVO.getDescription())
                .eqIfPresent(RuleDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(RuleDO::getDeviceCode, reqVO.getDeviceCode())
                .likeIfPresent(RuleDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(RuleDO::getProductId, reqVO.getProductId())
                .likeIfPresent(RuleDO::getProductName, reqVO.getProductName())
                .eqIfPresent(RuleDO::getModelExpress, reqVO.getModelExpress())
                .eqIfPresent(RuleDO::getModelCode, reqVO.getModelCode())
                .likeIfPresent(RuleDO::getModelName, reqVO.getModelName())
                .eqIfPresent(RuleDO::getModelType, reqVO.getModelType())
                .eqIfPresent(RuleDO::getModelValue, reqVO.getModelValue())
                .eqIfPresent(RuleDO::getModelUnit, reqVO.getModelUnit())
                .orderByDesc(RuleDO::getId));
    }
    
}
