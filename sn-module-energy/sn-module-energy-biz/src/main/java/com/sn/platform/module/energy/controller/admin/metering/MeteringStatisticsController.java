package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringDeviceRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringStatisticsRespVO;
import com.sn.platform.module.energy.service.metering.MeteringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 电表统计")
@RestController
@RequestMapping("/energy/metering-statistics")
@Validated
@Slf4j
public class MeteringStatisticsController {
    @Resource
    private MeteringService meteringService;

    @GetMapping("/metering-device-statistics")
    @Operation(summary = "设备统计-能耗统计-统计近日,周,月,年用电量同比环比(能耗统计)")
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<List<MeteringStatisticsRespVO>>meteringDeviceStatistics(@RequestParam("deviceCode")  String deviceCode) {
        try {
            List<MeteringStatisticsRespVO> result = meteringService.meteringStatistics(deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备近日,周,月,年用电量(能耗统计)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @GetMapping("/metering-device-analysis")
    @Operation(summary = "设备统计-能耗分析-根据日期类型统计能耗(图表)")
    @Parameter(name = "dateType", description = "日期类型", required = true)
    @Parameter(name = "deviceCode", description = "设备编号", required = true)
    public CommonResult<List<MeteringDeviceRespVO>> meteringDeviceAnalysis(@RequestParam("dateType")  String dateType,@RequestParam("deviceCode")  String deviceCode) {
        try {
            List<MeteringDeviceRespVO> result = meteringService.meteringConsumptionAnalysis(dateType,deviceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("根据日期类型统计能耗(图表)统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

}
