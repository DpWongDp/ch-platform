package com.sn.platform.module.maintenance.controller.admin.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolAnalysisOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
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

@Tag(name = "管理后台 -巡检管理 - 巡检工单记录统计管理")
@RestController
@RequestMapping("/maintenance/patrol-order-analysis")
@Validated
public class PatrolOrderAnalysisController {

    @Resource
    private PatrolOrderService patrolOrderService;

    @Operation(summary = "巡检设备统计(树状图)")
    @GetMapping("/countDevice")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<MaintenanceDeviceRespVO>> countDevice(@RequestParam("countType") String type) {
        List<MaintenanceDeviceRespVO> list = patrolOrderService.countDevice(type);
        return success(list);
    }
    @Operation(summary = "巡检工单统计(根据工单状态)")
    @GetMapping("/countFinishRate")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<PatrolAnalysisOrderRespVO>> countFinishRate(@RequestParam("countType") String type) {
        List<PatrolAnalysisOrderRespVO> list = patrolOrderService.countFinishRate(type);
        return success(list);
    }
    @Operation(summary = "巡检设备的处理情况(饼状图)")
    @GetMapping("/countDeviceStatus")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<PatrolAnalysisOrderRespVO>> countDeviceStatus(@RequestParam("countType") String type) {
        List<PatrolAnalysisOrderRespVO> list = patrolOrderService.countDeviceStatus(type);
        return success(list);
    }
}
