package com.sn.platform.module.building.controller.admin.patrolplandevice;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDeviceRespVO;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.building.service.patrolplandevice.PatrolPlanDeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产计划设备")
@RestController
@RequestMapping("/building/property/patrol-plan-device")
@Validated
public class PatrolPlanDeviceController {

    @Resource
    private PatrolPlanDeviceService patrolPlanDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建资产计划设备")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:create')")
    public CommonResult<Long> createPatrolPlanDevice(@Valid @RequestBody PatrolPlanDeviceSaveReqVO createReqVO) {
        return success(patrolPlanDeviceService.createPatrolPlanDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产计划设备")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:update')")
    public CommonResult<Boolean> updatePatrolPlanDevice(@Valid @RequestBody PatrolPlanDeviceSaveReqVO updateReqVO) {
        patrolPlanDeviceService.updatePatrolPlanDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产计划设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:delete')")
    public CommonResult<Boolean> deletePatrolPlanDevice(@RequestParam("id") Long id) {
        patrolPlanDeviceService.deletePatrolPlanDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产计划设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:query')")
    public CommonResult<PatrolPlanDeviceRespVO> getPatrolPlanDevice(@RequestParam("id") Long id) {
        PatrolPlanDeviceDO patrolPlanDevice = patrolPlanDeviceService.getPatrolPlanDevice(id);
        return success(BeanUtils.toBean(patrolPlanDevice, PatrolPlanDeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产计划设备分页")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:query')")
    public CommonResult<PageResult<PatrolPlanDeviceRespVO>> getPatrolPlanDevicePage(@Valid PatrolPlanDevicePageReqVO pageReqVO) {
        PageResult<PatrolPlanDeviceDO> pageResult = patrolPlanDeviceService.getPatrolPlanDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatrolPlanDeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产计划设备 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-plan-device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatrolPlanDeviceExcel(@Valid PatrolPlanDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PatrolPlanDeviceDO> list = patrolPlanDeviceService.getPatrolPlanDevicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产计划设备.xls", "数据", PatrolPlanDeviceRespVO.class,
                        BeanUtils.toBean(list, PatrolPlanDeviceRespVO.class));
    }

}