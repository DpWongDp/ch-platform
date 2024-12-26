package com.sn.platform.module.maintenance.controller.admin.orderreport;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.OrderStatisticsReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.req.ParkOrderTrendReqVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.HomeRepairDayCountRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.OrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderStatisticsRespVO;
import com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp.ParkOrderTrendRespVO;
import com.sn.platform.module.maintenance.service.orderreport.OrderReportService;
import com.sn.platform.module.maintenance.service.orderreport.dto.OrderStatisticsResultDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表Controller类
 * @date 2024/10/31
 */
@Tag(name = "驾驶舱-工单报表")
@RestController
@RequestMapping("maintenance/order/report")
@Validated
public class OrderReportController {

    @Resource
    private OrderReportService reportService;

    @GetMapping("/count")
    @Operation(summary = "【集团侧驾驶舱】-获取各租户保养/巡检/报修工单总数/已完成数/未完成数")
    public CommonResult<OrderStatisticsRespVO> countTotalByStatus(@Valid OrderStatisticsReqVO reqVO){
        //响应准备
        OrderStatisticsRespVO result = OrderStatisticsRespVO.builder()
                .statistics(List.of())
                .processedTotal(0)
                .pendingTotal(0)
                .sumTotal(0).build();
        List<OrderStatisticsResultDTO> statusTotal = reportService.getStatusTotal(reqVO);
        if (CollUtil.isEmpty(statusTotal)){
            return success(result);
        }
        int processedTotal = statusTotal.stream().mapToInt(OrderStatisticsResultDTO::getProcessed).sum();
        int pendingTotal = statusTotal.stream().mapToInt(OrderStatisticsResultDTO::getPending).sum();
        int sumTotal = statusTotal.stream().mapToInt(OrderStatisticsResultDTO::getSummation).sum();
        result.setStatistics(statusTotal);
        result.setProcessedTotal(processedTotal);
        result.setPendingTotal(pendingTotal);
        result.setSumTotal(sumTotal);
        return success(result);
    }

    @GetMapping("/count/park")
    @Operation(summary = "【园区侧驾驶舱】-获取保养/巡检/报修工单总数/已完成数/未完成数")
    public CommonResult<List<ParkOrderStatisticsRespVO>> countParkTypeTotal(@Valid OrderStatisticsReqVO reqVO){
        if (ObjectUtil.isNull(reqVO)){
            throw exception("[园区侧驾驶舱]-获取保养/巡检/报修工单总数/已完成数/未完成数,非法入参:[{}]",reqVO);
        }
        return success(reportService.getAllTypeTotal(reqVO.getStartTime(),reqVO.getEndTime()));
    }

    @GetMapping("/trend/park")
    @Operation(summary = "【园区侧驾驶舱】-获取维保工单统计趋势")
    public CommonResult<List<ParkOrderTrendRespVO>> getParkOrderTrend(@Valid ParkOrderTrendReqVO reqVO){
        if (ObjectUtil.isNull(reqVO)){
            throw exception("[园区侧驾驶舱]-获取维保工单统计趋势失败！非法入参:[{}]",reqVO);
        }
        return success(reportService.getOrderTrend(reqVO));
    }

    @GetMapping("/home/repair")
    @Operation(summary = "首页(驾驶舱)-报事报修统计")
    public CommonResult<HomeRepairDayCountRespVO> countRepairOrderHome(){
        return success(reportService.countRepairOrderHome());
    }

}
