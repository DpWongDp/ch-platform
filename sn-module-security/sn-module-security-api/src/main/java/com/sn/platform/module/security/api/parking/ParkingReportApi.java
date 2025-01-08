package com.sn.platform.module.security.api.parking;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.parking.dto.req.ParkingRecordPageReqDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingInfoListRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordPageRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingSpaceRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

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

    @GetMapping(value = PREFIX + "/get/info")
    @Operation(summary = "获取停车场车位信息")
    CommonResult<ParkingSpaceRespDTO> getParkInfo();

    @GetMapping(value = PREFIX + "/count/record/type")
    @Operation(summary = "按车辆类型和通行类型统计车辆通行记录数")
    CommonResult<ParkingRecordTypeStatisticsRespDTO> countRecordByType();

    @PostMapping(value = PREFIX + "/count/interval")
    @Operation(summary = "分段统计车辆通行记录")
    CommonResult<List<ComeGoIntervalRespDTO>> countParkInterval(@RequestBody CountParkIntervalReqDTO reqDTO);

    @PostMapping(value = PREFIX + "/page/record")
    @Operation(summary = "分页获取车辆通行记录")
    CommonResult<PageResult<ParkingRecordPageRespDTO>> getParkingRecordPage(@RequestBody ParkingRecordPageReqDTO reqDTO);

    @GetMapping(value = PREFIX + "/list/info")
    @Operation(summary = "获取停车场信息集合")
    CommonResult<List<ParkingInfoListRespDTO>> getParkingInfoList();

}
