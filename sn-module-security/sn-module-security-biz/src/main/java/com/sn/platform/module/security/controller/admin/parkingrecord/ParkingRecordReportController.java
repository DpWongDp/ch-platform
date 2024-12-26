package com.sn.platform.module.security.controller.admin.parkingrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordCountReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordStatisticsReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.HomeParkingDayRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTrendRespVO;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 车辆通行记录报表
 * @date 2024/11/19
 */
@Tag(name = "管理后台 - 停车场过车记录报表")
@RestController
@RequestMapping("/security/parking-record-report")
@Validated
public class ParkingRecordReportController {

    @Resource
    private ParkingRecordService parkingRecordService;

    @GetMapping("/cockpit/group/count")
    @Operation(summary = "驾驶舱-安防(集团)-车辆通行记录出入场统计")
    public CommonResult<List<ParkingRecordTenantCountRespVO>> countTotalGroup(ParkingRecordCountReqVO reqVO){
        //统计各租户的进出园信息
        return success(parkingRecordService.countTotalGroup(reqVO));
    }

    @GetMapping("/cockpit/park/count")
    @Operation(summary = "驾驶舱-安防(园区)-车辆通行记录出入场统计")
    public CommonResult<ParkingRecordTenantCountRespVO> countTotalPark(ParkingRecordCountReqVO reqVO){
        return success(parkingRecordService.countTotalPark(reqVO));
    }

    @GetMapping("/cockpit/park/trend")
    @Operation(summary = "驾驶舱-安防(园区)-车辆通行记录趋势统计")
    public CommonResult<List<ParkingRecordTrendRespVO>> statisticsRecordTrend(ParkingRecordStatisticsReqVO reqVO){
        return success(parkingRecordService.statisticsRecordTrend(reqVO));
    }

    @GetMapping("/home/statistics")
    @Operation(summary = "首页(驾驶舱)-车辆进场数统计")
    public CommonResult<HomeParkingDayRespVO>  statisticsEnterRecordHome(){
        return success(parkingRecordService.statisticsEnterRecordHome());
    }

}
