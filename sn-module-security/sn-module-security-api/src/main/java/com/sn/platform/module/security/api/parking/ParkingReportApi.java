package com.sn.platform.module.security.api.parking;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingSpaceRespDTO;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 停车场报表api
 * @date 2025/1/7
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC服务-停车场")
public interface ParkingReportApi {

    String PREFIX = ApiConstants.PREFIX + "/parking";

    @PermitAll
    @GetMapping("/get/info")
    @Operation(summary = "获取停车场车位信息")
    CommonResult<ParkingSpaceRespDTO> getParkInfo();

    @PermitAll
    @GetMapping("/count/record/type")
    @Operation(summary = "按车辆类型和通行类型统计车辆通行记录数")
    CommonResult<ParkingRecordTypeStatisticsRespDTO> countRecordByType();

}
