package com.sn.platform.module.maintenance.controller.admin.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.CountrepairOrderRespVO;
import com.sn.platform.module.maintenance.service.repairevaluation.RepairEvaluationService;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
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
import java.util.Map;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -报修管理 - 报修报表管理")
@RestController
@RequestMapping("/maintenance/repair-order")
@Validated
public class RepairOrderAnalysisController {

    @Resource
    private RepairEvaluationService repairEvaluationService;
    @Resource
    private RepairOrderService repairOrderService;

    @Operation(summary = "报修类型统计(树状图)")
    @GetMapping("/countDevice")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult countDevice(@RequestParam("countType") String type) {
        Map list = repairOrderService.countrepairOrderByType(type);
        return success(list);
    }
    @Operation(summary = "报修工单统计(根据工单状态)")
    @GetMapping("/countFinishRate")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List> countFinishRate(@RequestParam("countType") String type) {
        List list = repairOrderService.countFinishRate(type);
        return success(list);
    }
    @Operation(summary = "评价情况统计(横状图)")
    @GetMapping("/countDeviceStatus")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult countDeviceStatus(@RequestParam("countType") String type) {
        Map list = repairEvaluationService.countEvaluation(type);
        return success(list);
    }
    @Operation(summary = "报修工单趋势")
    @GetMapping("/countWorkOrderTrends")
    @Parameter(name = "countType", description = "统计维度", required = true, example = "week,month,year")
    public CommonResult<List<CountrepairOrderRespVO>> workOrderTrends(@RequestParam("countType") String type) {
        List<CountrepairOrderRespVO> list = repairOrderService.workOrderTrends(type);
        return success(list);
    }
}
