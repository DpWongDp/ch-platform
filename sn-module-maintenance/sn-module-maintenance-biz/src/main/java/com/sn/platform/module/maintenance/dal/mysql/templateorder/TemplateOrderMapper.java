package com.sn.platform.module.maintenance.dal.mysql.templateorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderTrendRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.RepairDeviceCountDTO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateAnalysisRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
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
 * 工单记录管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderMapper extends BaseMapperX<TemplateOrderDO> {

    /**
     * 保养任务量统计
     * @param countDTO 请求参数
     * @return 统计结果
     */
    OrderCountDTO countFinishRate(@Param("dto") BaseCountDTO countDTO);

    List<TemplateOrderDO> selectOrderNeedRemind();

    default PageResult<TemplateOrderDO> selectPage(TemplateOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplateOrderDO>()
                .eqIfPresent(TemplateOrderDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(TemplateOrderDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(TemplateOrderDO::getName, reqVO.getName())
                .betweenIfPresent(TemplateOrderDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .eqIfPresent(TemplateOrderDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TemplateOrderDO::getStatus, reqVO.getStatus())
                .inIfPresent(TemplateOrderDO::getStatus, reqVO.getStatusList())
                .ltIfPresent(TemplateOrderDO::getStatus,reqVO.getOrderStatus())
                .betweenIfPresent(TemplateOrderDO::getCompleteStartTime, reqVO.getCompleteStartTime())
                .orderByDesc(TemplateOrderDO::getId));
    }

    default List<TemplateOrderDO> selectList(TemplateOrderExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplateOrderDO>()
                .eqIfPresent(TemplateOrderDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(TemplateOrderDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(TemplateOrderDO::getName, reqVO.getName())
                .betweenIfPresent(TemplateOrderDO::getCompleteStartTime, reqVO.getCompleteStartTime())
                .betweenIfPresent(TemplateOrderDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .betweenIfPresent(TemplateOrderDO::getCompleteEndTime, reqVO.getCompleteEndTime())
                .eqIfPresent(TemplateOrderDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TemplateOrderDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TemplateOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateOrderDO::getId));
    }
    default PageResult<TemplateOrderDO> selectLeftPage(TemplateOrderDevicePageReqVO reqVO) {
        MPJLambdaWrapper<TemplateOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<TemplateOrderDO>()
                .selectAll(TemplateOrderDO.class)
                .leftJoin(TemplateOrderDeviceDO.class, TemplateOrderDeviceDO::getOrderId, TemplateOrderDeviceDO::getId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), TemplateOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderCode()), TemplateOrderDO::getOrderCode,reqVO.getOrderCode())
                .like(ObjectUtil.isNotEmpty(reqVO.getName()),TemplateOrderDO::getName,reqVO.getName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getUserId()),TemplateOrderDO::getUserId,reqVO.getUserId());
        if (reqVO.getCompleteStartTime()!=null&&reqVO.getCompleteStartTime().length>0){
            mpjLambdaWrapper.ge(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
            mpjLambdaWrapper.le(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[1]);
        }
        if (ObjectUtil.isNotNull(reqVO.getStatus())){
            mpjLambdaWrapper.eq(TemplateOrderDO::getStatus, reqVO.getStatus());
        }
        IPage<TemplateOrderDO> page = this.selectJoinPage(new Page<TemplateOrderDO>(reqVO.getPageNo(), reqVO.getPageSize()), TemplateOrderDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    default List<TemplateOrderDO> selectLeftList(TemplateOrderDevicePageReqVO reqVO) {
        MPJLambdaWrapper<TemplateOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<TemplateOrderDO>()
                .selectAll(TemplateOrderDO.class)
                .leftJoin(TemplateOrderDeviceDO.class, TemplateOrderDeviceDO::getOrderId, TemplateOrderDeviceDO::getId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getDeviceId()), TemplateOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .like(ObjectUtil.isNotEmpty(reqVO.getOrderCode()), TemplateOrderDO::getOrderCode,reqVO.getOrderCode())
                .like(ObjectUtil.isNotEmpty(reqVO.getName()),TemplateOrderDO::getName,reqVO.getName())
                .eq(ObjectUtil.isNotEmpty(reqVO.getUserId()),TemplateOrderDO::getUserId,reqVO.getUserId());
        if (reqVO.getCompleteStartTime()!=null&&reqVO.getCompleteStartTime().length>0){
            mpjLambdaWrapper.ge(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
            mpjLambdaWrapper.lt(ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[1]);
        }
        return this.selectJoinList(TemplateOrderDO.class, mpjLambdaWrapper);
    }
    default Long selectDeviceOrderCount(String deviceId) {
        MPJLambdaWrapper<TemplateOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<TemplateOrderDO>()
                .select(TemplateOrderDO::getId)
                .leftJoin(TemplateOrderDeviceDO.class, TemplateOrderDeviceDO::getOrderId, TemplateOrderDO::getId)
                .eq(ObjectUtil.isNotEmpty(deviceId), TemplateOrderDeviceDO::getDeviceId, deviceId);
        return selectJoinCount(mpjLambdaWrapper);
    }

    /**
     * 获取在某段时间内生成的保养工单的总数/已完成数/未完成数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 保养工单统计数据
     */
    default ParkOrderStatisticsRespVO countOrderTotal(LocalDateTime startTime, LocalDateTime endTime){
        ParkOrderStatisticsRespVO template = ParkOrderStatisticsRespVO.of(MaintenanceTypeEnum.TEMPLATE.getCode());
        List<TemplateOrderDO> templateOrderList = selectList(new LambdaQueryWrapperX<TemplateOrderDO>()
                .betweenIfPresent(TemplateOrderDO::getCompleteStartTime, startTime, endTime));
        if (CollUtil.isEmpty(templateOrderList)){
            //没有有效的保养工单
            return template;
        }
        template.setSumTotal(templateOrderList.size());
        List<TemplateOrderDO> processed = templateOrderList.stream().filter(
                    order -> MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue().equals(String.valueOf(order.getStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(processed)){
            template.setProcessedTotal(processed.size());
        }
        List<TemplateOrderDO> pending = templateOrderList.stream().filter(
                        order -> !MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue().equals(String.valueOf(order.getStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(pending)){
            template.setPendingTotal(pending.size());
        }
        return template;
    }


    /**
     *
     * 根据时间统计工单数量(不同状态)
     * */
    List<TemplateAnalysisRespVO> countOrderStatus(@Param("startTime") LocalDateTime startTime, @Param("endTime")LocalDateTime endTime);

    /**
     * 统计每个园区的工单已处理数、未处理数、总数
     * @param reqVO 请求对象(开始时间、结束时间、状态、租户id集合)
     * @return 统计结果
     */
    List<OrderStatisticsResultBO> countStatusTotal(@Param("reqVO") OrderStatisticsQueryBO reqVO);

    /**
     * 导出数据列表
     */
    default List<TemplateOrderDO> selectExportList(TemplateOrderExportReqVO reqVO) {
        MPJLambdaWrapper<TemplateOrderDO> mpjLambdaWrapper = new MPJLambdaWrapper<TemplateOrderDO>()
                .selectAll(TemplateOrderDO.class)
                .leftJoin(TemplateOrderDeviceDO.class, TemplateOrderDeviceDO::getOrderId, TemplateOrderDeviceDO::getId)
                .eq(StrUtil.isNotBlank(reqVO.getDeviceId()), TemplateOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eq(ObjectUtil.isNotNull(reqVO.getStatus()), TemplateOrderDO::getStatus, reqVO.getStatus())
                .like(StrUtil.isNotBlank(reqVO.getOrderCode()), TemplateOrderDO::getOrderCode,reqVO.getOrderCode())
                .like(StrUtil.isNotBlank(reqVO.getName()),TemplateOrderDO::getName,reqVO.getName())
                .eq(ObjectUtil.isNotNull(reqVO.getUserId()),TemplateOrderDO::getUserId,reqVO.getUserId());
        if (reqVO.getCompleteStartTime()!=null&&reqVO.getCompleteStartTime().length>0){
            mpjLambdaWrapper.ge(ObjectUtil.isNotNull(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
            mpjLambdaWrapper.le(ObjectUtil.isNotNull(reqVO.getCompleteStartTime()),TemplateOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[1]);
        }
        return selectJoinList(TemplateOrderDO.class, mpjLambdaWrapper);
    }

    /**
     * 按月份统计保养工单数量
     *
     * @return 月度统计数据
     */
    List<OrderMonthCountRespDTO> countByMonth(@Param("dto") BaseCountDTO countDTO);

    /**
     * 按日统计保养工单数量
     *
     * @return 每日统计数据
     */
    List<OrderDayCountRespDTO> countByDay(@Param("dto") BaseCountDTO countDTO);

    /**
     * 统计某段时间内每天的保养工单总数、已完成数、未完成数
     * @param reqBO 请求参数(包括：开始时间、结束时间、统计标准状态)
     * @return 统计结果
     */
    List<OrderTrendRespDTO> countOrderTrend(@Param("reqBO") RepairOrderCountReqBO reqBO);

    List<DeviceTypeOrderCountRespDTO> countByDeviceType(@Param("dto") BaseCountDTO countDTO);

    /**
     * 统计某月每一天的维保完成率
     * @param reqBO 请求参数(包括：开始时间、结束时间、统计标准状态)
     * @return 统计结果
     */
    List<OrderCompletedRateRespDTO> countRateByDay(@Param("reqBO") RepairOrderCountReqBO reqBO);

    /**
     * 按天统计工单数量
     * @return 每天的工单数量统计
     */
    List<OrderDayCountRespDTO> countByInterval(@Param("dto") BaseCountDTO countDTO);

    /**
     * 统计某段时间内的各设备巡检工单数量
     * @param countDTO
     * @return
     */
    List<RepairDeviceCountDTO> countPatrolOrderDevice(BaseCountDTO countDTO);

}
