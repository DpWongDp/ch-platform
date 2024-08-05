package com.sn.platform.module.maintenance.controller.admin.rotaduty;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyRespVO;
import com.sn.platform.module.maintenance.service.rotaduty.RotaDutyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 值班管理 - 安全态势 ")
@RestController
@RequestMapping("/maintenance/rota-duty/situation")
@Validated
public class RotaDutySituationController {
    @Resource
    private RotaDutyService rotaDutyService;
    @GetMapping("/get")
    @Parameter(name = "date", description = "当前年月日", required = true, example = "2022-12-01 00:00:00")
    @Operation(summary = "值班人员信息(今天)")
    public CommonResult<List<RotaDutyRespVO>> getSituationRotaDutyByday(@RequestParam("date") String date) {
        return success(rotaDutyService.getSituationRotaDutyByday(date));
    }
}
