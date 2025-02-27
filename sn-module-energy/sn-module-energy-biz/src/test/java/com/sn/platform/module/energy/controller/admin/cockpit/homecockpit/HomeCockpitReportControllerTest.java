package com.sn.platform.module.energy.controller.admin.cockpit.homecockpit;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo.HomeEnergyStatisticsRespVO;
import com.sn.platform.module.energy.service.cockpit.HomeCockpitReportServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@SpringBootTest
class HomeCockpitReportControllerTest {

    @Autowired
    private HomeCockpitReportServiceImpl homeCockpitReportService;

    static class EnergyTestArgumentsProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                    Arguments.of(1, "year"),
                    Arguments.of(1, "month"),
                    Arguments.of(1, "day"),
                    Arguments.of(2, "year"),
                    Arguments.of(2, "month"),
                    Arguments.of(2, "day")
            );
        }
    }

    @ParameterizedTest()
    @ArgumentsSource(EnergyTestArgumentsProvider.class)
    void test_statisticsValue_electricityAndDate(Integer energyType, String histogram) {
        TenantUtils.executeIgnore(() -> {
            List<HomeEnergyStatisticsRespVO> resultList = homeCockpitReportService.statisticsValue(
                    energyType,
                    getDateHistogramInterval(histogram),
                    getDateTimes(histogram),
                    getFormatPattern(histogram)
            );
            assertNotNull(resultList);
            assertEquals(getHistNum(histogram), resultList.size());
        });
    }

    private Integer getHistNum(String histogram) {
        return switch (histogram) {
            case "year" -> 12;
            case "month" -> 30;
            case "day" -> 24;
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private String getFormatPattern(String histogram) {
        return switch (histogram) {
            case "year" -> "yyyy-MM";
            case "month" -> "yyyy-MM-dd";
            case "day" -> "yyyy-MM-dd hh";
            default -> throw ServiceExceptionUtil.exception("不支持维度:" + histogram);
        };
    }

    private LocalDateTime[] getDateTimes(String histogram) {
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