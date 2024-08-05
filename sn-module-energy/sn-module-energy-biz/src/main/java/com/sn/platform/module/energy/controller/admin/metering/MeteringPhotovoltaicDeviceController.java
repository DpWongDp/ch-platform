package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEquipmentMonitoringRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEquipmentMonitoringVO;
import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 光伏系统-设备监测")
@RestController
@RequestMapping("/energy/metering/photovoltaic/device")
@Validated
public class MeteringPhotovoltaicDeviceController {

    @Resource
    private MeteringPhotovoltaicService meteringPhotovoltaicService;

    @GetMapping("/equipment/monitoring")
    @Operation(summary = "设备监测")
    public CommonResult<List<MeteringEquipmentMonitoringRespVO>> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO) {
        return success(meteringPhotovoltaicService.equipmentMonitoring(equipmentMonitoringVO));
    }


}
