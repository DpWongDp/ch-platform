package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringComparisonReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringTypeOrderlyRespVO;
import com.sn.platform.module.energy.service.metering.MeteringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 能耗对比")
@RestController
@RequestMapping("/energy/metering-comparison")
@Validated
@Slf4j
public class MeteringComparisonController {
    @Resource
    private MeteringService meteringService;

    @PostMapping("/metering-type-region/orderly")
    @Operation(summary = "区域(电,水,气)对比-饼图,排名")
    public CommonResult<List<MeteringTypeOrderlyRespVO>> metering(@RequestBody MeteringComparisonReqVO reqVO) {
        try {
            List<MeteringTypeOrderlyRespVO> result = meteringService.meteringTypeComparisonOrderly(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计区域(电,水,气)对比-饼图,排名异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    @PostMapping("/metering-type-region/trend")
    @Operation(summary = "区域(电,水,气)对比-能耗趋势")
    public CommonResult<List<MeteringTypeOrderlyRespVO>> meteringTypeRegionTrend(@RequestBody MeteringComparisonReqVO reqVO) {
        try {
            List<MeteringTypeOrderlyRespVO> result = meteringService.meteringTypeComparisonTrend(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计区域(电,水,气)对比-能耗趋势异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    @PostMapping("/metering-type-device/orderly")
    @Operation(summary = "设备(电,水,气)对比-饼图,排名")
    public CommonResult<List<MeteringTypeOrderlyRespVO>> meteringTypeDeviceOrderly(@RequestBody MeteringComparisonReqVO reqVO) {
        try {
            List<MeteringTypeOrderlyRespVO> result = meteringService.meteringTypeDeviceOrderly(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备(电,水,气)对比-饼图,排名异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    @PostMapping("/metering-type-device/trend")
    @Operation(summary = "设备(电,水,气)对比-能耗趋势")
    public CommonResult<List<MeteringTypeOrderlyRespVO>> meteringTypeDeviceTrend(@RequestBody MeteringComparisonReqVO reqVO) {
        try {
            List<MeteringTypeOrderlyRespVO> result = meteringService.meteringTypeDeviceTrend(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计设备(电,水,气)对比-能耗趋势异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }
}
