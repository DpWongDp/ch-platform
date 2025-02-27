package com.sn.platform.module.energy.controller.admin.cockpit.homecockpit;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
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
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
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

    @GetMapping("/statistics/{histogram}")
    @Operation(summary = "统计近12个月的能耗信息")
    public CommonResult<List<HomeEnergyStatisticsRespVO>> statisticsValue(@RequestParam("energyType") Integer energyType,
                                                                              @PathVariable("histogram") String histogram) {
        List<HomeEnergyStatisticsRespVO> value = homeCockpitReportService.statisticsValue(
                energyType, getDateHistogramInterval(histogram), getDateTimes(histogram), getFormatPattern(histogram));
        return CommonResult.success(value);
    }

    @GetMapping("/statistics/dosage")
    @Operation(summary = "统计能耗用量（水、电）")
    public CommonResult<ElectricityStatisticsVO> statisticsDosage(@RequestParam("energyType") Integer energyType) {
        return CommonResult.success(homeCockpitReportService.statisticsDosage(energyType));
    }


    private static String getFormatPattern(String histogram) {
        return switch (histogram) {
            case "year" -> "yyyy-MM";
            case "month" -> "yyyy-MM-dd";
            case "day" -> "yyyy-MM-dd hh";
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private static LocalDateTime[] getDateTimes(String histogram) {
        return switch (histogram) {
            case "year" -> LocalDateTimeUtils.currentYear(LocalDateTime.now());
            case "month" -> LocalDateTimeUtils.currentMonth(LocalDateTime.now());
            case "day" -> LocalDateTimeUtils.today();
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private static DateHistogramInterval getDateHistogramInterval(String histogram) {
        return switch (histogram) {
            case "year" -> DateHistogramInterval.MONTH;
            case "month" -> DateHistogramInterval.DAY;
            case "day" -> DateHistogramInterval.HOUR;
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }
}
