package com.sn.platform.module.linkage.dal.mysql.rules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesPageReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rules.LinkageRulesDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 规则 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface LinkageRulesMapper extends BaseMapperX<LinkageRulesDO> {

    default PageResult<LinkageRulesDO> selectPage(LinkageRulesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LinkageRulesDO>()
                .eqIfPresent(LinkageRulesDO::getSceneActionIds, reqVO.getSceneActionIds())
                .eqIfPresent(LinkageRulesDO::getCronTrigger, reqVO.getCronTrigger())
                .eqIfPresent(LinkageRulesDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(LinkageRulesDO::getRuleEffectiveTime, reqVO.getRuleEffectiveTime())
                .betweenIfPresent(LinkageRulesDO::getRuleExpiresTime, reqVO.getRuleExpiresTime())
                .likeIfPresent(LinkageRulesDO::getRuleName, reqVO.getRuleName())
                .eqIfPresent(LinkageRulesDO::getRuleStatus, reqVO.getRuleStatus())
                .eqIfPresent(LinkageRulesDO::getRuleType, reqVO.getRuleType())
                .eqIfPresent(LinkageRulesDO::getTriggerMatch, reqVO.getTriggerMatch())
                .betweenIfPresent(LinkageRulesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LinkageRulesDO::getCategoryCode, reqVO.getCategoryCode())
                .orderByDesc(LinkageRulesDO::getId));
    }

}