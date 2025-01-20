package com.sn.platform.module.rule.dal.mysql.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.cache.MyBatisRedisCache;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rule.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.domain.scene.Scene;
import org.apache.ibatis.annotations.CacheNamespace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 场景信息 Mapper
 *
 * @author 超级管理员
 */
@CacheNamespace(implementation = MyBatisRedisCache.class)
@Mapper
public interface SceneMapper extends BaseMapperX<SceneDO> {

    default PageResult<SceneDO> selectPage(ScenePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getName, reqVO.getName())
                .eqIfPresent(SceneDO::getType, reqVO.getType())
                .likeIfPresent(SceneDO::getTypeName, reqVO.getTypeName())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(SceneDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDO::getId));
    }

    default List<SceneDO> selectAllList(ScenePageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getName, reqVO.getName())
                .eqIfPresent(SceneDO::getType, reqVO.getType())
                .likeIfPresent(SceneDO::getTypeName, reqVO.getTypeName())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(SceneDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(SceneDO::getId));
    }

    List<Scene> selectSceneBOByProduct(@Param("productId") String productId);
}