package com.sn.platform.module.building.dal.mysql.checkplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDevicePageReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 盘点计划设备 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface CheckPlanDeviceMapper extends BaseMapperX<CheckPlanDeviceDO> {

    default PageResult<CheckPlanDeviceDO> selectPage(CheckPlanDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckPlanDeviceDO>()
                .eqIfPresent(CheckPlanDeviceDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(CheckPlanDeviceDO::getPropertyId, reqVO.getPropertyId())
                .eqIfPresent(CheckPlanDeviceDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(CheckPlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckPlanDeviceDO::getId));
    }

}