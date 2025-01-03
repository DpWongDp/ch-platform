package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.maintenance.api.patrolorder.PatrolOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.*;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 运营维保分析BIM接口
 *
 * @author LLD
 * @date 2024/12/2
 */
@Tag(name = "BIM驾驶舱-运营维保分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimMaintenanceController {

    private final RepairOrderApi repairOrderApi;
    private final PatrolOrderApi patrolOrderApi;
    private final TemplateOrderApi templateOrderApi;
    private final ProductCategoryApi productCategoryApi;

    public BimMaintenanceController(
            RepairOrderApi repairOrderApi,
            PatrolOrderApi patrolOrderApi,
            TemplateOrderApi templateOrderApi,
            ProductCategoryApi productCategoryApi) {
        this.repairOrderApi = repairOrderApi;
        this.patrolOrderApi = patrolOrderApi;
        this.templateOrderApi = templateOrderApi;
        this.productCategoryApi = productCategoryApi;
    }

    @GetMapping("/repairAnalysis/countFinishRate")
    @Operation(summary = "维修任务量统计", description = "获取维修任务总数，完成数以及完成率")
    @PermitAll
    public String repairCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = repairOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String, Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }

    @GetMapping("/inspectionAnalysis/countFinishRate")
    @Operation(summary = "巡检任务量统计", description = "获取巡检任务总数，完成数以及完成率")
    @PermitAll
    public String inspectionCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = patrolOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String, Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }

    @GetMapping("/maintenanceAnalysis/countFinishRate")
    @Operation(summary = "保养任务量统计", description = "获取保养任务总数，完成数以及完成率")
    @PermitAll
    public String maintenanceCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = templateOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String, Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }

    @GetMapping("/repairAnalysis/countByDeviceType")
    @Operation(summary = "总维修系统排名", description = "获取各系统根据数量进行的排名情况")
    @PermitAll
    public String repairCountByDeviceType(BaseCountDTO countDTO) {
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        List<String> xAxisList = Lists.newArrayList();
        xAxis.setType("category");
        List<BigDecimal> data = Lists.newArrayList();
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        xAxisList.add("门禁系统");
        xAxisList.add("视频安防监控系统");
        xAxisList.add("火灾报警系统");
        xAxisList.add("停车场管理系统");
        xAxisList.add("巡更");
        xAxisList.add("电梯检测");
        xAxisList.add("一卡通");
        xAxisList.add("建筑设备监控系统");
        xAxisList.add("智能照明");
        xAxisList.add("泛光照明");
        xAxisList.add("公共应急广播系统");
        data.add(BigDecimal.valueOf(9));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(2));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);

        xAxis.setData(xAxisList);
        series.setData(data);
        seriesList.add(series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);
        return JSONUtil.toJsonStr(echarts);
    }

    @PostMapping("/repairAnalysis/countByMonth")
    @Operation(summary = "总维修工单统计", description = "统计每年中每个月的维修工单数")
    @PermitAll
    public String repairCountByMonth(BaseCountDTO countDTO) {
        List<OrderMonthCountRespDTO> resultList = repairOrderApi.countByMonth(countDTO).getCheckedData();

        List<Map<String, Object>> result = resultList.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getMonth());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createMonth(result));
    }

    @PostMapping("/repairAnalysis/countByDay")
    @Operation(summary = "本月维修工单统计", description = "统计某月每一天的维修工单数，并且可用区域编码筛选区域统计")
    public String repairCountByDay(BaseCountDTO countDTO) {
        // 1. 调用服务获取统计数据
        List<OrderDayCountRespDTO> resultList = repairOrderApi.countByDay(countDTO).getCheckedData();
        List<Map<String, Object>> chartData = resultList.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getDay());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createDay(
                JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class),
                chartData));

    }

    @PostMapping("/maintenanceAnalysis/countByMonth")
    @Operation(summary = "每月保养量统计", description = "根据时间统计每月保养量")
    public String maintenanceCountByMonth(BaseCountDTO countDTO) {
        List<OrderMonthCountRespDTO> countData = templateOrderApi.countByMonth(countDTO).getCheckedData();

        List<Map<String, Object>> result = countData.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getMonth());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createMonth(result));
    }

    @PostMapping("/inspectionAnalysis/countByMonth")
    @Operation(summary = "每月巡检任务量统计", description = "根据时间统计每月巡检任务量")
    @PermitAll
    public String inspectionCountByMonth(BaseCountDTO countDTO) {

        List<OrderMonthCountRespDTO> countData = patrolOrderApi.countByMonth(countDTO).getCheckedData();

        List<Map<String, Object>> result = countData.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getMonth());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createMonth(result));
    }

    @PostMapping("/inspectionAnalysis/countByDay")
    @Operation(summary = "本月巡检任务统计", description = "根据时间统计本月每天巡检任务量")
    @PermitAll
    public String inspectionCountByDay(BaseCountDTO countDTO) {
        List<OrderDayCountRespDTO> patrolOrderByDay = patrolOrderApi.countByDay(countDTO).getCheckedData();

        List<Map<String, Object>> chartData = patrolOrderByDay.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getDay());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createDay(
                JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class),
                chartData));
    }


    @PostMapping("/maintenanceAnalysis/countByDay")
    @Operation(summary = "本月保养量统计", description = "根据时间统计某月保养任务")
    @PermitAll
    public String maintenanceCountByDay(BaseCountDTO countDTO) {
        List<OrderDayCountRespDTO> patrolOrderByDay = templateOrderApi.countByDay(countDTO).getCheckedData();

        List<Map<String, Object>> chartData = patrolOrderByDay.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("total", item.getCount());
                    map.put("data", item.getDay());
                    return map;
                })
                .collect(Collectors.toList());

        return JSONUtil.toJsonStr(EchartsUtils.createDay(
                JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class),
                chartData));
    }

    @PostMapping("/maintenanceAnalysis/countByHxMonth")
    @Operation(summary = "保养工单同比（年）", description = "根据时间统计保养工单的同比情况")
    @PermitAll
    public String maintenanceCountByHxMonth(BaseCountDTO countDTO) {
        // 1. 获取当年数据
        List<OrderMonthCountRespDTO> currentYearData = templateOrderApi.countByMonth(countDTO).getCheckedData();

        // 2. 获取上年数据
        LocalDateTime currentStartTime = LocalDateTime.parse(countDTO.getStartTime(),
                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        LocalDateTime currentEndTime = LocalDateTime.parse(countDTO.getEndTime(),
                DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));

        // 计算上年的开始和结束时间
        LocalDateTime lastYearStart = currentStartTime.minusYears(1);
        LocalDateTime lastYearEnd = currentEndTime.minusYears(1);

        BaseCountDTO lastYearDTO = new BaseCountDTO();
        lastYearDTO.setStartTime(lastYearStart.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        lastYearDTO.setEndTime(lastYearEnd.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        lastYearDTO.setDeviceLocationCode(countDTO.getDeviceLocationCode());

        List<OrderMonthCountRespDTO> lastYearData = templateOrderApi.countByMonth(lastYearDTO).getCheckedData();

        // 3. 构建参数
        Map<String, Object> params = new HashMap<>();
        params.put("last", lastYearStart.getYear());
        params.put("current", currentStartTime.getYear());

        // 4. 构建数据列表
        List<Map<String, Object>> list = new ArrayList<>();

        // 处理上年数据
        for (OrderMonthCountRespDTO lastYear : lastYearData) {
            Map<String, Object> data = new HashMap<>();
            data.put("year", lastYearStart.getYear());
            data.put("month", lastYear.getMonth());
            data.put("value", lastYear.getCount());
            list.add(data);
        }

        // 处理当年数据
        for (OrderMonthCountRespDTO currentYear : currentYearData) {
            Map<String, Object> data = new HashMap<>();
            data.put("year", currentStartTime.getYear());
            data.put("month", currentYear.getMonth());
            data.put("value", currentYear.getCount());
            list.add(data);
        }

        return JSONUtil.toJsonStr(EchartsUtils.createHxMonth(params, list));
}

    @PostMapping("/inspectionAnalysis/countByHxDay")
    @Operation(summary = "本月巡检任务环比", description = "根据时间统计巡检任务环比")
    @PermitAll
    public String inspectionCountByHxDay(BaseCountDTO countDTO) {
        // 1. 获取当月数据
        List<OrderDayCountRespDTO> currentMonthData = patrolOrderApi.countByDay(countDTO).getCheckedData();

        // 2. 获取上月数据
        LocalDateTime currentStartTime = LocalDateTime.parse(countDTO.getStartTime(), DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        LocalDateTime currentEndTime = LocalDateTime.parse(countDTO.getEndTime(), DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));

        // 计算上月的开始和结束时间
        LocalDateTime lastMonthStart = currentStartTime.minusMonths(1);
        LocalDateTime lastMonthEnd = currentEndTime.minusMonths(1);

        BaseCountDTO lastMonthDTO = new BaseCountDTO();
        lastMonthDTO.setStartTime(lastMonthStart.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        lastMonthDTO.setEndTime(lastMonthEnd.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        lastMonthDTO.setDeviceLocationCode(countDTO.getDeviceLocationCode());

        List<OrderDayCountRespDTO> lastMonthData = patrolOrderApi.countByDay(lastMonthDTO).getCheckedData();

        // 3. 计算环比数据
        Map<String, Integer> lastMonthMap = lastMonthData.stream()
                .collect(Collectors.toMap(
                        item -> String.format("%02d", item.getDay()),
                        OrderDayCountRespDTO::getCount,
                        (a, b) -> a));

        // 4. 确保当月每天都有数据
        List<Map<String, Object>> result = new ArrayList<>();
        YearMonth currentMonth = YearMonth.from(currentStartTime);
        int daysInMonth = currentMonth.lengthOfMonth();

        for (int day = 1; day <= daysInMonth; day++) {
            Map<String, Object> dayData = new HashMap<>();
            String dayStr = String.format("%02d", day);

            // 获取当月数据
            int currentCount = currentMonthData.stream()
                    .filter(item -> String.format("%02d", item.getDay()).equals(dayStr))
                    .findFirst()
                    .map(OrderDayCountRespDTO::getCount)
                    .orElse(0);

            // 获取上月同期数据
            int lastCount = lastMonthMap.getOrDefault(dayStr, 0);

            // 计算环比变化率
            double rate;
            if (lastCount == 0) {
                rate = currentCount > 0 ? currentCount * 100.0 : 0.0;
            } else {
                rate = (currentCount - lastCount) * 100.0 / lastCount;
            }

            // 保留两位小数
            BigDecimal bd = new BigDecimal(rate).setScale(2, RoundingMode.HALF_UP);
            rate = bd.doubleValue();

            dayData.put("total", rate);
            dayData.put("data", day);
            result.add(dayData);
        }

        return JSONUtil.toJsonStr(EchartsUtils.createDayChainRatio(
                JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class),
                result));
    }
}
