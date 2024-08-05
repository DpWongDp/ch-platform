package com.sn.platform.module.emergency.api.emergency;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyInfoRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespDTO;
import com.sn.platform.module.emergency.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 应急")
public interface EmergencyApi {

    String PREFIX = ApiConstants.PREFIX + "/statistics";
    @GetMapping(PREFIX + "/getEmergencyInfo")
    @Operation(summary = "获得应急统计信息")
    CommonResult<List<EmergencyInfoRespDTO>> getEmergencyInfo();
    @GetMapping(PREFIX + "/getEmergencyMiddleInfo")
    @Operation(summary = "获得应急统计信息和季度图表")
    CommonResult<EmergencyMiddleInfoRespDTO> getEmergencyMiddleInfo();
    @GetMapping(PREFIX + "/{id}/query")
    @Operation(summary = "根据id获得应急统计信息")
    CommonResult<DrillLogsRespDTO> getEmergencyById(@PathVariable("id") Long id);
}
