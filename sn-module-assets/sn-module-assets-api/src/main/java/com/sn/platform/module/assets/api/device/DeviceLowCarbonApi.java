package com.sn.platform.module.assets.api.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.EventAlarmPointRunCountRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 设备环境监测API服务
 * @author LLD
 * @date 2024/1/12
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 设备环境监测")
public interface DeviceLowCarbonApi {

    String PREFIX = ApiConstants.PREFIX + "/device/carbon";

    @GetMapping(PREFIX+"/point-room-alarm-statistics")
    @Operation(summary = "低碳工厂-环境监测-重点设备房-运行概览")
    CommonResult<EventAlarmPointRunCountRespDTO> pointRoomEventAlarmStatistics(@RequestParam("spaceId") String spaceId, @RequestParam("categoryCode") String categoryCode);
}
