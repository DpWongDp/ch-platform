package com.sn.platform.module.rule.dal.mysql.sceneaction;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.*;

/**
 * 场景执行器 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface SceneActionMapper extends BaseMapperX<SceneActionDO> {

    default PageResult<SceneActionDO> selectPage(SceneActionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneActionDO>()
                .eqIfPresent(SceneActionDO::getSceneId, reqVO.getSceneId())
                .eqIfPresent(SceneActionDO::getTriggerId, reqVO.getTriggerId())
                .eqIfPresent(SceneActionDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneActionDO::getExecutor, reqVO.getExecutor())
                .eqIfPresent(SceneActionDO::getAlarm, reqVO.getAlarm())
                .eqIfPresent(SceneActionDO::getNotify, reqVO.getNotify())
                .eqIfPresent(SceneActionDO::getDevice, reqVO.getDevice())
                .eqIfPresent(SceneActionDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneActionDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneActionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneActionDO::getId));
    }

    default List<SceneActionDO> selectAllList(SceneActionPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneActionDO>()
                .eqIfPresent(SceneActionDO::getSceneId, reqVO.getSceneId())
                .eqIfPresent(SceneActionDO::getTriggerId, reqVO.getTriggerId())
                .eqIfPresent(SceneActionDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneActionDO::getExecutor, reqVO.getExecutor())
                .eqIfPresent(SceneActionDO::getAlarm, reqVO.getAlarm())
                .eqIfPresent(SceneActionDO::getNotify, reqVO.getNotify())
                .eqIfPresent(SceneActionDO::getDevice, reqVO.getDevice())
                .eqIfPresent(SceneActionDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneActionDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneActionDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(SceneActionDO::getId));
    }

}