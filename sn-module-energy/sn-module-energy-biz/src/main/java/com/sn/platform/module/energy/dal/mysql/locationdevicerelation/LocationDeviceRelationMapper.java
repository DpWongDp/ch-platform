package com.sn.platform.module.energy.dal.mysql.locationdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 区域用能配置和设备关联 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface LocationDeviceRelationMapper extends BaseMapperX<LocationDeviceRelationDO> {

    default PageResult<LocationDeviceRelationDO> selectPage(LocationDeviceRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LocationDeviceRelationDO>()
                .eqIfPresent(LocationDeviceRelationDO::getLocationId, reqVO.getLocationId())
                .eqIfPresent(LocationDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(LocationDeviceRelationDO::getType, reqVO.getType())
                .likeIfPresent(LocationDeviceRelationDO::getDeviceName, reqVO.getDeviceName())
                .betweenIfPresent(LocationDeviceRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LocationDeviceRelationDO::getId));
    }

    default List<LocationDeviceRelationDO> selectList(LocationDeviceRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<LocationDeviceRelationDO>()
                .eqIfPresent(LocationDeviceRelationDO::getLocationId, reqVO.getLocationId())
                .eqIfPresent(LocationDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(LocationDeviceRelationDO::getType, reqVO.getType())
                .likeIfPresent(LocationDeviceRelationDO::getDeviceName, reqVO.getDeviceName())
                .betweenIfPresent(LocationDeviceRelationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LocationDeviceRelationDO::getId));
    }

    /**
     * 根据类型获取区域id并去重
     * @param reqVO 包含能源类型
     * @return 区域id list
     */
    List<Long> selectLocationIdDistinct(@Param("reqVO") LocationDeviceRelationExportReqVO reqVO);

}
