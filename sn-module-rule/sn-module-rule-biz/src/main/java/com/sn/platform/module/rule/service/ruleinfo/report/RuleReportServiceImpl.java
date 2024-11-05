package com.sn.platform.module.rule.service.ruleinfo.report;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.rule.controller.admin.ruleinfo.report.RuleReportVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.service.ruleinfo.RuleInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * <h1>告警规则报表实现类</h1>
 * @author laona
 * @since 2024-11-04
 */
@Slf4j
@Service
public class RuleReportServiceImpl {
    
    @Resource
    private RuleInfoService ruleInfoService;
    
    public RuleReportVO fixedRuleInfoReport() {
        RuleReportVO result = RuleReportVO.ofWithDefaultValue();
        long total = ruleInfoService.count();
        long enabledTotal = ruleInfoService.count(Wrappers.<RuleInfoDO>lambdaQuery().eq(RuleInfoDO::getEnabled, 1));
        long disabledTotal = ruleInfoService.count(Wrappers.<RuleInfoDO>lambdaQuery().eq(RuleInfoDO::getEnabled, 0));
        result.setDisabled(BigDecimal.valueOf(disabledTotal));
        result.setTotal(BigDecimal.valueOf(total));
        result.setEnabled(BigDecimal.valueOf(enabledTotal));
        return result;
    }
}
