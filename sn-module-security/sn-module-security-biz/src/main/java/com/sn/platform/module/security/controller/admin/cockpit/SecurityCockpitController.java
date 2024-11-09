package com.sn.platform.module.security.controller.admin.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.controller.admin.cockpit.vo.BaseCountVO;
import com.sn.platform.module.security.controller.admin.cockpit.vo.VisitorAppointmentTendencyCountVO;
import com.sn.platform.module.security.service.cockpit.SecurityCockpitService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 安防驾驶舱统计
 * @author LLD
 * @date 2024/10/31
 */
@Tag(name = "管理后台 - 安防驾驶舱统计")
@RestController
@RequestMapping("/security/cockpit")
@Validated
public class SecurityCockpitController {

    private final SecurityCockpitService securityCockpitService;

    public SecurityCockpitController(SecurityCockpitService securityCockpitService) {
        this.securityCockpitService = securityCockpitService;
    }

    @GetMapping("/count/visitor-appointment")
    @Operation(summary = "(集团侧)获取访客预约统计")
    public CommonResult<VisitorAppointmentTendencyCountVO> getVisitorAppointmentCount(BaseCountVO vo){
        return success(securityCockpitService.getVisitorAppointmentCount(vo));
    }
}
