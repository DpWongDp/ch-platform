package com.sn.platform.module.assets.dal.mysql.devicemodelhis;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisAttrRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisDeviceRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 设备历史数据关联 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceModelHisMapper extends BaseMapperX<DeviceModelHisDO> {

    default PageResult<DeviceModelHisDO> selectPage(DeviceModelHisPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceModelHisDO>()
                .eqIfPresent(DeviceModelHisDO::getEventId, reqVO.getEventId())
                .eqIfPresent(DeviceModelHisDO::getDriveIdentify, reqVO.getDriveIdentify())
                .likeIfPresent(DeviceModelHisDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceModelHisDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceModelHisDO::getAttr, reqVO.getAttr())
                .eqIfPresent(DeviceModelHisDO::getValue, reqVO.getValue())
                .eqIfPresent(DeviceModelHisDO::getProcess, reqVO.getProcess())
                .betweenIfPresent(DeviceModelHisDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceModelHisDO::getId));
    }

    default List<DeviceModelHisDO> selectList(DeviceModelHisExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceModelHisDO>()
                .eqIfPresent(DeviceModelHisDO::getEventId, reqVO.getEventId())
                .eqIfPresent(DeviceModelHisDO::getDriveIdentify, reqVO.getDriveIdentify())
                .likeIfPresent(DeviceModelHisDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceModelHisDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceModelHisDO::getAttr, reqVO.getAttr())
                .eqIfPresent(DeviceModelHisDO::getValue, reqVO.getValue())
                .eqIfPresent(DeviceModelHisDO::getProcess, reqVO.getProcess())
                .betweenIfPresent(DeviceModelHisDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceModelHisDO::getId));
    }
    DeviceModelHisDeviceRespVO  statisticsDeviceByDateCount(@Param("startTime")LocalDateTime start,@Param("endTime") LocalDateTime end,@Param("deviceCode") String deviceCode,@Param("modelType") String modelType);

    List<DeviceModelHisAttrRespVO> selectDeviceByDateCount(@Param("sort_i")int sorti, @Param("sort_j") int sortj,@Param("attr") String attr,@Param("deviceCode") String deviceCode,  @Param("start")LocalDateTime startDateTime ,@Param("end") LocalDateTime endDateTime);

    BigDecimal selectDeviceByDate(@Param("endTime") LocalDateTime endTime, @Param("modelType") String modelType);
}
