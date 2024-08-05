package com.sn.platform.module.assets.dal.mysql.deviceruntime;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeExportReqVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备运行时长记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRunTimeMapper extends BaseMapperX<DeviceRunTimeDO> {

    default PageResult<DeviceRunTimeDO> selectPage(DeviceRunTimePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceRunTimeDO>()
                .eqIfPresent(DeviceRunTimeDO::getType, reqVO.getType())
                .eqIfPresent(DeviceRunTimeDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceRunTimeDO::getYear, reqVO.getYear())
                .eqIfPresent(DeviceRunTimeDO::getMonth, reqVO.getMonth())
                .eqIfPresent(DeviceRunTimeDO::getDay, reqVO.getDay())
                .eqIfPresent(DeviceRunTimeDO::getHour, reqVO.getHour())
                .eqIfPresent(DeviceRunTimeDO::getMinute, reqVO.getMinute())
                .betweenIfPresent(DeviceRunTimeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRunTimeDO::getId));
    }

    default List<DeviceRunTimeDO> selectList(DeviceRunTimeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceRunTimeDO>()
                .eqIfPresent(DeviceRunTimeDO::getType, reqVO.getType())
                .eqIfPresent(DeviceRunTimeDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceRunTimeDO::getYear, reqVO.getYear())
                .eqIfPresent(DeviceRunTimeDO::getMonth, reqVO.getMonth())
                .eqIfPresent(DeviceRunTimeDO::getDay, reqVO.getDay())
                .eqIfPresent(DeviceRunTimeDO::getHour, reqVO.getHour())
                .eqIfPresent(DeviceRunTimeDO::getMinute, reqVO.getMinute())
                .betweenIfPresent(DeviceRunTimeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRunTimeDO::getId));
    }

}
