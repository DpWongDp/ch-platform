package com.sn.platform.module.assets.dal.mysql.eventalarm;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.*;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 设备管理告警 Mapper
 *
 * @author tester11
 */
@Mapper
public interface EventAlarmMapper extends BaseMapperX<EventAlarmDO> {

    default PageResult<EventAlarmDO> selectPage(EventAlarmPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EventAlarmDO>()
                .betweenIfPresent(EventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(EventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .betweenIfPresent(EventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .eqIfPresent(EventAlarmDO::getOrderType, reqVO.getOrderType())
                .likeIfPresent(EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eqIfPresent(EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(EventAlarmDO::getDealType, reqVO.getDealType())
                .likeIfPresent(EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(EventAlarmDO::getAlarmValue, reqVO.getAlarmValue())
                .eqIfPresent(EventAlarmDO::getElectricCurrent, reqVO.getElectricCurrent())
                .eqIfPresent(EventAlarmDO::getElectricVoltage, reqVO.getElectricVoltage())
                .eqIfPresent(EventAlarmDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(EventAlarmDO::getAlarmChildType, reqVO.getAlarmChildType())
                .eqIfPresent(EventAlarmDO::getAlarmTriggerType, reqVO.getAlarmTriggerType())
                .orderByDesc(EventAlarmDO::getAlarmTime));
    }

    default List<EventAlarmDO> selectList(EventAlarmExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EventAlarmDO>()
                .betweenIfPresent(EventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(EventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eqIfPresent(EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eqIfPresent(EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .betweenIfPresent(EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eqIfPresent(EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .betweenIfPresent(EventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eqIfPresent(EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eqIfPresent(EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eqIfPresent(EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eqIfPresent(EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eqIfPresent(EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eqIfPresent(EventAlarmDO::getDealType, reqVO.getDealType())
                .likeIfPresent(EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .eqIfPresent(EventAlarmDO::getAlarmValue, reqVO.getAlarmValue())
                .eqIfPresent(EventAlarmDO::getElectricCurrent, reqVO.getElectricCurrent())
                .eqIfPresent(EventAlarmDO::getElectricVoltage, reqVO.getElectricVoltage())
                .eqIfPresent(EventAlarmDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(EventAlarmDO::getAlarmChildType, reqVO.getAlarmChildType())
                .eqIfPresent(EventAlarmDO::getAlarmTriggerType, reqVO.getAlarmTriggerType())
                .orderByDesc(EventAlarmDO::getId));
    }

    default PageResult<EventAlarmDO> selectPageByDevice(EventAlarmProcessPageReqVO reqVO) {
        MPJLambdaWrapper<EventAlarmDO> mpjLambdaWrapper = new MPJLambdaWrapper<EventAlarmDO>()
                .selectAll(EventAlarmDO.class)
                .leftJoin(DeviceDO.class, DeviceDO::getId, EventAlarmDO::getDeviceId)
                .leftJoin(ProductDO.class, ProductDO::getId, DeviceDO::getProductId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmLevel()), EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmType()), EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eq(ObjectUtil.isNotEmpty(reqVO.getEventCode()), EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceCode()), EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getStatus()), EventAlarmDO::getStatus, reqVO.getStatus())
                .eq(ObjectUtil.isNotEmpty(reqVO.getIsOrder()), EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eq(ObjectUtil.isNotEmpty(reqVO.getIsFalse()), EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandlerId()), EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleTime()), EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleResult()), EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmAddress()), EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmDesc()), EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eq(ObjectUtil.isNotEmpty(reqVO.getRemarks()), EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eq(ObjectUtil.isNotEmpty(reqVO.getPhotoUrl()), EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandlePhoto()), EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eq(ObjectUtil.isNotEmpty(reqVO.getFlowId()), EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getOrderCode()), EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getOrderType()), EventAlarmDO::getOrderType, reqVO.getOrderType())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderName()), EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleUrl()), EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDevicePlace()), EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eq(ObjectUtil.isNotEmpty(reqVO.getVideoBackUrl()), EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceNameEn()), EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDealType()), EventAlarmDO::getDealType, reqVO.getDealType())
                .like(ObjectUtil.isNotEmpty(reqVO.getDeviceName()), EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDevicePlaceId()), EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .in(ObjectUtil.isNotEmpty(reqVO.getProductCodes()),ProductDO::getProductCode, reqVO.getProductCodes())
                .orderByDesc(EventAlarmDO::getId);
        if (ObjectUtil.isNotEmpty(reqVO.getCreateTime())) {
            if (reqVO.getCreateTime().length > 0) {
                mpjLambdaWrapper.between(true, EventAlarmDO::getCreateTime, reqVO.getCreateTime()[0], reqVO.getCreateTime()[1]);
            }
        }
        if (ObjectUtil.isNotEmpty(reqVO.getAlarmTime())) {
            if (reqVO.getAlarmTime().length > 0) {
                mpjLambdaWrapper.between(true, EventAlarmDO::getAlarmTime, reqVO.getAlarmTime()[0], reqVO.getAlarmTime()[1]);
            }
        }
        IPage<EventAlarmDO> page = this.selectJoinPage(new Page<EventAlarmDO>(reqVO.getPageNo(), reqVO.getPageSize()), EventAlarmDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }


    default List<EventAlarmDO> selectListCarbon(EventAlarmProcessReqVO reqVO) {
        MPJLambdaWrapper<EventAlarmDO> mpjLambdaWrapper = new MPJLambdaWrapper<EventAlarmDO>()
                .selectAll(EventAlarmDO.class)
                .leftJoin(DeviceDO.class, DeviceDO::getId, EventAlarmDO::getDeviceId)
                .leftJoin(ProductDO.class, ProductDO::getId, DeviceDO::getProductId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmLevel()), EventAlarmDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmType()), EventAlarmDO::getAlarmType, reqVO.getAlarmType())
                .eq(ObjectUtil.isNotEmpty(reqVO.getEventCode()), EventAlarmDO::getEventCode, reqVO.getEventCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), EventAlarmDO::getDeviceId, reqVO.getDeviceId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceCode()), EventAlarmDO::getDeviceCode, reqVO.getDeviceCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getStatus()), EventAlarmDO::getStatus, reqVO.getStatus())
                .eq(ObjectUtil.isNotEmpty(reqVO.getIsOrder()), EventAlarmDO::getIsOrder, reqVO.getIsOrder())
                .eq(ObjectUtil.isNotEmpty(reqVO.getIsFalse()), EventAlarmDO::getIsFalse, reqVO.getIsFalse())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandlerId()), EventAlarmDO::getHandlerId, reqVO.getHandlerId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleTime()), EventAlarmDO::getHandleTime, reqVO.getHandleTime())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleResult()), EventAlarmDO::getHandleResult, reqVO.getHandleResult())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmAddress()), EventAlarmDO::getAlarmAddress, reqVO.getAlarmAddress())
                .eq(ObjectUtil.isNotEmpty(reqVO.getAlarmDesc()), EventAlarmDO::getAlarmDesc, reqVO.getAlarmDesc())
                .eq(ObjectUtil.isNotEmpty(reqVO.getRemarks()), EventAlarmDO::getRemarks, reqVO.getRemarks())
                .eq(ObjectUtil.isNotEmpty(reqVO.getPhotoUrl()), EventAlarmDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandlePhoto()), EventAlarmDO::getHandlePhoto, reqVO.getHandlePhoto())
                .eq(ObjectUtil.isNotEmpty(reqVO.getFlowId()), EventAlarmDO::getFlowId, reqVO.getFlowId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getOrderCode()), EventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .eq(ObjectUtil.isNotEmpty(reqVO.getOrderType()), EventAlarmDO::getOrderType, reqVO.getOrderType())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderName()), EventAlarmDO::getOrderName, reqVO.getOrderName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getHandleUrl()), EventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDevicePlace()), EventAlarmDO::getDevicePlace, reqVO.getDevicePlace())
                .eq(ObjectUtil.isNotEmpty(reqVO.getVideoBackUrl()), EventAlarmDO::getVideoBackUrl, reqVO.getVideoBackUrl())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceNameEn()), EventAlarmDO::getDeviceNameEn, reqVO.getDeviceNameEn())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDealType()), EventAlarmDO::getDealType, reqVO.getDealType())
                .like(ObjectUtil.isNotEmpty(reqVO.getDeviceName()), EventAlarmDO::getDeviceName, reqVO.getDeviceName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDevicePlaceId()), EventAlarmDO::getDevicePlaceId, reqVO.getDevicePlaceId())
                .in(ObjectUtil.isNotEmpty(reqVO.getProductCodes()),ProductDO::getProductCode, reqVO.getProductCodes())
                .orderByDesc(EventAlarmDO::getId);
        if (ObjectUtil.isNotEmpty(reqVO.getCreateTime())) {
            if (reqVO.getCreateTime().length > 0) {
                mpjLambdaWrapper.between(true, EventAlarmDO::getCreateTime, reqVO.getCreateTime()[0], reqVO.getCreateTime()[1]);
            }
        }
        if (ObjectUtil.isNotEmpty(reqVO.getAlarmTime())) {
            if (reqVO.getAlarmTime().length > 0) {
                mpjLambdaWrapper.between(true, EventAlarmDO::getAlarmTime, reqVO.getAlarmTime()[0], reqVO.getAlarmTime()[1]);
            }
        }

        return this.selectJoinList(EventAlarmDO.class, mpjLambdaWrapper);
    }

    EventAlarmPointCountRespVO recentThirtyAlarmNum(@Param("spaceId") String spaceId);

    /**
     * 根据工单状态和时间统计数量
     * @return
     */
    List<EventAlarmMapByStatusRespVO>   selectMapByStatus(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime);
    /**
     * 根据工单是否误报和时间统计数量
     * @return
     */
    int  selectMapByIsFalse(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("type") Integer type);

    /**
     * 根据时间参数和设备code查询告警中子类型列表
     * @param startTime
     * @param endTime
     * @param deviceCode
     * @return
     */
    List<Integer> selectChildTypeByDevice(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("deviceCode") String deviceCode);

    List<EventAlarmChildTypeRespVO> selectMapByChildType(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("deviceCode") String deviceCode,@Param("alarmTriggerType") Integer alarmTriggerType);

    Long selectProductDeviceAlarmAnalysis(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("categoryCode") String categoryCode,@Param("alarmType") Integer alarmType,@Param("alarmTriggerType") Integer alarmTriggerType);

    Long selectProductCategoryIdAlarmAnalysis(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("categoryId") Integer categoryId,@Param("alarmType") Integer alarmType,@Param("alarmTriggerType") Integer alarmTriggerType);
    List<EventAlarmFaultTypeRespVO> getProductDeviceAlarmFaultType(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime,@Param("categoryId") Integer categoryId,@Param("alarmType") Integer alarmType,@Param("alarmTriggerType") Integer alarmTriggerType);

    IPage<EventAlarmDO> selectSpaceCodePage(Page<EventAlarmDO> page,@Param("vo") EventAlarmSpacePageReqVO reqVO);

}
