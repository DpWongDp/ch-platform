package com.sn.platform.module.building.dal.mysql.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产计划设备 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface PatrolPlanDeviceMapper extends BaseMapperX<PatrolPlanDeviceDO> {

    default PageResult<PatrolPlanDeviceDO> selectPage(PatrolPlanDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolPlanDeviceDO>()
                .eqIfPresent(PatrolPlanDeviceDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(PatrolPlanDeviceDO::getPropertyId, reqVO.getPropertyId())
                .eqIfPresent(PatrolPlanDeviceDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(PatrolPlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolPlanDeviceDO::getId));
    }

}