package com.sn.platform.module.assets.dal.mysql.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.scene.vo.SceneExportReqVO;
import com.sn.platform.module.assets.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.scene.SceneDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产设备场景管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface SceneMapper extends BaseMapperX<SceneDO> {

    default PageResult<SceneDO> selectPage(ScenePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getAssetsSceneName, reqVO.getAssetsSceneName())
                .eqIfPresent(SceneDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDO::getId));
    }

    default List<SceneDO> selectList(SceneExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneDO>()
                .likeIfPresent(SceneDO::getAssetsSceneName, reqVO.getAssetsSceneName())
                .eqIfPresent(SceneDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SceneDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(SceneDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDO::getId));
    }

}
