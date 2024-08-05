package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.service.bim.BimAlarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.math.BigDecimal;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @description BIM-安全态势/报警管理
 * @date 2024/1/16 14:00
 */
@Tag(name = "BIM-安全管理")
@RestController
@RequestMapping("/bim/alarm")
@Validated
public class BimAlarmController {
    @Resource
    private BimAlarmService bimAlarmService;
    @PostMapping("/ai-alarm")
    @Operation(summary = "报表-AI告警-左侧")
    @PermitAll
    public CommonResult<JSONObject> getAiAlarm(){
        return success(JSONUtil.parseObj(bimAlarmService.getAiAlarm()));
    }
    @PostMapping("/emergency-statistics")
    @Operation(summary = "报表-应急资源管理-右侧")
    @PermitAll
    public CommonResult<JSONObject> getEmergency(){
        return success(bimAlarmService.getEmergency());
    }
    @PostMapping("/emergency-middle-statistics")
    @Operation(summary = "报表-应急资源管理-右侧中间")
    @PermitAll
    public CommonResult<JSONObject> getEmergencyMiddle(){
        return success(bimAlarmService.getEmergencyMiddle());
    }

    @PostMapping("/safety-education")
    @Operation(summary = "报表-安全教育统计")
    @PermitAll
    public CommonResult<JSONObject> getSafetyEducationCount(){
        return success(bimAlarmService.getSafetyEducationCount());
    }

    @PostMapping("/ai-alarm-top")
    @Operation(summary = "报表-AI告警本周排行地点-左侧")
    @PermitAll
    public CommonResult<JSONObject> analysisWeekTopPlace(){
        return success(JSONUtil.parseObj(bimAlarmService.analysisWeekTopPlace()));
    }

    @PostMapping("/ai-alarm-count")
    @Operation(summary = "报表-安全告警统计-左侧")
    @PermitAll
    public CommonResult<List<JSONObject>> analysisSecurityAlarmCount(){
        return success(bimAlarmService.analysisSecurityAlarmCount());
    }

    @PostMapping("/ai-alarm-type-count")
    @Operation(summary = "报表-本年安全告警统计-左侧")
    @PermitAll
    public CommonResult<List<BigDecimal>> analysisSecurityAlarmTypeCount(){
        return success(bimAlarmService.analysisSecurityAlarmTypeCount());
    }

    @PostMapping("/ai-alarm-past-year")
    @Operation(summary = "报表-近一年告警趋势-左侧")
    @PermitAll
    public CommonResult<JSONObject> analysisPastYearAlarm(){
        return success(JSONUtil.parseObj(bimAlarmService.analysisPastYearAlarm()));
    }
}
