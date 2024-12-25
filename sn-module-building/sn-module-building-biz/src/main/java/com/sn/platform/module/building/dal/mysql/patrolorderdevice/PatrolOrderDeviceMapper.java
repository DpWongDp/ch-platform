package com.sn.platform.module.building.dal.mysql.patrolorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceTypeRespVO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产计划设备 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface PatrolOrderDeviceMapper extends BaseMapperX<PatrolOrderDeviceDO> {

    default PageResult<PatrolOrderDeviceDO> selectPage(PatrolOrderDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolOrderDeviceDO>()
                .eqIfPresent(PatrolOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(PatrolOrderDeviceDO::getPropertyId, reqVO.getPropertyId())
                .betweenIfPresent(PatrolOrderDeviceDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(PatrolOrderDeviceDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(PatrolOrderDeviceDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PatrolOrderDeviceDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(PatrolOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .ne(reqVO.getIsKeepWatch(),PatrolOrderDeviceDO::getStatus, 0)
                .orderByDesc(PatrolOrderDeviceDO::getId));
    }

    PatrolOrderDeviceTypeRespVO selectTotalByOrderId(Long orderId);

}