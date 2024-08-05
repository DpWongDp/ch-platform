package com.sn.platform.module.cockpit.controller.admin.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.cockpit.controller.admin.cockpit.vo.*;
import com.sn.platform.module.cockpit.service.cockpit.CockpitRiskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>安全生产事件统计</h1>
 * @author laona
 * @since 2023/12/4
 */
@Tag(name = "安全态势-生产安全事件统计")
@RestController
@RequestMapping("/cockpit/cockpit-risk")
@Validated
public class CockpitRiskController {
    
    @Resource
    private CockpitRiskService cockpitRiskService;
    
    @GetMapping("/inspect-task/today")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-今日安全检查任务")
    public CommonResult<InspectRecordTaskRespVO> todayInspectTaskCnt() {
        return success(cockpitRiskService.countInspectTaskByTime(LocalDateTimeUtils.today()));
    }
    
    @GetMapping("/vulnerability-handling/today")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-今日安全检查隐患")
    public CommonResult<VulnerabilityHandlingRespVO> todayVulnerabilityHandlingCnt() {
        return success(cockpitRiskService.countVulnerabilityHandlingByTime(LocalDateTimeUtils.today()));
    }
    
    @GetMapping("/inspect-record/question-rate/today")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-今日检查问题率")
    public CommonResult<InspectRecordQuestionRateRespVO> todayInspectQuestionRateCnt() {
        return success(cockpitRiskService.countInspectQuestionRateByTime(LocalDateTimeUtils.today()));
    }
    
    @GetMapping("/casual-photo/today")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-今日安全随手拍")
    public CommonResult<CasualPhotoRespVO> todayCasualPhotoCnt() {
        return success(cockpitRiskService.countCasualPhotoByTime(LocalDateTimeUtils.today()));
    }
    
    @GetMapping("/vulnerability-record/reform-out-of-date")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-逾期未整改")
    public CommonResult<VulnerabilityRecordOutOfDateRespVO> todayVulnerabilityReformOutOfDateCnt() {
        return success(cockpitRiskService.countVulnerabilityReformOutOfDate());
    }
    
    @GetMapping("/vulnerability-record/state/today")
    @Operation(summary = "安全看板-安全态势-生产安全事件统计-今日工单执行状态")
    public CommonResult<VulnerabilityRecordRespVO> todayVulnerabilityExecuteStateCnt() {
        return success(cockpitRiskService.countVulnerabilityExecuteStateByTime(LocalDateTimeUtils.today()));
    }
}
