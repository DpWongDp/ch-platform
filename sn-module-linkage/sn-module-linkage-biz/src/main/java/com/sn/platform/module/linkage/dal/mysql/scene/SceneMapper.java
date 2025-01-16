package com.sn.platform.module.linkage.dal.mysql.scene;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.linkage.dal.dataobject.scene.SceneDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.linkage.controller.admin.scene.vo.*;

/**
 * 场景联动 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface SceneMapper extends BaseMapperX<SceneDO> {

    default PageResult<SceneDO> selectPage(ScenePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getName, reqVO.getName())
                .eqIfPresent(SceneDO::getTriggerType, reqVO.getTriggerType())
                .eqIfPresent(SceneDO::getTrigger, reqVO.getTrigger())
                .eqIfPresent(SceneDO::getTerms, reqVO.getTerms())
                .eqIfPresent(SceneDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneDO::getActions, reqVO.getActions())
                .eqIfPresent(SceneDO::getBranches, reqVO.getBranches())
                .eqIfPresent(SceneDO::getState, reqVO.getState())
                .eqIfPresent(SceneDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDO::getId));
    }

    default List<SceneDO> selectAllList(ScenePageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getName, reqVO.getName())
                .eqIfPresent(SceneDO::getTriggerType, reqVO.getTriggerType())
                .eqIfPresent(SceneDO::getTrigger, reqVO.getTrigger())
                .eqIfPresent(SceneDO::getTerms, reqVO.getTerms())
                .eqIfPresent(SceneDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneDO::getActions, reqVO.getActions())
                .eqIfPresent(SceneDO::getBranches, reqVO.getBranches())
                .eqIfPresent(SceneDO::getState, reqVO.getState())
                .eqIfPresent(SceneDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(SceneDO::getId));
    }

}