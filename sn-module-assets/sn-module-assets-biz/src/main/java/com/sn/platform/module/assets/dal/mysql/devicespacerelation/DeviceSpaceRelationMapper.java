package com.sn.platform.module.assets.dal.mysql.devicespacerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备空间关系 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface DeviceSpaceRelationMapper extends BaseMapperX<DeviceSpaceRelationDO> {

    default PageResult<DeviceSpaceRelationDO> selectPage(DeviceSpaceRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceSpaceRelationDO>()
                .eqIfPresent(DeviceSpaceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(DeviceSpaceRelationDO::getSpaceId, reqVO.getSpaceId())
                .orderByDesc(DeviceSpaceRelationDO::getId));
    }

    default List<DeviceSpaceRelationDO> selectList(DeviceSpaceRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceSpaceRelationDO>()
                .eqIfPresent(DeviceSpaceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(DeviceSpaceRelationDO::getSpaceId, reqVO.getSpaceId())
                .orderByDesc(DeviceSpaceRelationDO::getId));
    }

}
