package com.sn.platform.module.maintenance.controller.admin.rotaduty;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.service.rotaduty.RotaDutyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -值班人员 -值班日历")
@RestController
@RequestMapping("/maintenance/rota-duty/analysis")
@Validated
public class RotaDutyAnalysisController {

    @Resource
    private RotaDutyService rotaDutyService;

    @GetMapping("/by_month")
    @Operation(summary = "按月统计")
    @Parameter(name = "yearMonth", description = "当前年月", required = true, example = "2022-12")
    public CommonResult getRotaDutyByMonth(@RequestParam("yearMonth") String yearMonth) {

        return success(rotaDutyService.getRotaDutyByMonth(yearMonth));
    }

    @GetMapping("/by_day")
    @Operation(summary = "按天统计")
    @Parameter(name = "date", description = "当前年月日", required = true, example = "2022-12-01 00:00:00")
    public CommonResult getAllRotaDutyByday(@RequestParam("date") String date) {
        return success(rotaDutyService.getAllRotaDutyByday(date));
    }
}
