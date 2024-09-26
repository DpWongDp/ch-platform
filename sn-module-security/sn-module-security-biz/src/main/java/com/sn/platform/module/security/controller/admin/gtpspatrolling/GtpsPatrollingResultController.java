package com.sn.platform.module.security.controller.admin.gtpspatrolling;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingResultReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.MaintenanceDeviceVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingResultDO;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingResultService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@Tag(name = "/安防管理/电子巡更/巡更结果")
@Slf4j
@Validated
@RestController
@RequestMapping(value = "/security/gtpsPatrol/result")
public class GtpsPatrollingResultController {


    @Autowired
    private GtpsPatrollingResultService gtpsPatrollingResultService;


    @Operation(summary = "分页查询所有巡更计划")
    @GetMapping(value = "/findListByPage")
    @Parameters({
            @Parameter(name = "routeId", description = "路线ID"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "planId", description = "巡更计划ID"),
            @Parameter(name = "planName", description = "巡更计划名称"),
            @Parameter(name = "planBeginTime", description = "计划开始巡更时间"),
            @Parameter(name = "actualBeginTime", description = "实际开始巡更时间"),
            @Parameter(name = "planDuration", description = "计划巡更时长"),
            @Parameter(name = "actualDuration", description = "实际巡更时长"),
            @Parameter(name = "personName", description = "巡更员姓名"),
            @Parameter(name = "status", description = "巡更状态"),
            @Parameter(name = "routeResult", description = "巡更路线结果"),
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult<PageResult<GtpsPatrollingResultDO>> findListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult) {
        PageResult<GtpsPatrollingResultDO> pageModel = gtpsPatrollingResultService.findListByPage(gtpsPatrollingResult);
        return CommonResult.success(pageModel);
    }

    @Operation(summary = "分页查询所有巡更计划")
    @GetMapping(value = "/findResultListByPage")
    @Parameters({
            @Parameter(name = "routeId", description = "路线ID"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "planId", description = "巡更计划ID"),
            @Parameter(name = "planName", description = "巡更计划名称"),
            @Parameter(name = "planBeginTime", description = "计划开始巡更时间"),
            @Parameter(name = "actualBeginTime", description = "实际开始巡更时间"),
            @Parameter(name = "planDuration", description = "计划巡更时长"),
            @Parameter(name = "actualDuration", description = "实际巡更时长"),
            @Parameter(name = "personName", description = "巡更员姓名"),
            @Parameter(name = "status", description = "巡更状态"),
            @Parameter(name = "routeResult", description = "巡更路线结果"),
            @Parameter(name = "routePoints", description = "巡更点"),
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult<PageResult<GtpsPatrollingResultDO>> findResultListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult) {
        PageResult<GtpsPatrollingResultDO> pageModel = gtpsPatrollingResultService.findResultListByPage(gtpsPatrollingResult);
        return CommonResult.success(pageModel);
    }

    @Operation(summary = "查询所有巡更计划")
    @GetMapping(value = "/findList")
    @Parameters({
            @Parameter(name = "routeId", description = "路线ID"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "planId", description = "巡更计划ID"),
            @Parameter(name = "planName", description = "巡更计划名称"),
            @Parameter(name = "planBeginTime", description = "计划开始巡更时间"),
            @Parameter(name = "actualBeginTime", description = "实际开始巡更时间"),
            @Parameter(name = "planDuration", description = "计划巡更时长"),
            @Parameter(name = "actualDuration", description = "实际巡更时长"),
            @Parameter(name = "personName", description = "巡更员姓名"),
            @Parameter(name = "status", description = "巡更状态"),
            @Parameter(name = "routeResult", description = "巡更路线结果"),
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult<List<GtpsPatrollingResultDO>> findList(GtpsPatrollingResultDO gtpsPatrollingResult) {
        List<GtpsPatrollingResultDO> list = gtpsPatrollingResultService.findList(gtpsPatrollingResult);
        return CommonResult.success(list);
    }

    @Operation(summary = "新增巡更计划")
    @PostMapping(value = "/insert")
    @Parameters({
            @Parameter(name = "routeId", description = "路线ID"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "planId", description = "巡更计划ID"),
            @Parameter(name = "planName", description = "巡更计划名称"),
            @Parameter(name = "planBeginTime", description = "计划开始巡更时间"),
            @Parameter(name = "actualBeginTime", description = "实际开始巡更时间"),
            @Parameter(name = "planDuration", description = "计划巡更时长"),
            @Parameter(name = "actualDuration", description = "实际巡更时长"),
            @Parameter(name = "personName", description = "巡更员姓名"),
            @Parameter(name = "status", description = "巡更状态"),
            @Parameter(name = "routeResult", description = "巡更路线结果"),
    })
    public CommonResult insertPatrollingPlan(@RequestBody GtpsPatrollingResultDO plan, HttpServletRequest request) {
        //            setUserInfo(plan,request);
        gtpsPatrollingResultService.insert(plan);
        return CommonResult.success("新增成功");
    }


    @Operation(summary = "删除巡更计划")
    @DeleteMapping(value = "/delete")
    @Parameters({
            @Parameter(name = "ids", description = "ids", required = true),
    })
    public CommonResult deletePatrollingPlan(String ids) {
        gtpsPatrollingResultService.delete(ids);
        return CommonResult.success("删除成功");
    }

    @Operation(summary = "更新巡更计划")
    @PutMapping(value = "/update")
    @Parameters({
            @Parameter(name = "routeId", description = "路线ID"),
            @Parameter(name = "routeName", description = "巡更路线名称"),
            @Parameter(name = "planId", description = "巡更计划ID"),
            @Parameter(name = "planName", description = "巡更计划名称"),
            @Parameter(name = "planBeginTime", description = "计划开始巡更时间"),
            @Parameter(name = "actualBeginTime", description = "实际开始巡更时间"),
            @Parameter(name = "planDuration", description = "计划巡更时长"),
            @Parameter(name = "actualDuration", description = "实际巡更时长"),
            @Parameter(name = "personName", description = "巡更员姓名"),
            @Parameter(name = "status", description = "巡更状态"),
            @Parameter(name = "routeResult", description = "巡更路线结果"),
    })
    public CommonResult<String> updatePatrollingPlan(GtpsPatrollingResultDO patrollingPlan, HttpServletRequest request) {
        //            setUserInfo(patrollingPlan, request);
        gtpsPatrollingResultService.update(patrollingPlan);
        return CommonResult.success("修改成功");
    }

    @Operation(summary = "统计巡更结果")
    @GetMapping(value = "/countResultStatus")
    public CommonResult<List<Map<String, Object>>> countResultStatus(String startTime, String endTime) {
        List<Map<String, Object>> list = gtpsPatrollingResultService.countResultStatus(startTime, endTime);
        return CommonResult.success(list);
    }

    @Operation(summary = "统计巡更次数(近七天)")
    @GetMapping("/countResultCountBySevenDay")
    @Parameters({
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult countResultCountBySevenDay(String startTime, String endTime) {
        List<Map<String, Object>> mapList = gtpsPatrollingResultService.countResultCountBySevenDay(startTime, endTime);
        return CommonResult.success(mapList);
    }

    @Operation(summary = "统计巡更次数(本月)")
    @GetMapping("/countResultCountByMonth")
    @Parameters({
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult countResultCountByMonth(String startTime, String endTime) {
        List<Map<String, Object>> echarts = gtpsPatrollingResultService.countResultCountByMonth(startTime, endTime);
        return CommonResult.success(echarts);
    }

    @Operation(summary = "统计巡更次数(本年)")
    @GetMapping("/countResultCountByYear")
    @Parameters({
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult countResultCountByYear(String startTime, String endTime) {
        Echarts echarts = gtpsPatrollingResultService.countResultCountByYear(startTime, endTime);
        return CommonResult.success(echarts);
    }

    @Operation(summary = "巡检路线总览")
    @GetMapping("/countRouteResult")
    @Parameters({
            @Parameter(name = "startTime", description = "开始时间"),
            @Parameter(name = "endTime", description = "结束时间"),
    })
    public CommonResult countRouteResult(String startTime, String endTime) {
        List<Map<String, Object>> list = gtpsPatrollingResultService.countRouteResult(startTime, endTime);
        return CommonResult.success(list);
    }

    @Operation(summary = "巡更记录统计")
    @Parameters({
            @Parameter(name = "countType", description = "统计维度week,month,year", required = true)
    })
    @GetMapping("/countGtpsPatrolByType")
    public CommonResult<List<MaintenanceDeviceVO>> countGtpsPatrolByType(@RequestParam("countType") String type) {
        if (ObjectUtil.isNull(type)) {
            throw new IllegalArgumentException("类型不能为空");
        }
        List<MaintenanceDeviceVO> maintenanceDeviceVOS = gtpsPatrollingResultService.countGtpsPatrolByType(CountTypeEnum.of(type));
        return CommonResult.success(maintenanceDeviceVOS);
    }

}
