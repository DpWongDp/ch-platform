package com.sn.platform.module.rule.controller.admin.ruleinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.rule.controller.admin.ruleinfo.report.RuleReportVO;
import com.sn.platform.module.rule.service.ruleinfo.report.RuleReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <h1>规则报表</h1>
 * @author laona
 * @since 2024-11-04
 */
@Tag(name = "管理后台 - 规则报表")
@RestController
@RequestMapping("/rule/report")
@Validated
public class RuleReportController {
    
    @Resource
    private RuleReportServiceImpl ruleReportService;
    
    @GetMapping
    @Operation(summary = "今日工单总数")
    @PermitAll
    public CommonResult<RuleReportVO> fixedRuleInfoReport() {
        return CommonResult.success(ruleReportService.fixedRuleInfoReport());
    }
}
