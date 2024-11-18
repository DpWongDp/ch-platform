package com.sn.platform.module.security.controller.admin.personnelaccess;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateIosUtils;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessCountReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessStatisticsReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessTrendRespVO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessProductTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.BO.PersonnelAccessHistogramReqBO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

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
    public CommonResult<PersonnelAccessCountRespVO> countTodayTotal(@RequestParam("categoryCode") String categoryCode){
        return success(personnelAccessService.countTodayTotal(categoryCode));
    }

    @GetMapping("/trend/day")
    @Operation(summary = "统计24小时人流量变化趋势")
    public CommonResult<List<PersonnelAccessTrendRespVO>> countDayTrend(@RequestParam("categoryCode")String categoryCode){
        //时间处理
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime temporary = endTime.minusHours(23);
        LocalDateTime startTime = temporary.toLocalDate().atTime(temporary.getHour(), 0, 0);
        List<LocalDateTime> timeList = DateIosUtils.generateHourlyTimes(startTime, endTime);
        List<PersonnelAccessTrendRespVO> resultList = timeList.stream().map(
                time -> PersonnelAccessTrendRespVO.builder()
                        .time(time.format(DateTimeFormatter.ofPattern("HH:mm")))
                        .enter(0)
                        .exit(0)
                        .parkTotal(0)
                        .total(0).build()
        ).collect(Collectors.toList());
        //查询进园数
        PersonnelAccessHistogramReqBO enterParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.ENTER.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        List<PersonnelAccessTrendRespVO> enterParkList = personnelAccessService.getHistogramDataList(enterParkReqBO);
        //查询出园数
        PersonnelAccessHistogramReqBO exitParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.HOUR)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.EXIT.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        List<PersonnelAccessTrendRespVO> exitParkList = personnelAccessService.getHistogramDataList(exitParkReqBO);
        //数据处理
        if (CollUtil.isNotEmpty(enterParkList)){
            enterParkList.forEach(enter -> {
                String time = enter.getTime().substring(11, 16);
                resultList.stream()
                        .filter(result -> time.equals(result.getTime()))
                        .findFirst()
                        .ifPresent(result -> result.setEnter(enter.getTotal()));
            });
        }
        if (CollUtil.isNotEmpty(exitParkList)){
            exitParkList.forEach(exit -> {
                String time = exit.getTime().substring(11, 16);
                resultList.stream()
                        .filter(result -> time.equals(result.getTime()))
                        .findFirst()
                        .ifPresent(result -> result.setExit(exit.getTotal()));
            });
        }
        return success(resultList);
    }

    @GetMapping("/trend/year")
    @Operation(summary = "近一年入园人数统计")
    public CommonResult<List<PersonnelAccessTrendRespVO>> countYearTrend(@RequestParam("categoryCode")String categoryCode){
        //时间处理
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime temporary = endTime.minusMonths(11);
        LocalDateTime startTime = temporary.toLocalDate().atTime(0, 0, 0);
        List<LocalDateTime> timeList = DateIosUtils.generateMonthlyTimes(startTime, endTime);
        List<PersonnelAccessTrendRespVO> resultList = timeList.stream().map(
                time -> PersonnelAccessTrendRespVO.builder()
                        .time(time.format(DateTimeFormatter.ofPattern("yyyy-MM")))
                        .enter(0)
                        .exit(0)
                        .parkTotal(0)
                        .total(0).build()
        ).collect(Collectors.toList());
        //查询进园数
        PersonnelAccessHistogramReqBO enterParkReqBO = PersonnelAccessHistogramReqBO.builder()
                .interval(DateHistogramInterval.MONTH)
                .startTime(startTime)
                .endTime(endTime)
                .categoryCode(categoryCode)
                .accessType(PersonnelAccessTypeEnum.ENTER.getCode())
                .productType(PersonnelAccessProductTypeEnum.PARK.getCode()).build();
        List<PersonnelAccessTrendRespVO> enterParkList = personnelAccessService.getHistogramDataList(enterParkReqBO);
        if (CollUtil.isNotEmpty(enterParkList)){
            enterParkList.forEach(enter -> {
                String time = enter.getTime().substring(0,7);
                resultList.stream()
                        .filter(result -> time.equals(result.getTime()))
                        .findFirst()
                        .ifPresent(result -> result.setEnter(enter.getTotal()));
            });
        }
        return success(resultList);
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
