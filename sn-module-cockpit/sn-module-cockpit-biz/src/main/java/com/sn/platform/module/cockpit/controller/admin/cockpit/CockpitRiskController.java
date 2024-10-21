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
}
