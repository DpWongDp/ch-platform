package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEnergyFlowReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEnergyRespVO;
import com.sn.platform.module.energy.service.metering.MeteringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 能源流向")
@RestController
@RequestMapping("/energy/metering-flow")
@Validated
@Slf4j
public class MeteringEnergyFlowController {
    @Resource
    private MeteringService meteringService;

    @PostMapping("/metering-energy-flow")
    @Operation(summary = "用(水,电,气)流向分析")
    public CommonResult<MeteringEnergyRespVO> meteringEnergyFlow(@Valid @RequestBody MeteringEnergyFlowReqVO reqVO) {
        try {
            MeteringEnergyRespVO result = meteringService.meteringEnergyFlow(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计用(水,电,气)流向分析统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    @PostMapping("/metering-carbon-decomposition")
    @Operation(summary = "碳排放分解")
    public CommonResult<MeteringEnergyRespVO> meteringCarbonDecomposition(@Valid @RequestBody  MeteringEnergyFlowReqVO reqVO) {
        try {
            MeteringEnergyRespVO result = meteringService.meteringCarbonDecomposition(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计碳排放分解统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

}
