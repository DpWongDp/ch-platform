package com.sn.platform.module.energy.controller.admin.cockpit.homecockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.ElectricityStatisticsVO;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.HomeEnergyStatisticsRespVO;
import com.sn.platform.module.energy.service.cockpit.HomeCockpitReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)能效报表控制器
 * @date 2024/12/26
 */
@Tag(name = "首页(驾驶舱)-报表")
@Validated
@RequestMapping("/energy/cockpit/report/home")
@RestController
public class HomeCockpitReportController {

    @Resource
    private HomeCockpitReportServiceImpl homeCockpitReportService;

    @GetMapping("/statistics/year")
    @Operation(summary = "统计近12个月的能耗信息")
    public CommonResult<List<HomeEnergyStatisticsRespVO>> statisticsYearValue(@RequestParam("energyType") Integer energyType){
        return CommonResult.success(homeCockpitReportService.statisticsYearValue(energyType,
                DateHistogramInterval.MONTH, LocalDateTimeUtils.last12months(), "yyyy-MM"));
    }

    @GetMapping("/statistics/dosage")
    @Operation(summary = "统计能耗用量（水、电）")
    public CommonResult<ElectricityStatisticsVO> statisticsDosage(@RequestParam("energyType") Integer energyType){
        return CommonResult.success(homeCockpitReportService.statisticsDosage(energyType));
    }

}
