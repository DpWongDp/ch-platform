package com.sn.platform.module.rules.dal.mysql.configrulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.ConfigRuleBindPageReqVO;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规则配置和规则参数关系 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ConfigRuleBindMapper extends BaseMapperX<ConfigRuleBindDO> {

    default PageResult<ConfigRuleBindDO> selectPage(ConfigRuleBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ConfigRuleBindDO>()
                .eqIfPresent(ConfigRuleBindDO::getConfigId, reqVO.getConfigId())
                .likeIfPresent(ConfigRuleBindDO::getConfigName, reqVO.getConfigName())
                .eqIfPresent(ConfigRuleBindDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(ConfigRuleBindDO::getRuleName, reqVO.getRuleName())
                .orderByDesc(ConfigRuleBindDO::getId));
    }

    default List<ConfigRuleBindDO> selectList(ConfigRuleBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ConfigRuleBindDO>()
                .eqIfPresent(ConfigRuleBindDO::getConfigId, reqVO.getConfigId())
                .likeIfPresent(ConfigRuleBindDO::getConfigName, reqVO.getConfigName())
                .eqIfPresent(ConfigRuleBindDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(ConfigRuleBindDO::getRuleName, reqVO.getRuleName())
                .orderByDesc(ConfigRuleBindDO::getId));
    }

}
