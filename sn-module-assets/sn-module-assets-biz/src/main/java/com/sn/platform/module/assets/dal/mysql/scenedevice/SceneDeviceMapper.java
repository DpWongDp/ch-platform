package com.sn.platform.module.assets.dal.mysql.scenedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDevicePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产设备场景关联设备管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface SceneDeviceMapper extends BaseMapperX<SceneDeviceDO> {

    default PageResult<SceneDeviceDO> selectPage(SceneDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SceneDeviceDO>()
                .eqIfPresent(SceneDeviceDO::getAssetsSceneId, reqVO.getAssetsSceneId())
                .eqIfPresent(SceneDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(SceneDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDeviceDO::getId));
    }

    default List<SceneDeviceDO> selectList(SceneDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SceneDeviceDO>()
                .eqIfPresent(SceneDeviceDO::getAssetsSceneId, reqVO.getAssetsSceneId())
                .eqIfPresent(SceneDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(SceneDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SceneDeviceDO::getId));
    }

}
