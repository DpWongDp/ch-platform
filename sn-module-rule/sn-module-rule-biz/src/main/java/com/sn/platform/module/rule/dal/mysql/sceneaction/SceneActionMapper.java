package com.sn.platform.module.rule.dal.mysql.sceneaction;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.cache.MyBatisRedisCache;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionPageReqVO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import org.apache.ibatis.annotations.CacheNamespace;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 场景执行器 Mapper
 *
 * @author 超级管理员
 */
@CacheNamespace(implementation = MyBatisRedisCache.class)
@Mapper
public interface SceneActionMapper extends BaseMapperX<SceneActionDO> {

    default PageResult<SceneActionDO> selectPage(SceneActionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneActionDO>()
                .eqIfPresent(SceneActionDO::getSceneId, reqVO.getSceneId())
                .eqIfPresent(SceneActionDO::getTriggerId, reqVO.getTriggerId())
                .eqIfPresent(SceneActionDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneActionDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneActionDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneActionDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SceneActionDO::getExecutors, reqVO.getExecutors())
                .orderByDesc(SceneActionDO::getId));
    }

    default List<SceneActionDO> selectAllList(SceneActionPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneActionDO>()
                .eqIfPresent(SceneActionDO::getSceneId, reqVO.getSceneId())
                .eqIfPresent(SceneActionDO::getTriggerId, reqVO.getTriggerId())
                .eqIfPresent(SceneActionDO::getParallel, reqVO.getParallel())
                .eqIfPresent(SceneActionDO::getOptions, reqVO.getOptions())
                .eqIfPresent(SceneActionDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneActionDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SceneActionDO::getExecutors, reqVO.getExecutors())
            .orderByDesc(SceneActionDO::getId));
    }

}