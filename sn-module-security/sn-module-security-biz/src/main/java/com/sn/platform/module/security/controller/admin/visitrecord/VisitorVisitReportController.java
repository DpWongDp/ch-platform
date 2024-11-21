package com.sn.platform.module.security.controller.admin.visitrecord;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportRespVO;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping("/statistics")
    @Operation(summary = "根据租户和时间维度统计预约人数和到访人数")
    public CommonResult<List<VisitorVisitReportRespVO>> getVisitorStatistics(@RequestBody @Validated VisitorVisitReportReqVO vo) {
        return success(visitorVisitReportService.statisticsVisitor(vo));
    }

    @PostMapping("/appointments/analysis")
    @Operation(summary = "根据租户和时间维度分析预约原因类型")
    public CommonResult<List<KeyValue<String, BigDecimal>>> analyzeAppointmentsByReasonType(@RequestBody @Validated VisitorVisitReportReqVO vo) {
        return success(visitorVisitReportService.analysisAppointmentByReasonType(vo));
    }
}