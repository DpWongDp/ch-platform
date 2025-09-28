package com.sn.platform.module.maintenance.dal.mysql.repairorder;

import cn.hutool.core.collection.CollUtil;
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
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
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
 * 保修工单管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RepairOrderMapper extends BaseMapperX<RepairOrderDO> {

    /**
     * 维修任务量统计
     * @param countDTO 请求参数
     * @return 统计结果
     */
    OrderCountDTO countFinishRate(@Param("dto") BaseCountDTO countDTO);

    List<RepairOrderDO> selectOrderNeedRemind();

    default PageResult<RepairOrderDO> selectPage(RepairOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RepairOrderDO>()
                .likeIfPresent(RepairOrderDO::getCaseNo, reqVO.getCaseNo())
                .eqIfPresent(RepairOrderDO::getRepairType, reqVO.getRepairType())
                .eqIfPresent(RepairOrderDO::getRepairUserId, reqVO.getRepairUserId())
                .betweenIfPresent(RepairOrderDO::getRepairTime, reqVO.getRepairTime())
                .eqIfPresent(RepairOrderDO::getRepairUserPhone, reqVO.getRepairUserPhone())
                .eqIfPresent(RepairOrderDO::getRepairDeviceId, reqVO.getRepairDeviceId())
                .eqIfPresent(RepairOrderDO::getRepairTitle, reqVO.getRepairTitle())
                .eqIfPresent(RepairOrderDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(RepairOrderDO::getRepairImages, reqVO.getRepairImages())
                .eqIfPresent(RepairOrderDO::getOrderSource, reqVO.getOrderSource())
                .eqIfPresent(RepairOrderDO::getRepairPersonnel, reqVO.getRepairPersonnel())
                .betweenIfPresent(RepairOrderDO::getFinishedTime, reqVO.getFinishedTime())
                .eqIfPresent(RepairOrderDO::getAddress, reqVO.getAddress())
                .eqIfPresent(RepairOrderDO::getDeviceLocationId, reqVO.getDeviceLocationId())
                .eqIfPresent(RepairOrderDO::getReworkingReason, reqVO.getReworkingReason())
                .eqIfPresent(RepairOrderDO::getRepairDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(RepairOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RepairOrderDO::getId));
    }

    default List<RepairOrderDO> selectList(RepairOrderExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RepairOrderDO>()
                .likeIfPresent(RepairOrderDO::getCaseNo, reqVO.getCaseNo())
                .eqIfPresent(RepairOrderDO::getRepairType, reqVO.getRepairType())
                .eqIfPresent(RepairOrderDO::getRepairUserId, reqVO.getRepairUserId())
                .betweenIfPresent(RepairOrderDO::getRepairTime, reqVO.getRepairTime())
                .eqIfPresent(RepairOrderDO::getRepairUserPhone, reqVO.getRepairUserPhone())
                .eqIfPresent(RepairOrderDO::getRepairDeviceId, reqVO.getRepairDeviceId())
                .eqIfPresent(RepairOrderDO::getRepairTitle, reqVO.getRepairTitle())
                .eqIfPresent(RepairOrderDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(RepairOrderDO::getRepairImages, reqVO.getRepairImages())
                .eqIfPresent(RepairOrderDO::getOrderSource, reqVO.getOrderSource())
                .eqIfPresent(RepairOrderDO::getRepairPersonnel, reqVO.getRepairPersonnel())
                .betweenIfPresent(RepairOrderDO::getFinishedTime, reqVO.getFinishedTime())
                .eqIfPresent(RepairOrderDO::getAddress, reqVO.getAddress())
                .eqIfPresent(RepairOrderDO::getDeviceLocationId, reqVO.getDeviceLocationId())
                .eqIfPresent(RepairOrderDO::getReworkingReason, reqVO.getReworkingReason())
                .eqIfPresent(RepairOrderDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(RepairOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RepairOrderDO::getId));
    }

    /**
     * 获取在某段时间内生成的报修工单的总数/已完成数/未完成数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 报修工单统计数据
     */
    default ParkOrderStatisticsRespVO countOrderTotal(LocalDateTime startTime, LocalDateTime endTime){
        ParkOrderStatisticsRespVO repair = ParkOrderStatisticsRespVO.of(MaintenanceTypeEnum.REPAIR.getCode());
        List<RepairOrderDO> repairOrderList = selectList(new LambdaQueryWrapperX<RepairOrderDO>()
                .betweenIfPresent(RepairOrderDO::getRepairTime, startTime, endTime));
        if (CollUtil.isEmpty(repairOrderList)){
            //没有有效的巡检工单
            return repair;
        }
        repair.setSumTotal(repairOrderList.size());
        List<RepairOrderDO> processed = repairOrderList.stream().filter(
                        order -> MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue().equals(String.valueOf(order.getOrderStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(processed)){
            repair.setProcessedTotal(processed.size());
        }
        List<RepairOrderDO> pending = repairOrderList.stream().filter(
                        order -> !MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue().equals(String.valueOf(order.getOrderStatus()))
                )
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(pending)){
            repair.setPendingTotal(pending.size());
        }
        return repair;
    }


    int countDeviceByTime(@Param("startTime") String startTime, @Param("endTime") String endTime,@Param("type") String type);

    /**
     * 统计每个园区的工单已处理数、未处理数、总数
     * @param reqVO 请求对象(开始时间、结束时间、状态、租户id集合)
     * @return 统计结果
     */
    List<OrderStatisticsResultBO> countStatusTotal(@Param("reqVO") OrderStatisticsQueryBO reqVO);

    /**
     * 按月份统计维修工单数量
     *
     * @return 月度统计数据
     */
    List<OrderMonthCountRespDTO> countByMonth(@Param("dto") BaseCountDTO countDTO);


    /**
     * 按天统计工单数量
     * @return 每天的工单数量统计
     */
    List<OrderDayCountRespDTO> countByInterval(@Param("dto") BaseCountDTO countDTO);

    List<DeviceTypeOrderCountRespDTO> countBySystemCatoryName(@Param("dto") BaseCountDTO countDTO);

    /**
     * 统计某月每一天的维修完成率
     * @param reqBO 请求参数(包括：开始时间、结束时间、统计标准状态)
     * @return 统计结果
     */
    List<OrderCompletedRateRespDTO> countRateByDay(@Param("reqBO") RepairOrderCountReqBO reqBO);

    /**
     * 统计某段时间内每天的报修工单总数、已完成数、未完成数
     * @param reqBO 请求参数(包括：开始时间、结束时间、统计标准状态)
     * @return 统计结果
     */
    List<OrderTrendRespDTO> countOrderTrend(@Param("reqBO") RepairOrderCountReqBO reqBO);

    /**
     * 统计某段时间内的各设备报修工单数量
     * @return 统计结果
     */
    List<RepairDeviceCountDTO> countRepairDevice(BaseCountDTO countDTO);


}
