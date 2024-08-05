package com.sn.platform.module.risk.controller.api.riskinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.riskinfo.RiskInfoApi;
import com.sn.platform.module.risk.api.riskinfo.dto.RiskLevelCountDTO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskLevelCountVO;
import com.sn.platform.module.risk.convert.riskinfo.RiskInfoConvert;
import com.sn.platform.module.risk.service.riskinfo.RiskInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 风险清单远程调用
 * @author LLD
 * @date 2024/1/11
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
@Slf4j
public class RiskInfoApiImpl implements RiskInfoApi {

    @Resource
    private RiskInfoService riskInfoService;

    @Override
    public CommonResult<RiskLevelCountDTO> getRiskLevelCount() {
        RiskLevelCountVO vo = riskInfoService.getRiskLevelCount(null);
        return success(RiskInfoConvert.INSTANCE.convert(vo));
    }
    
    @Override
    public CommonResult<BigDecimal> getRiskObjectCountByToday() {
        return null;
    }
}
