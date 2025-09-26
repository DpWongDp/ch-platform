package com.sn.platform.module.maintenance.controller.api.repairorder;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.CountOrderStatusRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderTrendRespDTO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorder.PatrolOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.repairorder.RepairOrderMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.enums.MaintenanceTypeEnum;
import com.sn.platform.module.maintenance.service.orderreport.OrderReportService;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import com.sn.platform.module.maintenance.service.repairorder.bo.RepairOrderCountReqBO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 报修工单 RPC 实现类
 *
 * @author LLD
 * @date 2024/12/2
 */
@RestController
@Validated
public class RepairOrderApiImpl implements RepairOrderApi {

    private final RepairOrderMapper repairOrderMapper;

    private final TemplateOrderMapper templateOrderMapper;

    private final PatrolOrderMapper patrolOrderMapper;

    private final RepairOrderService repairOrderService;

    private final OrderReportService orderReportService;

    public RepairOrderApiImpl(RepairOrderMapper repairOrderMapper,
                              TemplateOrderMapper templateOrderMapper,
                              PatrolOrderMapper patrolOrderMapper,
                              RepairOrderService repairOrderService,
                              OrderReportService orderReportService) {
        this.repairOrderMapper = repairOrderMapper;
        this.templateOrderMapper = templateOrderMapper;
        this.patrolOrderMapper = patrolOrderMapper;
        this.repairOrderService = repairOrderService;
        this.orderReportService = orderReportService;
    }

    @Override
    @TenantIgnore
    public CommonResult<OrderCountDTO> countFinishRate(BaseCountDTO countDTO) {
        return success(repairOrderMapper.countFinishRate(countDTO));
    }

    @Override
    public CommonResult<List<OrderMonthCountRespDTO>> countByMonth(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(repairOrderMapper.countByMonth(countDTO));
    }

    @Override
    public CommonResult<List<OrderDayCountRespDTO>> countByInterval(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(repairOrderMapper.countByInterval(countDTO));
    }

    @Override
    public CommonResult<List<DeviceTypeOrderCountRespDTO>> countByDeviceType(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        //repairOrderMapper.countBySystemCatoryName(countDTO);
        return success(Lists.newArrayList());
    }

    @Override
    public CommonResult<CountOrderStatusRespDTO> countOderStatus(CountOrderStatusReqDTO reqDTO) {
        ParkOrderStatisticsRespVO orderStatisticsRespVO = orderReportService.countOderStatus(reqDTO);
        CountOrderStatusRespDTO result = BeanUtil.toBean(orderStatisticsRespVO, CountOrderStatusRespDTO.class);
        return success(result);
    }

    @Override
    public CommonResult<List<OrderCompletedRateRespDTO>> countRateByDay(CountOrderStatusReqDTO reqDTO) {
        List<OrderCompletedRateRespDTO> resultList = repairOrderService.countRateByDay(reqDTO);
        return success(resultList);
    }

    @Override
    public CommonResult<List<OrderTrendRespDTO>> countRepairOrderTrend(CountOrderStatusReqDTO reqDTO) {
        //数据准备
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils
                .getDateRangeList(reqDTO.getStartTime(), reqDTO.getEndTime(), DateIntervalEnum.DAY);
        List<String> labelList = dateRangeList.stream().map(
                dateRange -> dateRange[0].format(
                        DateTimeFormatter.ofPattern(DateUtils.FORMAT_MONTH_DAY)
                )
        ).toList();
        List<OrderTrendRespDTO> resultList = labelList.stream().map(
                OrderTrendRespDTO::of
        ).toList();

        //根据类型进行查询
        List<OrderTrendRespDTO> trendList = new ArrayList<>();
        if (MaintenanceTypeEnum.REPAIR.getCode().equals(reqDTO.getType())){
            //报修
            RepairOrderCountReqBO reqBO = RepairOrderCountReqBO.builder()
                    .startTime(reqDTO.getStartTime())
                    .endTime(reqDTO.getEndTime())
                    .status(MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue()).build();
            trendList = repairOrderMapper.countOrderTrend(reqBO);
        }else if (MaintenanceTypeEnum.TEMPLATE.getCode().equals(reqDTO.getType())){
            //保养
            RepairOrderCountReqBO reqBO = RepairOrderCountReqBO.builder()
                    .startTime(reqDTO.getStartTime())
                    .endTime(reqDTO.getEndTime())
                    .status(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue()).build();
            trendList = templateOrderMapper.countOrderTrend(reqBO);
        }else if (MaintenanceTypeEnum.PATROL.getCode().equals(reqDTO.getType())){
            //巡检
            RepairOrderCountReqBO reqBO = RepairOrderCountReqBO.builder()
                    .startTime(reqDTO.getStartTime())
                    .endTime(reqDTO.getEndTime())
                    .status(MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue()).build();
            trendList = patrolOrderMapper.countOrderTrend(reqBO);
        }

        //结果集处理
        Map<String, OrderTrendRespDTO> trendMap = trendList.stream()
                .collect(Collectors.toMap(OrderTrendRespDTO::getLabel, Function.identity()));
        //遍历
        resultList.forEach(result -> {
            OrderTrendRespDTO trend = trendMap.get(result.getLabel());
            if (ObjectUtil.isNotNull(trend)) {
                result.setTotal(trend.getTotal());
                result.setPending(trend.getPending());
                result.setProcessed(trend.getProcessed());
            }
        });
        return success(resultList);
    }
}
