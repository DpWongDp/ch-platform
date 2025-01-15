package com.sn.platform.module.security.controller.admin.personnelaccess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessCountReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessStatisticsReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTrendRespVO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;


/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录报表
 * @date 2024/11/8
 */
@Tag(name = "管理后台 - 人员通行记录报表")
@RestController
@RequestMapping("/security/personnel-access-report")
@Validated
public class PersonnelAccessReportController {

    @Resource
    private PersonnelAccessService personnelAccessService;

    @GetMapping("/count/today")
    @Operation(summary = "今日人流量统计")
    public CommonResult<PersonnelAccessCountRespVO> countTodayTotal(@RequestParam("categoryCode") String categoryCode,
                                                                    @RequestParam(value = "enterDeviceIds", required = false, defaultValue = "入园设备ids") String enterDeviceIds,
                                                                    @RequestParam(value = "exitDeviceIds", required = false, defaultValue = "出园设备ids")String exitDeviceIds) {
        return success(personnelAccessService.countTodayTotal(categoryCode, enterDeviceIds, exitDeviceIds));
    }

    @GetMapping("/trend/day")
    @Operation(summary = "统计24小时人流量变化趋势")
    public CommonResult<List<PersonnelAccessTrendRespVO>> countDayTrend(@RequestParam("categoryCode")String categoryCode,
                                                                        @RequestParam(value = "enterDeviceIds", required = false, defaultValue = "入园设备ids") String enterDeviceIds,
                                                                        @RequestParam(value = "exitDeviceIds", required = false, defaultValue = "出园设备ids")String exitDeviceIds){
        return success(personnelAccessService.countDayTrend(categoryCode, enterDeviceIds, exitDeviceIds));
    }

    @GetMapping("/trend/year")
    @Operation(summary = "近一年入园人数统计")
    public CommonResult<List<PersonnelAccessTrendRespVO>> countYearTrend(@RequestParam("categoryCode")String categoryCode,
                                                                         @RequestParam(value = "enterDeviceIds", required = false, defaultValue = "入园设备ids") String enterDeviceIds){
        return success(personnelAccessService.countYearTrend(categoryCode, enterDeviceIds));
    }

    @GetMapping("/cockpit/group/count")
    @Operation(summary = "驾驶舱-安防(集团)-人员通行出入园统计")
    public CommonResult<List<PersonnelAccessTenantCountRespVO>> countTotalByTenant(PersonnelAccessCountReqVO reqVO){
        //每个租户都需要查一次,然后再整理数据
        return success(personnelAccessService.countTotalByTenant(reqVO));
    }

    @GetMapping("/cockpit/park/count")
    @Operation(summary = "驾驶舱-安防(园区)-人员通行出入园统计")
    public CommonResult<PersonnelAccessTenantCountRespVO> countTotalPark(PersonnelAccessCountReqVO reqVO){
        return success(personnelAccessService.countTotalPark(reqVO));
    }

    @GetMapping("/cockpit/park/trend")
    @Operation(summary = "驾驶舱-安防(园区)-人员通行趋势分析")
    public CommonResult<List<PersonnelAccessTrendRespVO>> statisticsTrendPark(PersonnelAccessStatisticsReqVO reqVO){
        //进出园需要单独查，然后做数据处理
        return success(personnelAccessService.statisticsTrendPark(reqVO));
    }


}
