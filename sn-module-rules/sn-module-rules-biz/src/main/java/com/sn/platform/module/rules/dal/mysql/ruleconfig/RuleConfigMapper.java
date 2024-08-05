package com.sn.platform.module.rules.dal.mysql.ruleconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.components.context.RulesConfigDetailContext;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigPageReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 告警规则配置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface RuleConfigMapper extends BaseMapperX<RuleConfigDO> {
    
    List<RulesConfigDetailContext> listConfigAndRulesOnWork();

    default PageResult<RuleConfigDO> selectPage(RuleConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RuleConfigDO>()
                .eqIfPresent(RuleConfigDO::getConfigCode, reqVO.getConfigCode())
                .eqIfPresent(RuleConfigDO::getCode, reqVO.getCode())
                .likeIfPresent(RuleConfigDO::getName, reqVO.getName())
                .eqIfPresent(RuleConfigDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(RuleConfigDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(RuleConfigDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(RuleConfigDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(RuleConfigDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .likeIfPresent(RuleConfigDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .betweenIfPresent(RuleConfigDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(RuleConfigDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(RuleConfigDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(RuleConfigDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(RuleConfigDO::getEnabled, reqVO.getEnabled())
                .orderByDesc(RuleConfigDO::getId));
    }

    default List<RuleConfigDO> selectList(RuleConfigExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RuleConfigDO>()
                .eqIfPresent(RuleConfigDO::getConfigCode, reqVO.getConfigCode())
                .eqIfPresent(RuleConfigDO::getCode, reqVO.getCode())
                .likeIfPresent(RuleConfigDO::getName, reqVO.getName())
                .eqIfPresent(RuleConfigDO::getProjectCategoryCode, reqVO.getProjectCategoryCode())
                .eqIfPresent(RuleConfigDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(RuleConfigDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(RuleConfigDO::getProjectTechnology, reqVO.getProjectTechnology())
                .eqIfPresent(RuleConfigDO::getCorrelationDeviceId, reqVO.getCorrelationDeviceId())
                .likeIfPresent(RuleConfigDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .betweenIfPresent(RuleConfigDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(RuleConfigDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(RuleConfigDO::getRespStartTime, reqVO.getRespStartTime())
                .betweenIfPresent(RuleConfigDO::getRespEndTime, reqVO.getRespEndTime())
                .eqIfPresent(RuleConfigDO::getEnabled, reqVO.getEnabled())
                .orderByDesc(RuleConfigDO::getId));
    }

}
