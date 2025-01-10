package com.sn.platform.module.maintenance.service.orderreport.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.number.NumberUtils;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.OrderStatisticsReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.ParkOrderTrendReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.HomeRepairDayCountRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderTrendRespVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.enums.MaintenanceTypeEnum;
import com.sn.platform.module.maintenance.service.orderreport.OrderReportService;
import com.sn.platform.module.maintenance.service.orderreport.bo.OrderStatisticsQueryBO;
import com.sn.platform.module.maintenance.service.orderreport.bo.OrderStatisticsResultBO;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.TENANT_NOT_EXISTS;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表 Service 实现类
 * @date 2024/10/31
 */
@Service
@Validated
@Slf4j
public class OrderReportServiceImpl implements OrderReportService {

    @Resource
    private TenantApi tenantApi;

    @Resource
    private TemplateOrderMapper templateOrderMapper;

    @Resource
    private PatrolOrderMapper patrolOrderMapper;

    @Resource
    private RepairOrderMapper repairOrderMapper;

    @Override
    public List<OrderStatisticsResultBO> getStatusTotal(OrderStatisticsReqVO reqVO) {
        //1、查询园区租户列表
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            throw exception(TENANT_NOT_EXISTS);
        }
        List<TenantSimpleRespDTO> tenantList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(tenantList)){
            throw exception(TENANT_NOT_EXISTS);
        }
        //2、查询园区工单统计结果
        List<Long> tenantIdList = tenantList.stream()
                .map(TenantSimpleRespDTO::getId)
                .collect(Collectors.toList());
        //3、忽略租户
        TenantContextHolder.setIgnore(true);
        //4、执行查询
        OrderStatisticsQueryBO queryVO = OrderStatisticsQueryBO.builder()
                .startTime(reqVO.getStartTime())
                .endTime(reqVO.getEndTime())
                .status(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue())
                .tenantIdList(tenantIdList).build();
        //根据类型处理查询
        List<OrderStatisticsResultBO> statisticsList = null;
        if (MaintenanceTypeEnum.TEMPLATE.getCode().equals(reqVO.getType())){
            //保养
            queryVO.setStatus(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue());
            statisticsList = templateOrderMapper.countStatusTotal(queryVO);
        }else if(MaintenanceTypeEnum.PATROL.getCode().equals(reqVO.getType())){
            //巡检
            queryVO.setStatus(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue());
            statisticsList = patrolOrderMapper.countStatusTotal(queryVO);
        }else if (MaintenanceTypeEnum.REPAIR.getCode().equals(reqVO.getType())){
            //报修
            queryVO.setStatus(MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue());
            statisticsList = repairOrderMapper.countStatusTotal(queryVO);
        }
        //5、结果处理
        //5.1 默认返回(数据均为0)
        List<OrderStatisticsResultBO> templateList = tenantList.stream().map(
                tenant -> OrderStatisticsResultBO.builder()
                        .tenantId(tenant.getId())
                        .tenantName(tenant.getName())
                        .processed(0)
                        .pending(0)
                        .summation(0).build()
        ).collect(Collectors.toList());
        if (CollUtil.isEmpty(statisticsList)){
            //所有租户都没数据
            return templateList;
        }
        //5.2 统计数据填充
        Map<Long, OrderStatisticsResultBO> statisticsMap = statisticsList.stream()
                .collect(Collectors.toMap(OrderStatisticsResultBO::getTenantId, vo -> vo));
        templateList.forEach(
                template -> {
                    OrderStatisticsResultBO match = statisticsMap.get(template.getTenantId());
                    if (ObjectUtil.isNotNull(match)){
                        template.setProcessed(match.getProcessed());
                        template.setPending(match.getPending());
                        template.setSummation(match.getSummation());
                    }
                }
        );
        return templateList;
    }

    @Override
    public List<ParkOrderStatisticsRespVO> getAllTypeTotal(LocalDateTime startTime, LocalDateTime endTime) {
        List<ParkOrderStatisticsRespVO> resultList = new ArrayList<>();
        if (ObjectUtil.isNull(startTime) || ObjectUtil.isNull(endTime) || startTime.isAfter(endTime)){
            log.error("[园区侧设备驾驶舱]-获取工单统计数失败！入参不合法！统计起始时间:[{}],统计结束时间:[{}]",startTime,endTime);
            return resultList;
        }
        ParkOrderStatisticsRespVO templateStatistics = templateOrderMapper.countOrderTotal(startTime, endTime);
        resultList.add(templateStatistics);
        ParkOrderStatisticsRespVO patrolStatistics = patrolOrderMapper.countOrderTotal(startTime, endTime);
        resultList.add(patrolStatistics);
        ParkOrderStatisticsRespVO repairStatistics = repairOrderMapper.countOrderTotal(startTime, endTime);
        resultList.add(repairStatistics);
        return resultList;
    }

    @Override
    public List<ParkOrderTrendRespVO> getOrderTrend(ParkOrderTrendReqVO reqVO) {
        List<ParkOrderTrendRespVO> resultList = new ArrayList<>();
        DateIntervalEnum interval = DateIntervalEnum.valueOf(reqVO.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                reqVO.getStartTime(),
                reqVO.getEndTime(),
                interval
        );
        //根据类型匹配
        if (MaintenanceTypeEnum.TEMPLATE.getCode().equals(reqVO.getType())){
            //保养工单统计
            return dateRangeList.stream()
                    .map(dateTimes -> {
                        String dimension = dateTimes[0].format(
                                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                        );
                        Integer count = templateOrderMapper.selectCount(
                                new LambdaQueryWrapperX<TemplateOrderDO>()
                                        .between(TemplateOrderDO::getCompleteStartTime, dateTimes[0], dateTimes[1])
                        ).intValue();
                        return ParkOrderTrendRespVO.builder()
                                .dimension(dimension)
                                .value(count).build();
                    })
                    .toList();
        }
        if (MaintenanceTypeEnum.PATROL.getCode().equals(reqVO.getType())){
            //巡检工单统计
            return dateRangeList.stream()
                    .map(dateTimes -> {
                        String dimension = dateTimes[0].format(
                                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                        );
                        Integer count = patrolOrderMapper.selectCount(
                                new LambdaQueryWrapperX<PatrolOrderDO>()
                                        .between(PatrolOrderDO::getCompleteStartTime, dateTimes[0], dateTimes[1])
                        ).intValue();
                        return ParkOrderTrendRespVO.builder()
                                .dimension(dimension)
                                .value(count).build();
                    })
                    .toList();
        }
        if (MaintenanceTypeEnum.REPAIR.getCode().equals(reqVO.getType())){
            //报修工单统计
            return dateRangeList.stream()
                    .map(dateTimes -> {
                        String dimension = dateTimes[0].format(
                                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
                        );
                        Integer count = repairOrderMapper.selectCount(
                                new LambdaQueryWrapperX<RepairOrderDO>()
                                        .between(RepairOrderDO::getRepairTime, dateTimes[0], dateTimes[1])
                        ).intValue();
                        return ParkOrderTrendRespVO.builder()
                                .dimension(dimension)
                                .value(count).build();
                    })
                    .toList();
        }
        return resultList;
    }

    @Override
    public HomeRepairDayCountRespVO countRepairOrderHome() {
        HomeRepairDayCountRespVO result = HomeRepairDayCountRespVO.of();
        //今日报修工单数
        LocalDateTime[] today = LocalDateTimeUtils.today();
        Long todayCount = repairOrderMapper.selectCount(new LambdaQueryWrapperX<RepairOrderDO>()
                .betweenIfPresent(RepairOrderDO::getRepairTime, today[0], today[1]));
        result.setTotalToday(todayCount);
        //昨日报修工单数
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        Long yesterdayCount = repairOrderMapper.selectCount(new LambdaQueryWrapperX<RepairOrderDO>()
                .betweenIfPresent(RepairOrderDO::getRepairTime, yesterday[0], yesterday[1]));
        result.setTotalYesterday(yesterdayCount);
        //环比
        BigDecimal ringRate = NumberUtils.getRingRate(
                BigDecimal.valueOf(todayCount),
                BigDecimal.valueOf(yesterdayCount)
        );
        result.setRingRateToday(ringRate);
        return result;
    }

    @Override
    public ParkOrderStatisticsRespVO countOderStatus(CountOrderStatusReqDTO reqDTO) {
        //设置租户信息
        if (ObjectUtil.isNotNull(reqDTO.getTenantId())){
            TenantContextHolder.setTenantId(reqDTO.getTenantId());
            TenantContextHolder.setIgnore(false);
        }else{
            TenantContextHolder.setIgnore(true);
        }
        //根据工单类型执行对应查询
        if (MaintenanceTypeEnum.TEMPLATE.getCode().equals(reqDTO.getType())){
            //保养工单统计
            return templateOrderMapper.countOrderTotal(reqDTO.getStartTime(), reqDTO.getEndTime());
        }
        if (MaintenanceTypeEnum.PATROL.getCode().equals(reqDTO.getType())){
            //巡检工单统计
            return patrolOrderMapper.countOrderTotal(reqDTO.getStartTime(), reqDTO.getEndTime());
        }
        if (MaintenanceTypeEnum.REPAIR.getCode().equals(reqDTO.getType())){
            //报修工单统计
            return repairOrderMapper.countOrderTotal(reqDTO.getStartTime(), reqDTO.getEndTime());
        }
        return null;
    }
}
