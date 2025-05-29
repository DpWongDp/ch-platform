package com.sn.platform.module.maintenance.dal.mysql.patrolorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderTrendRespDTO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolAnalysisOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.enums.MaintenanceTypeEnum;
import com.sn.platform.module.maintenance.service.orderreport.bo.OrderStatisticsQueryBO;
import com.sn.platform.module.maintenance.service.orderreport.bo.OrderStatisticsResultBO;
import com.sn.platform.module.maintenance.service.repairorder.bo.RepairOrderCountReqBO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 巡检工单记录管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderMapper extends BaseMapperX<PatrolOrderDO> {

    /**
     * 巡检任务量统计
     * @param countDTO 请求参数
     * @return 统计结果
     */
    OrderCountDTO countFinishRate(@Param("dto") BaseCountDTO countDTO);

    List<PatrolOrderDO> selectOrderNeedRemind();

    default PageResult<PatrolOrderDO> selectPage(PatrolOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PatrolOrderDO>()
                .eqIfPresent(PatrolOrderDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(PatrolOrderDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(PatrolOrderDO::getName, reqVO.getName())
                .betweenIfPresent(PatrolOrderDO::getCompleteStartTime, reqVO.getCompleteStartTime())
                .eqIfPresent(PatrolOrderDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(PatrolOrderDO::getUserId, reqVO.getUserId())
                .eqIfPresent(PatrolOrderDO::getStatus, reqVO.getStatus())
                .inIfPresent(PatrolOrderDO::getStatus, reqVO.getStatusList())
                .ltIfPresent(PatrolOrderDO::getStatus,reqVO.getOrderStatus())
                .betweenIfPresent(PatrolOrderDO::getCompleteStartTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDO::getId));
    }

    default List<PatrolOrderDO> selectList(PatrolOrderExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PatrolOrderDO>()
                .eqIfPresent(PatrolOrderDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(PatrolOrderDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(PatrolOrderDO::getName, reqVO.getName())
                .betweenIfPresent(PatrolOrderDO::getCompleteStartTime, reqVO.getCompleteStartTime())
                .betweenIfPresent(PatrolOrderDO::getCompleteEndTime, reqVO.getCompleteEndTime())
                .eqIfPresent(PatrolOrderDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(PatrolOrderDO::getUserId, reqVO.getUserId())
                .eqIfPresent(PatrolOrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PatrolOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PatrolOrderDO::getId));
    }

    default PageResult<PatrolOrderDO> selectLeftPage(PatrolOrderDevicePageReqVO reqVO) {
        MPJLambdaWrapper<PatrolOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<PatrolOrderDO>()
                .selectAll(PatrolOrderDO.class)
                .leftJoin(PatrolOrderDeviceDO.class, PatrolOrderDeviceDO::getOrderId, PatrolOrderDO::getId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getStatus()), PatrolOrderDO::getStatus, reqVO.getStatus())
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), PatrolOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderCode()),PatrolOrderDO::getOrderCode,reqVO.getOrderCode())
                .like(ObjectUtil.isNotEmpty(reqVO.getName()),PatrolOrderDO::getName,reqVO.getName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getUserId()),PatrolOrderDO::getUserId,reqVO.getUserId());
        if (reqVO.getCompleteStartTime()!=null &&reqVO.getCompleteStartTime().length>0){
            mpjLambdaWrapper.ge(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()[0]),PatrolOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
            mpjLambdaWrapper.le(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()[1]),PatrolOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[1]);
        }
        IPage<PatrolOrderDO> page = this.selectJoinPage(new Page<PatrolOrderDO>(reqVO.getPageNo(), reqVO.getPageSize()), PatrolOrderDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }
    default List<PatrolOrderDO> selectLeftList(PatrolOrderDevicePageReqVO reqVO) {
        MPJLambdaWrapper<PatrolOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<PatrolOrderDO>()
                .selectAll(PatrolOrderDO.class)
                .leftJoin(PatrolOrderDeviceDO.class, PatrolOrderDeviceDO::getOrderId, PatrolOrderDO::getId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), PatrolOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eq(ObjectUtil.isNotEmpty(reqVO.getStatus()), PatrolOrderDO::getStatus, reqVO.getStatus())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderCode()),PatrolOrderDO::getOrderCode,reqVO.getOrderCode())
                .like(ObjectUtil.isNotEmpty(reqVO.getName()),PatrolOrderDO::getName,reqVO.getName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getUserId()),PatrolOrderDO::getUserId,reqVO.getUserId());
        if (reqVO.getCompleteStartTime()!=null &&reqVO.getCompleteStartTime().length>0){
            mpjLambdaWrapper.ge(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()[0]),PatrolOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
            mpjLambdaWrapper.le(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()[1]),PatrolOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[1]);
        }
        return this.selectJoinList( PatrolOrderDO.class, mpjLambdaWrapper);
    }
    default Long selectDeviceOrderCount(String deviceId) {
        MPJLambdaWrapper<PatrolOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<PatrolOrderDO>()
                .select(PatrolOrderDO::getId)
                .leftJoin(PatrolOrderDeviceDO.class, PatrolOrderDeviceDO::getOrderId, PatrolOrderDO::getId)
                .eq(ObjectUtil.isNotEmpty(deviceId), PatrolOrderDeviceDO::getDeviceId, deviceId);
        return selectJoinCount(mpjLambdaWrapper);
    }

    /**
     * 获取在某段时间内生成的巡检工单的总数/已完成数/未完成数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 巡检工单统计数据
     */
    default ParkOrderStatisticsRespVO countOrderTotal(LocalDateTime startTime, LocalDateTime endTime){
        ParkOrderStatisticsRespVO patrol = ParkOrderStatisticsRespVO.of(MaintenanceTypeEnum.PATROL.getCode());
        List<PatrolOrderDO> patrolOrderList = selectList(new LambdaQueryWrapperX<PatrolOrderDO>()
                .betweenIfPresent(PatrolOrderDO::getCompleteStartTime, startTime, endTime));
        if (CollUtil.isEmpty(patrolOrderList)){
            //没有有效的巡检工单
            return patrol;
        }
        patrol.setSumTotal(patrolOrderList.size());
        List<PatrolOrderDO> processed = patrolOrderList.stream().filter(
                        order -> MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue().equals(String.valueOf(order.getStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(processed)){
            patrol.setProcessedTotal(processed.size());
        }
        List<PatrolOrderDO> pending = patrolOrderList.stream().filter(
                        order -> !MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue().equals(String.valueOf(order.getStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(pending)){
            patrol.setPendingTotal(pending.size());
        }
        return patrol;
    }

    /**
     *
     * 根据时间统计工单数量(不同状态)
     * */
    List<PatrolAnalysisOrderRespVO> countOrderStatus(@Param("startTime") LocalDateTime startTime, @Param("endTime")LocalDateTime endTime);

    /**
     * 统计每个园区的工单已处理数、未处理数、总数
     * @param reqVO 请求对象(开始时间、结束时间、状态、租户id集合)
     * @return 统计结果
     */
    List<OrderStatisticsResultBO> countStatusTotal(@Param("reqVO") OrderStatisticsQueryBO reqVO);

    List<OrderMonthCountRespDTO> countByMonth(@Param("dto") BaseCountDTO countDTO);

    List<OrderDayCountRespDTO> countByDay(@Param("dto") BaseCountDTO dto);

    /**
     * 统计某段时间内每天的巡检工单总数、已完成数、未完成数
     * @param reqBO 请求参数(包括：开始时间、结束时间、统计标准状态)
     * @return 统计结果
     */
    List<OrderTrendRespDTO> countOrderTrend(@Param("reqBO") RepairOrderCountReqBO reqBO);

    /**
     * 按天统计工单数量
     * @return 每天的工单数量统计
     */
    List<OrderDayCountRespDTO> countByInterval(@Param("dto") BaseCountDTO countDTO);
}
