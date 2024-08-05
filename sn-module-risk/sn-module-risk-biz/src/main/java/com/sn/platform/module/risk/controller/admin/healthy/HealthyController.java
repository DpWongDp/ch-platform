package com.sn.platform.module.risk.controller.admin.healthy;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.security.PermitAll;

/**
 * <h1>risk 模块健康检查</h1>
 * @author laona
 * @since 2023/10/23
 */
@Tag(name = "risk 模块 - 健康检查")
@RestController
@RequestMapping("/risk/health")
@Validated
public class HealthyController {

    @GetMapping()
    @Operation(summary = "健康检查")
    @PermitAll
    public Integer health() {
        return 0;
    }
}
