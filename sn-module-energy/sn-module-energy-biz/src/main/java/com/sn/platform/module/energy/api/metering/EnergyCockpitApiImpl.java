package com.sn.platform.module.energy.api.metering;

import cn.hutool.core.date.DateUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.energy.api.metering.dto.ElectricityStatisticsDTO;
import com.sn.platform.module.energy.api.metering.dto.HomeEnergyStatisticsRespDTO;
import com.sn.platform.module.energy.convert.metering.MeteringConvert;
import com.sn.platform.module.energy.enums.metering.EnergyTypeEnum;
import com.sn.platform.module.energy.service.cockpit.HomeCockpitReportServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author LLD
 * @date 2025/2/17
 */
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class EnergyCockpitApiImpl implements EnergyCockpitApi {

    @Resource
    private HomeCockpitReportServiceImpl homeCockpitReportService;

    @Override
    public CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsCompare(Integer energyType) {
        List<HomeEnergyStatisticsRespDTO> thisDaysList = MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(energyType,
                DateHistogramInterval.DAY, LocalDateTimeUtils.this7days(), "MM-dd"));
        List<HomeEnergyStatisticsRespDTO> lastDaysList = MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(energyType,
                DateHistogramInterval.DAY, LocalDateTimeUtils.last7days(), "MM-dd"));
        for (int i=0; i < thisDaysList.size(); i++) {
            thisDaysList.get(i).setLastValue(lastDaysList.get(i).getValue());
        }
        return CommonResult.success(thisDaysList);
    }

    @Override
    public CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsTendencyValue(Integer energyType, Integer dateType) {
        if(DateIntervalEnum.DAY.getInterval().equals(dateType)){
            return CommonResult.success(MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(energyType,
                    DateHistogramInterval.HOUR, LocalDateTimeUtils.today(), "HH")));
        }else if(DateIntervalEnum.MONTH.getInterval().equals(dateType)){
            return CommonResult.success(MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(energyType,
                    DateHistogramInterval.DAY, LocalDateTimeUtils.thisMonth(), "dd")));
        }else if(DateIntervalEnum.YEAR.getInterval().equals(dateType)){
            return CommonResult.success(MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(energyType,
                    DateHistogramInterval.MONTH, LocalDateTimeUtils.thisYear(), "MM")));
        }else {
            throw exception("未知时间类型");
        }
    }

    @Override
    public CommonResult<ElectricityStatisticsDTO> statisticsDosage(Integer energyType) {
        ElectricityStatisticsDTO dto = new ElectricityStatisticsDTO();
        Date date = new Date();
        if (EnergyTypeEnum.ELECTRICITY.getValue().equals(energyType)){
            //电
            dto.setDayTotal(homeCockpitReportService.countElectricityDosage(DateUtil.beginOfDay(date), DateUtil.endOfDay(date)));
            dto.setWeekTotal(homeCockpitReportService.countElectricityDosage(DateUtil.beginOfWeek(date), DateUtil.endOfWeek(date)));
            dto.setMonthTotal(homeCockpitReportService.countElectricityDosage(DateUtil.beginOfMonth(date), DateUtil.endOfMonth(date)));
            dto.setLastMonthTotal(homeCockpitReportService.countElectricityDosage(DateUtil.beginOfMonth(DateUtil.offsetMonth(date, -1)),
                    DateUtil.endOfMonth(DateUtil.offsetMonth(date, -1))));
            dto.setYearTotal(homeCockpitReportService.countElectricityDosage(DateUtil.beginOfYear(date), DateUtil.endOfYear(date)));
        }else if (EnergyTypeEnum.WATER.getValue().equals(energyType)){
            //水
            dto.setDayTotal(homeCockpitReportService.countWaterDosage(DateUtil.beginOfDay(date), DateUtil.endOfDay(date)));
            dto.setWeekTotal(homeCockpitReportService.countWaterDosage(DateUtil.beginOfWeek(date), DateUtil.endOfWeek(date)));
            dto.setMonthTotal(homeCockpitReportService.countWaterDosage(DateUtil.beginOfMonth(date), DateUtil.endOfMonth(date)));
            dto.setLastMonthTotal(homeCockpitReportService.countWaterDosage(DateUtil.beginOfMonth(DateUtil.offsetMonth(date, -1)),
                    DateUtil.endOfMonth(DateUtil.offsetMonth(date, -1))));
            dto.setYearTotal(homeCockpitReportService.countWaterDosage(DateUtil.beginOfYear(date), DateUtil.endOfYear(date)));
        }else {
            throw exception("未知能源类型");
        }
        dto.setMonthYoy(dto.getLastMonthTotal().compareTo(dto.getMonthTotal()) <= 0 ? BigDecimal.ZERO
                : (dto.getMonthTotal().subtract(dto.getLastMonthTotal())).divide(dto.getLastMonthTotal(), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100)));
        return CommonResult.success(dto);
    }

    @Override
    public CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsValue(Integer energyType,
                                                                          String histogram) {
        List<HomeEnergyStatisticsRespDTO> value = MeteringConvert.INSTANCE.converDTO(homeCockpitReportService.statisticsValue(
                energyType, getDateHistogramInterval(histogram), getDateTimes(histogram), getFormatPattern(histogram)));
        return CommonResult.success(value);
    }

    private  String getFormatPattern(String histogram) {
        return switch (histogram) {
            case "year" -> "yyyy-MM";
            case "month" -> "yyyy-MM-dd";
            case "day" -> "yyyy-MM-dd HH";
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private  LocalDateTime[] getDateTimes(String histogram) {
        return switch (histogram) {
            case "year" -> LocalDateTimeUtils.currentYear(LocalDateTime.now());
            case "month" -> LocalDateTimeUtils.currentMonth(LocalDateTime.now());
            case "day" -> LocalDateTimeUtils.today();
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private DateHistogramInterval getDateHistogramInterval(String histogram) {
        return switch (histogram) {
            case "year" -> DateHistogramInterval.MONTH;
            case "month" -> DateHistogramInterval.DAY;
            case "day" -> DateHistogramInterval.HOUR;
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }
}
