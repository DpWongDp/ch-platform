package com.sn.platform.module.linkage.dal.mysql.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageScenePageReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rules.LinkageRulesDO;
import com.sn.platform.module.linkage.dal.dataobject.scene.LinkageSceneDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 场景 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface LinkageSceneMapper extends BaseMapperX<LinkageSceneDO> {

    default PageResult<LinkageSceneDO> selectPage(LinkageScenePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LinkageSceneDO>()
                .likeIfPresent(LinkageSceneDO::getName, reqVO.getName())
                .eqIfPresent(LinkageSceneDO::getType, reqVO.getType())
                .eqIfPresent(LinkageSceneDO::getSceneIds, reqVO.getSceneIds())
                .eqIfPresent(LinkageSceneDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(LinkageSceneDO::getSceneEffectiveTime, reqVO.getSceneEffectiveTime())
                .betweenIfPresent(LinkageSceneDO::getSceneExpiresTime, reqVO.getSceneExpiresTime())
                .eqIfPresent(LinkageSceneDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(LinkageSceneDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LinkageSceneDO::getCategoryCode, reqVO.getCategoryCode())
                .orderByDesc(LinkageSceneDO::getId));
    }

}