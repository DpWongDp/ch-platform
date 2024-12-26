package com.sn.platform.module.building.controller.admin.patrolorderdevice;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceRespVO;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.building.service.patrolorderdevice.PatrolOrderDeviceService;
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


@Tag(name = "管理后台 - 资产巡更工单设备")
@RestController
@RequestMapping("/building/property/patrol-order-device")
@Validated
public class PatrolOrderDeviceController {

    @Resource
    private PatrolOrderDeviceService patrolOrderDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建巡更工单设备")
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:create')")
    public CommonResult<Long> createPatrolOrderDevice(@Valid @RequestBody PatrolOrderDeviceSaveReqVO createReqVO) {
        return success(patrolOrderDeviceService.createPatrolOrderDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新巡更工单设备")
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:update')")
    public CommonResult<Boolean> updatePatrolOrderDevice(@Valid @RequestBody PatrolOrderDeviceSaveReqVO updateReqVO) {
        patrolOrderDeviceService.updatePatrolOrderDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除巡更工单设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:delete')")
    public CommonResult<Boolean> deletePatrolOrderDevice(@RequestParam("id") Long id) {
        patrolOrderDeviceService.deletePatrolOrderDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得巡更工单设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:query')")
    public CommonResult<PatrolOrderDeviceRespVO> getPatrolOrderDevice(@RequestParam("id") Long id) {
        PatrolOrderDeviceDO patrolOrderDevice = patrolOrderDeviceService.getPatrolOrderDevice(id);
        return success(BeanUtils.toBean(patrolOrderDevice, PatrolOrderDeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得巡更工单设备分页")
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:query')")
    public CommonResult<PageResult<PatrolOrderDeviceRespVO>> getPatrolOrderDevicePage(@Valid PatrolOrderDevicePageReqVO pageReqVO) {
        PageResult<PatrolOrderDeviceDO> pageResult = patrolOrderDeviceService.getPatrolOrderDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatrolOrderDeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出巡更工单设备 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-order-device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatrolOrderDeviceExcel(@Valid PatrolOrderDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PatrolOrderDeviceDO> list = patrolOrderDeviceService.getPatrolOrderDevicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产计划设备.xls", "数据", PatrolOrderDeviceRespVO.class,
                        BeanUtils.toBean(list, PatrolOrderDeviceRespVO.class));
    }

}