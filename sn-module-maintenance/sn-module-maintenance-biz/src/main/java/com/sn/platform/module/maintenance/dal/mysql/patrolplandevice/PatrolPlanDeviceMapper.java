package com.sn.platform.module.maintenance.dal.mysql.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 巡检关联设备 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolPlanDeviceMapper extends BaseMapperX<PatrolPlanDeviceDO> {

    default PageResult<PatrolPlanDeviceDO> selectPage(PatrolPlanDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolPlanDeviceDO>()
                .eqIfPresent(PatrolPlanDeviceDO::getMaintenancePlanId, reqVO.getMaintenancePlanId())
                .eqIfPresent(PatrolPlanDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(PatrolPlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolPlanDeviceDO::getId));
    }

    default List<PatrolPlanDeviceDO> selectList(PatrolPlanDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolPlanDeviceDO>()
                .eqIfPresent(PatrolPlanDeviceDO::getMaintenancePlanId, reqVO.getMaintenancePlanId())
                .eqIfPresent(PatrolPlanDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(PatrolPlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolPlanDeviceDO::getId));
    }

}
