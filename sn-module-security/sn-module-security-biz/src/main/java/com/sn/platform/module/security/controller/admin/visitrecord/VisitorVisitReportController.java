package com.sn.platform.module.security.controller.admin.visitrecord;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.HomeVisitRecordDayRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportRespVO;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "IOC运营中心 - 访客报表")
@RestController
@Slf4j
@AllArgsConstructor
@RequestMapping("/security/visitor/report")
public class VisitorVisitReportController {

    private VisitorVisitReportService visitorVisitReportService;

    @GetMapping("/statistics")
    @Operation(summary = "访客预约统计")
    public CommonResult<List<VisitorVisitReportRespVO>> getVisitorStatistics(@Validated VisitorVisitReportReqVO vo) {
        return success(visitorVisitReportService.statisticsVisitor(vo));
    }

    @GetMapping("/appointments/analysis")
    @Operation(summary = "来访事由分布")
    public CommonResult<List<KeyValue<String, BigDecimal>>> analyzeAppointmentsByReasonType(@Validated VisitorVisitReportReqVO vo) {
        return success(visitorVisitReportService.analysisAppointmentByReasonType(vo));
    }

    @GetMapping("/home/statistics")
    @Operation(summary = "首页(驾驶舱)-访客数量统计")
    public CommonResult<HomeVisitRecordDayRespVO> statisticsVisitRecordHome(){
        return success(visitorVisitReportService.statisticsVisitRecordHome());
    }
}