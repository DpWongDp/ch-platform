package com.sn.platform.module.assets.dal.mysql.devicerunlogs;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备运行时长日志记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRunLogsMapper extends BaseMapperX<DeviceRunLogsDO> {

    default PageResult<DeviceRunLogsDO> selectPage(DeviceRunLogsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceRunLogsDO>()
                .eqIfPresent(DeviceRunLogsDO::getDeviceId, reqVO.getDeviceId())
                .geIfPresent(DeviceRunLogsDO::getCollectionTime,reqVO.getStartUpTime()[0])
                .ltIfPresent(DeviceRunLogsDO::getLastCollectionTime,reqVO.getStartUpTime()[1])
                .betweenIfPresent(DeviceRunLogsDO::getCollectionTime, reqVO.getCollectionTime())
                .betweenIfPresent(DeviceRunLogsDO::getLastCollectionTime, reqVO.getLastCollectionTime())
                .eqIfPresent(DeviceRunLogsDO::getYear, reqVO.getYear())
                .eqIfPresent(DeviceRunLogsDO::getMonth, reqVO.getMonth())
                .eqIfPresent(DeviceRunLogsDO::getDay, reqVO.getDay())
                .eqIfPresent(DeviceRunLogsDO::getHour, reqVO.getHour())
                .eqIfPresent(DeviceRunLogsDO::getMinute, reqVO.getMinute())
                .betweenIfPresent(DeviceRunLogsDO::getRunTime, reqVO.getRunTime())
                .betweenIfPresent(DeviceRunLogsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRunLogsDO::getId));
    }

    default List<DeviceRunLogsDO> selectList(DeviceRunLogsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceRunLogsDO>()
                .eqIfPresent(DeviceRunLogsDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(DeviceRunLogsDO::getCollectionTime, reqVO.getCollectionTime())
                .betweenIfPresent(DeviceRunLogsDO::getLastCollectionTime, reqVO.getLastCollectionTime())
                .eqIfPresent(DeviceRunLogsDO::getYear, reqVO.getYear())
                .eqIfPresent(DeviceRunLogsDO::getMonth, reqVO.getMonth())
                .eqIfPresent(DeviceRunLogsDO::getDay, reqVO.getDay())
                .eqIfPresent(DeviceRunLogsDO::getHour, reqVO.getHour())
                .eqIfPresent(DeviceRunLogsDO::getMinute, reqVO.getMinute())
                .betweenIfPresent(DeviceRunLogsDO::getRunTime, reqVO.getRunTime())
                .betweenIfPresent(DeviceRunLogsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRunLogsDO::getId));
    }

}
