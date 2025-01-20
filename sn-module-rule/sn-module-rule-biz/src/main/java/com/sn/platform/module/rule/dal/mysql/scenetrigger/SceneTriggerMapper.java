package com.sn.platform.module.rule.dal.mysql.scenetrigger;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.cache.MyBatisRedisCache;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerPageReqVO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import org.apache.ibatis.annotations.CacheNamespace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 场景触发器 Mapper
 *
 * @author 超级管理员
 */
@CacheNamespace(implementation = MyBatisRedisCache.class)
@Mapper
public interface SceneTriggerMapper extends BaseMapperX<SceneTriggerDO> {

    default PageResult<SceneTriggerDO> selectPage(SceneTriggerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneTriggerDO>()
                .eqIfPresent(SceneTriggerDO::getSceneId, reqVO.getSceneId())
                .likeIfPresent(SceneTriggerDO::getName, reqVO.getName())
                // .eqIfPresent(SceneTriggerDO::getDevice, reqVO.getDevice())
                .eqIfPresent(SceneTriggerDO::getTimer, reqVO.getTimer())
                .eqIfPresent(SceneTriggerDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneTriggerDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SceneTriggerDO::getType, reqVO.getType())
                .eqIfPresent(SceneTriggerDO::getProductId, reqVO.getProductId())
                .eqIfPresent(SceneTriggerDO::getManual, reqVO.getManual())
                .eqIfPresent(SceneTriggerDO::getShakeLimit, reqVO.getShakeLimit())
                .orderByDesc(SceneTriggerDO::getId));
    }

    default List<SceneTriggerDO> selectAllList(SceneTriggerPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneTriggerDO>()
                .eqIfPresent(SceneTriggerDO::getSceneId, reqVO.getSceneId())
                .likeIfPresent(SceneTriggerDO::getName, reqVO.getName())
                // .eqIfPresent(SceneTriggerDO::getDevice, reqVO.getDevice())
                .eqIfPresent(SceneTriggerDO::getTimer, reqVO.getTimer())
                .eqIfPresent(SceneTriggerDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneTriggerDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SceneTriggerDO::getType, reqVO.getType())
                .eqIfPresent(SceneTriggerDO::getProductId, reqVO.getProductId())
                .eqIfPresent(SceneTriggerDO::getManual, reqVO.getManual())
                .eqIfPresent(SceneTriggerDO::getShakeLimit, reqVO.getShakeLimit())
            .orderByDesc(SceneTriggerDO::getId));
    }

    List<SceneTriggerDO> selectAllRuleByProductId(@Param("productId") String productId);
}