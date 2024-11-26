package com.sn.platform.module.maintenance.controller.admin.deviceorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.controller.admin.deviceorder.vo.DeviceOrderCountRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.service.deviceOrder.DeviceOrderService;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 生产设备接口管理")
@RestController
@RequestMapping("/maintenance/deviceOrder/order-analysis")
@Validated
public class DeviceOrderAnalysisController {

    @Resource
    private PatrolOrderService patrolOrderService;
    @Resource
    private TemplateOrderService templateOrderService;
    @Resource
    private DeviceOrderService deviceOrderService;
    @Operation(summary ="根据设备id获取巡检工单")
    @GetMapping("/findDevicePatrolList")
    @TenantIgnore
    public CommonResult<PageResult<PatrolOrderRespVO>> findDevicePatrolList(PatrolOrderDevicePageReqVO pageReqVO) {
        return success(patrolOrderService.selectLeftPage(pageReqVO));
    }
    @Operation(summary ="根据设备id获取保养工单")
    @GetMapping("/findDeviceMaintenanceList")
    @TenantIgnore
    public CommonResult<PageResult<TemplateOrderRespVO>> findDeviceMaintenanceList(TemplateOrderDevicePageReqVO pageReqVO) {
        return success(templateOrderService.findDeviceMaintenanceList(pageReqVO));
    }
    @Operation(summary ="根据设备id获取工单统计")
    @GetMapping("/findDevicOrderCount")
    @TenantIgnore
    public CommonResult<DeviceOrderCountRespVO> findDevicOrderCount(Long deviceId) {
        return success(deviceOrderService.findDevicOrderCount(deviceId));
    }
}
