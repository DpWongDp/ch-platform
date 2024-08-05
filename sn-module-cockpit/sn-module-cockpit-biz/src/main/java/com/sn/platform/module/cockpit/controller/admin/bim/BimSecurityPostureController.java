package com.sn.platform.module.cockpit.controller.admin.bim;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimDimensionVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.cockpit.service.bim.BimSecurityPostureService;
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
import java.util.Map;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
/**
 * 对BIM系统提供免登录报表接口控制器类
 * 安全态势
 * @author LLD
 * @date 2024/1/11
 */
@Tag(name = "BIM-安全态势")
@RestController
@RequestMapping("/bim/security-posture")
@Validated
public class BimSecurityPostureController {

    @Resource
    private BimSecurityPostureService bimSecurityPostureService;

    // 安全态势(左1)
    @PostMapping("/get")
    @Operation(summary = "安全态势-安全态势")
    @PermitAll
    public CommonResult<List<BimDimensionVO>> getSecuritySituation() {
        return success(bimSecurityPostureService.getSecuritySituation());
    }

    // 风险管控(左2)
    @PostMapping("/risk-control")
    @Operation(summary = "报表-风险管控")
    @PermitAll
    public CommonResult<List<Long>> getRiskControl(){
        return success(bimSecurityPostureService.getRiskControl());
    }

    // 通行记录(左3)
    @PostMapping("/traffic-record")
    @Operation(summary = "报表-通行记录-左侧")
    @PermitAll
    public JSONObject getTrafficRecord(){
        return bimSecurityPostureService.getTrafficRecord();
    }

    // 排查隐患类型(右1)
    @PostMapping("/vulnerability-by-type")
    @Operation(summary = "安全态势-排查隐患类型")
    @PermitAll
    public CommonResult<List<BimDimensionVO>> getVulnerabilityRecordByType() {
        return success(bimSecurityPostureService.getVulnerabilityRecordByType());
    }

    // 隐患整改情况(右2)
    @PostMapping("/vulnerability/handling")
    @Operation(summary = "安全态势-隐患整改情况")
    @PermitAll
    public CommonResult<List<BigDecimal>> getVulnerabilityHanding() {
        return success(bimSecurityPostureService.getVulnerabilityHanding());
    }

    // 近一年隐患趋势(右3)
    @PostMapping("/vulnerability/trend/past-year")
    @Operation(summary = "安全态势-近一年隐患趋势")
    @PermitAll
    public CommonResult<Map<String, Object>> getVulnerabilityTrendByPastYear() {
        BimMultiDimensionVO result = bimSecurityPostureService.getVulnerabilityTrendByPastYear();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }

    @PostMapping("/duty-data")
    @Operation(summary = "报表-值班信息")
    @PermitAll
    public CommonResult<List<List<String>>> getDutyData(){
        return success(bimSecurityPostureService.getDutyData());
    }



    @PostMapping("/vulnerability/handling/status")
    @Operation(summary = "安全态势-隐患整改状态")
    @PermitAll
    public CommonResult<Map<String, Object>> getVulnerabilityHandingStatus() {
        BimMultiDimensionVO result = bimSecurityPostureService.getVulnerabilityHandingStatus();
        // FIXME: 无奈之举。xData 会自动转成 xdata, BIM无码平台无法解析
        Map<String, Object> resultMap = Maps.newConcurrentMap();
        resultMap.put("xData", result.getXData());
        resultMap.put("chartdata", result.getChartdata());
        return success(resultMap);
    }


}
