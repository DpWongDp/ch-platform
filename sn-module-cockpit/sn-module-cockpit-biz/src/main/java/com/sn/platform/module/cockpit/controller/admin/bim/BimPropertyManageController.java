package com.sn.platform.module.cockpit.controller.admin.bim;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author LLD
 * @date 2024/12/5
 */
@Tag(name = "BIM驾驶舱-物业管理运营分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimPropertyManageController {
}
