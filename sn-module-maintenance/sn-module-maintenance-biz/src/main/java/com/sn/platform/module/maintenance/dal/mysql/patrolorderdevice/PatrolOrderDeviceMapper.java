package com.sn.platform.module.maintenance.dal.mysql.patrolorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 巡检工单关联设备管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderDeviceMapper extends BaseMapperX<PatrolOrderDeviceDO> {

    default PageResult<PatrolOrderDeviceDO> selectPage(PatrolOrderDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolOrderDeviceDO>()
                .eqIfPresent(PatrolOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(PatrolOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(PatrolOrderDeviceDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PatrolOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDeviceDO::getId));
    }

    default List<PatrolOrderDeviceDO> selectList(PatrolOrderDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolOrderDeviceDO>()
                .eqIfPresent(PatrolOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(PatrolOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(PatrolOrderDeviceDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PatrolOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDeviceDO::getId));
    }
    MaintenanceDeviceRespVO countDeviceByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);
}
