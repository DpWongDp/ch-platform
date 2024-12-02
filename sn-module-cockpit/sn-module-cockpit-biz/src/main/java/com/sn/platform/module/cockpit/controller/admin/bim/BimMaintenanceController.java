package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Maps;
import com.sn.platform.module.maintenance.api.patrolorder.PatrolOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

/**
 * 运营维保分析BIM接口
 * @author LLD
 * @date 2024/12/2
 */
@Tag(name = "BIM驾驶舱-运营维保分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimMaintenanceController {

    private final RepairOrderApi repairOrderApi;
    private final PatrolOrderApi patrolOrderApi;
    private final TemplateOrderApi templateOrderApi;

    public BimMaintenanceController(RepairOrderApi repairOrderApi, PatrolOrderApi patrolOrderApi, TemplateOrderApi templateOrderApi) {
        this.repairOrderApi = repairOrderApi;
        this.patrolOrderApi = patrolOrderApi;
        this.templateOrderApi = templateOrderApi;
    }

    @GetMapping("/repairAnalysis/countFinishRate")
    @Operation(summary = "维修任务量统计")
    @PermitAll
    public String repairCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = repairOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String,Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }

    @GetMapping("/inspectionAnalysis/countFinishRate")
    @Operation(summary = "巡检任务量统计")
    @PermitAll
    public String inspectionCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = patrolOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String,Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }

    @GetMapping("/maintenanceAnalysis/countByDeviceType")
    @Operation(summary = "保养任务量统计")
    @PermitAll
    public String maintenanceCountFinishRate(BaseCountDTO countDTO) {
        OrderCountDTO orderCountDTO = templateOrderApi.countFinishRate(countDTO).getCheckedData();
        Map<String,Integer> result = Maps.newHashMap();
        result.put("已完成", Optional.ofNullable(orderCountDTO.getCompleted()).orElse(0));
        result.put("未完成", Optional.ofNullable(orderCountDTO.getUncompleted()).orElse(0));
        result.put("总数", Optional.ofNullable(orderCountDTO.getTotal()).orElse(0));
        return JSONUtil.toJsonStr(result);
    }
}
