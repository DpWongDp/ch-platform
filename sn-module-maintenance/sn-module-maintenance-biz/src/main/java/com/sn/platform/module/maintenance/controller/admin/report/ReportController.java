package com.sn.platform.module.maintenance.controller.admin.report;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.report.vo.OrderStatisticsRespVO;
import com.sn.platform.module.maintenance.service.report.dto.OrderStatisticsResultDTO;
import com.sn.platform.module.maintenance.service.report.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单报表Controller类
 * @date 2024/10/31
 */
@Tag(name = "驾驶舱-工单报表")
@RestController
@RequestMapping("maintenance/report")
@Validated
public class ReportController {

    @Resource
    private ReportService reportService;

    @GetMapping("/count")
    @Operation(summary = "根据状态获取各租户保养工单总数")
    public CommonResult<OrderStatisticsRespVO> countTemplateTotalByStatus(
            @RequestParam("startTime")  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam("endTime")  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime){
        //响应准备
        OrderStatisticsRespVO result = OrderStatisticsRespVO.builder()
                .statistics(List.of())
                .processedTotal(0)
                .pendingTotal(0)
                .sumTotal(0).build();
        List<OrderStatisticsResultDTO> statusTotal = reportService.getStatusTotal(startTime, endTime);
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

}
