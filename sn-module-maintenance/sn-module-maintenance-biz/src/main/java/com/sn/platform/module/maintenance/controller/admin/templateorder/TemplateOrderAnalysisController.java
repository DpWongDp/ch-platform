package com.sn.platform.module.maintenance.controller.admin.templateorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateAnalysisRespVO;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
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

@Tag(name = "管理后台 -保养管理 - 维保工单记录统计管理")
@RestController
@RequestMapping("/maintenance/template-order-analysis")
@Validated
public class TemplateOrderAnalysisController {

    @Resource
    private TemplateOrderService templateOrderService;

    @Operation(summary = "维保设备统计(树状图)")
    @GetMapping("/countDevice")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<MaintenanceDeviceRespVO>> countDevice(@RequestParam("countType") String type) {
        List<MaintenanceDeviceRespVO> list = templateOrderService.countDevice(type);
        return success(list);
    }
    @Operation(summary = "维保工单统计(根据工单状态)")
    @GetMapping("/countFinishRate")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<TemplateAnalysisRespVO>> countFinishRate(@RequestParam("countType") String type) {
        List<TemplateAnalysisRespVO> list = templateOrderService.countFinishRate(type);
        return success(list);
    }
    @Operation(summary = "设备的处理情况(饼状图)")
    @GetMapping("/countDeviceStatus")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<TemplateAnalysisRespVO>> countDeviceStatus(@RequestParam("countType") String type) {
        List<TemplateAnalysisRespVO> list = templateOrderService.countDeviceStatus(type);
        return success(list);
    }
}
