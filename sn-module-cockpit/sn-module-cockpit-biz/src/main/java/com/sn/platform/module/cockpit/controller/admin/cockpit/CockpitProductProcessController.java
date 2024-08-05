package com.sn.platform.module.cockpit.controller.admin.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCategoryRespDTO;
import com.sn.platform.module.cockpit.service.cockpit.CockpitShowService;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountQueryDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "智慧生产 - 智慧生产")
@RestController
@RequestMapping("/cockpit/cockpit-process")
@Validated
public class CockpitProductProcessController {

    @Resource
    private CockpitShowService cockpitShowService;

    @GetMapping("/week-alarm-device")
    @Operation(summary = "安全看板-安全态势-摄像头-道闸数")
    @Parameter(name = "productCategory", description = "产品品类编码(传入不同产品品类编码或者同时传入逗号分隔)", required = true, example = "1024,1025")
    public CommonResult<List<DeviceProductCategoryRespDTO>> analysisSecuritySituation(@RequestParam("productCategory") String productCategory) {
        return success(cockpitShowService.analysisSecuritySituation(productCategory));
    }

    @GetMapping("/week-alarm-ai")
    @Operation(summary = "安全看板-安全态势-AI告警事件变化趋势图")
    @Parameters({
            @Parameter(name = "securityAlarmCountQueryDTO", description = "请求参数")
    })
    public CommonResult<List<SecurityAlarmCountRespDTO>> analysisSecurityAlarmCount(@Valid SecurityAlarmCountQueryDTO securityAlarmCountQueryDTO) {
        return success(cockpitShowService.analysisSecurityAlarmCount(securityAlarmCountQueryDTO));
    }
}
