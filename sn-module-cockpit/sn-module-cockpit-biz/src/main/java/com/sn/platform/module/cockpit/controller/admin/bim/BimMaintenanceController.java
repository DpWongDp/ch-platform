package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.copier.Copier;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BaseCountReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.MaintenanceReqVO;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.patrolorder.PatrolOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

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

    @PostMapping("/repairAnalysis/countFinishRate")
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

    @PostMapping("/inspectionAnalysis/countFinishRate")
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

    @PostMapping("/maintenanceAnalysis/countFinishRate")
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

    @PostMapping("/repairAnalysis/countByDeviceType")
    @Operation(summary = "总维修系统排名", description = "获取各系统根据数量进行的排名情况")
    @PermitAll
    public String repairCountByDeviceType(BaseCountReqVO countVO) {
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }

        // 获取所有系统类型
        List<ProductCategoryRespDTO> productCategories = productCategoryApi.getTree("0").getCheckedData();

        // 对系统名称进行去重处理，保持原有顺序
        List<String> topSystemName = productCategories.stream()
                .map(ProductCategoryRespDTO::getCategoryName)
                .distinct()  // 去重
                .collect(Collectors.toList());

        countDTO.setSystemCategoryName(topSystemName);

        // 设置时间范围
        if (ObjectUtil.isNotNull(countVO.getInterval())) {
            LocalDateTime[] timeRange = switch (countVO.getInterval()) {
                case 0 -> LocalDateTimeUtils.today();
                case 1 -> LocalDateTimeUtils.thisMonth();
                case 2 -> LocalDateTimeUtils.thisYear();
                default -> null;
            };
            if (ObjectUtil.isNotNull(timeRange)) {
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    countVO.setStartTime(formatter.format(timeRange[0]));
                    countVO.setEndTime(formatter.format(timeRange[1]));
                } catch (Exception ignored) {
                    // ignored exception
                }
            }
        }

        // 1. 获取设备类型统计数据
        List<DeviceTypeOrderCountRespDTO> deviceTypeCounts = repairOrderApi.countByDeviceType(countDTO).getCheckedData();

        // 2. 将数据库返回的结果转换为Map，便于查找
        Map<String, Integer> countMap = deviceTypeCounts.stream()
                .filter(item -> StrUtil.isNotBlank(item.getDeviceTypeName()))
                .collect(Collectors.toMap(
                        DeviceTypeOrderCountRespDTO::getDeviceTypeName,
                        item -> Optional.ofNullable(item.getCount()).orElse(0),
                        (existing, replacement) -> existing
                ));

        // 3. 构建图表数据
        Echarts echarts = new Echarts();

        // 4. 设置X轴 - 使用去重后的topSystemName
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        xAxis.setData(topSystemName);

        // 5. 设置Y轴
        YAxis yAxis = new YAxis();
        yAxis.setType("value");

        // 6. 根据去重后的topSystemName构建数据
        List<Integer> data = topSystemName.stream()
                .map(systemName -> countMap.getOrDefault(systemName, 0))
                .collect(Collectors.toList());

        // 7. 设置数据系列
        List<Series> seriesList = new ArrayList<>();
        Series series = new Series();
        series.setType("bar");
        series.setData(data);
        seriesList.add(series);

        // 8. 组装图表
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);

        return JSONUtil.toJsonStr(echarts);
    }



    @PostMapping("/repairAnalysis/countByMonth")
    @Operation(summary = "总维修工单统计", description = "统计每年中每个月的维修工单数")
    @PermitAll
    public String repairCountByMonth(BaseCountReqVO countVO) {

        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }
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
    @Operation(summary = "维修工单统计", description = "按维度统计维修工单数，并且可用区域编码筛选区域统计")
    @PermitAll
    public String repairCountByDay(BaseCountReqVO countVO) {
        //1、入参校验
        if (ObjectUtil.isNull(countVO) || ObjectUtil.isNull(countVO.getInterval())){
            throw exception("维修工单统计-非法入参！");
        }
        //2、租户处理
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }
        //3、日期处理及返回集合数据预处理
        LocalDateTime startTime;
        LocalDateTime endTime;
        List<OrderDayCountRespDTO> resultList;
        if (DateIntervalEnum.HOUR.getInterval().equals(countVO.getInterval())) {
            //当天，按小时
            LocalDateTime[] today = LocalDateTimeUtils.today();
            startTime = today[0];
            endTime = today[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, countVO.getInterval());
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern("HH"));
                return OrderDayCountRespDTO.of(itemFormat, 0);
            }).toList();
        }else if (DateIntervalEnum.DAY.getInterval().equals(countVO.getInterval())) {
            //本月，按天
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            startTime = month[0];
            endTime = month[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, countVO.getInterval());
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern("dd"));
                return OrderDayCountRespDTO.of(itemFormat, 0);
            }).toList();
        }else if (DateIntervalEnum.MONTH.getInterval().equals(countVO.getInterval())) {
            //本年，按月
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            startTime = year[0];
            endTime = year[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, countVO.getInterval());
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern("MM"));
                return OrderDayCountRespDTO.of(itemFormat, 0);
            }).toList();
        }else {
            throw exception("维修工单统计-统计维度不合法！");
        }

        //4、查询入参处理
        countDTO.setStartTime(startTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setEndTime(endTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setInterval(countVO.getInterval());
        //5、执行查询统计数据 只有有值才返回
        List<OrderDayCountRespDTO> respList = repairOrderApi.countByInterval(countDTO).getUncheckedData();
        //6、填充数据
        if (CollUtil.isNotEmpty(respList)) {
            //转成map
            Map<String, Integer> respMap = respList.stream().collect(
                    Collectors.toMap(
                            OrderDayCountRespDTO::getDimension,
                            OrderDayCountRespDTO::getCount
                    )
            );
            //匹配
            resultList.forEach(result -> {
                if (respMap.containsKey(result.getDimension())) {
                    Integer count = respMap.get(result.getDimension());
                    result.setCount(count);
                }
            });
        }

        //7、响应数据格式处理
        List<Map<String, Object>> list = resultList.stream()
                .map(dto -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put(dto.getDimension(), dto.getCount());
                    return map;
                })
                .toList();
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));

    }

    @PostMapping("/maintenanceAnalysis/countByDeviceType")
    @Operation(summary = "总保养系统排名", description = "总保养系统排名")
    @PermitAll
    public String countByDeviceType(MaintenanceReqVO countVO) {
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }

        //  获取所有系统类型
        List<ProductCategoryRespDTO> productCategories = productCategoryApi.getTree("0").getCheckedData();

        List<String> topSystemName = productCategories.stream().map(ProductCategoryRespDTO::getCategoryName).toList();

        countDTO.setSystemCategoryName(topSystemName);
        // 1. 获取设备类型统计数据
        List<DeviceTypeOrderCountRespDTO> deviceTypeCounts = templateOrderApi.countByDeviceTypeRank(countDTO).getCheckedData();

        // 2. 构建图表数据
        Echarts echarts = new Echarts();

        // 3. 设置X轴
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        List<String> xAxisList = deviceTypeCounts.stream()
                .map(DeviceTypeOrderCountRespDTO::getDeviceTypeName)
                .collect(Collectors.toList());
        xAxis.setData(xAxisList);

        // 4. 设置Y轴
        YAxis yAxis = new YAxis();
        yAxis.setType("value");

        // 5. 设置数据系列
        List<Series> seriesList = new ArrayList<>();
        Series series = new Series();
        series.setType("bar");

        // 获取统计数据
        List<Integer> data = deviceTypeCounts.stream()
                .map(DeviceTypeOrderCountRespDTO::getCount)
                .collect(Collectors.toList());
        series.setData(data);
        seriesList.add(series);

        // 6. 组装图表
        echarts.setxAxis(xAxis);
        echarts.setyAxis(yAxis);
        echarts.setSeries(seriesList);

        return JSONUtil.toJsonStr(echarts);
    }

    @PostMapping("/maintenanceAnalysis/countByMonth")
    @Operation(summary = "每月保养量统计", description = "根据时间统计每月保养量")
    @PermitAll
    public String maintenanceCountByMonth(BaseCountReqVO countVO) {
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }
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
    public String inspectionCountByMonth(BaseCountReqVO countVO) {
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }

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
    @Operation(summary = "巡检任务统计", description = "按维度统计巡检任务数，并且可用区域编码筛选区域统计")
    @PermitAll
    public String inspectionCountByDay(BaseCountReqVO countVO) {
        // 1. 参数校验
        if (ObjectUtil.isNull(countVO) || ObjectUtil.isNull(countVO.getInterval())) {
            throw exception("巡检任务统计-非法入参！");
        }

        // 2. 租户处理
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }

        // 3. 日期处理及返回集合预处理
        LocalDateTime startTime;
        LocalDateTime endTime;
        List<OrderDayCountRespDTO> resultList;

        Integer interval = countVO.getInterval();
        if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
            // 当天按小时
            LocalDateTime[] today = LocalDateTimeUtils.today();
            startTime = today[0];
            endTime = today[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String hour = date[0].format(DateTimeFormatter.ofPattern("HH"));
                return OrderDayCountRespDTO.of(hour, 0);
            }).toList();
        } else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            // 本月按天
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            startTime = month[0];
            endTime = month[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String day = date[0].format(DateTimeFormatter.ofPattern("dd"));
                return OrderDayCountRespDTO.of(day, 0);
            }).toList();
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            // 本年按月
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            startTime = year[0];
            endTime = year[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String month = date[0].format(DateTimeFormatter.ofPattern("MM"));
                return OrderDayCountRespDTO.of(month, 0);
            }).toList();
        } else {
            throw exception("巡检任务统计-统计维度不合法！");
        }

        // 4. 设置查询参数
        countDTO.setStartTime(startTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setEndTime(endTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setInterval(interval);

        // 5. 执行统计查询
        List<OrderDayCountRespDTO> respList = patrolOrderApi.countByInterval(countDTO).getCheckedData();

        // 6. 填充统计数据
        if (CollUtil.isNotEmpty(respList)) {
            Map<String, Integer> respMap = respList.stream()
                    .collect(Collectors.toMap(
                            OrderDayCountRespDTO::getDimension,
                            OrderDayCountRespDTO::getCount
                    ));
            resultList.forEach(item -> {
                if (respMap.containsKey(item.getDimension())) {
                    item.setCount(respMap.get(item.getDimension()));
                }
            });
        }

        // 7. 构建ECharts数据格式
        List<Map<String, Object>> chartData = resultList.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put(item.getDimension(), item.getCount());
                    return map;
                })
                .toList();

        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(chartData));
    }


    @PostMapping("/maintenanceAnalysis/countByDay")
    @Operation(summary = "保养任务统计", description = "按维度统计保养任务数，支持区域编码筛选")
    @PermitAll
    public String maintenanceCountByDay(BaseCountReqVO countVO) {
        // 1. 参数校验
        if (ObjectUtil.isNull(countVO) || ObjectUtil.isNull(countVO.getInterval())) {
            throw exception("巡检任务统计-非法入参！");
        }

        // 2. 租户处理
        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }

        // 3. 日期处理及返回集合预处理
        LocalDateTime startTime;
        LocalDateTime endTime;
        List<OrderDayCountRespDTO> resultList;

        Integer interval = countVO.getInterval();
        if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
            // 当天按小时
            LocalDateTime[] today = LocalDateTimeUtils.today();
            startTime = today[0];
            endTime = today[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String hour = date[0].format(DateTimeFormatter.ofPattern("HH"));
                return OrderDayCountRespDTO.of(hour, 0);
            }).toList();
        } else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            // 本月按天
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            startTime = month[0];
            endTime = month[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String day = date[0].format(DateTimeFormatter.ofPattern("dd"));
                return OrderDayCountRespDTO.of(day, 0);
            }).toList();
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            // 本年按月
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            startTime = year[0];
            endTime = year[1];
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                String month = date[0].format(DateTimeFormatter.ofPattern("MM"));
                return OrderDayCountRespDTO.of(month, 0);
            }).toList();
        } else {
            throw exception("巡检任务统计-统计维度不合法！");
        }

        // 4. 设置查询参数
        countDTO.setStartTime(startTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setEndTime(endTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)));
        countDTO.setInterval(interval);

        // 5. 执行统计查询
        List<OrderDayCountRespDTO> respList = templateOrderApi.countByInterval(countDTO).getCheckedData();

        // 6. 填充统计数据
        if (CollUtil.isNotEmpty(respList)) {
            Map<String, Integer> respMap = respList.stream()
                    .collect(Collectors.toMap(
                            OrderDayCountRespDTO::getDimension,
                            OrderDayCountRespDTO::getCount
                    ));
            resultList.forEach(item -> {
                if (respMap.containsKey(item.getDimension())) {
                    item.setCount(respMap.get(item.getDimension()));
                }
            });
        }

        // 7. 构建ECharts数据格式
        List<Map<String, Object>> chartData = resultList.stream()
                .map(item -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put(item.getDimension(), item.getCount());
                    return map;
                })
                .toList();

        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(chartData));
    }

    @PostMapping("/maintenanceAnalysis/countByHxMonth")
    @Operation(summary = "保养工单同比（年）", description = "根据时间统计保养工单的同比情况")
    @PermitAll
    public String maintenanceCountByHxMonth(BaseCountReqVO countVO) {

        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }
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
//        lastYearDTO.setDeviceLocationCode(countDTO.getDeviceLocationCode());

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
    public String inspectionCountByHxDay(BaseCountReqVO countVO) {

        BaseCountDTO countDTO = BeanUtil.toBean(countVO, BaseCountDTO.class);
        if (StrUtil.isNotBlank(countVO.getDeviceLocationCode())) {
            Long tenantId = ChPlatformTenantEnum.findByCode(countVO.getDeviceLocationCode());
            countDTO.setTenantId(tenantId);
        }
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
//        lastMonthDTO.setDeviceLocationCode(countDTO.getDeviceLocationCode());

        List<OrderDayCountRespDTO> lastMonthData = patrolOrderApi.countByDay(lastMonthDTO).getCheckedData();

        // 3. 计算环比数据
        Map<String, Integer> lastMonthMap = lastMonthData.stream()
                .collect(Collectors.toMap(
                        item -> String.format("%02d", item.getDimension()),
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
                    .filter(item -> String.format("%02d", item.getDimension()).equals(dayStr))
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
