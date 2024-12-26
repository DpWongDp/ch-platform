package com.sn.platform.module.building.controller.admin.checkplandevice;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDeviceRespVO;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import com.sn.platform.module.building.service.checkplandevice.CheckPlanDeviceService;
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

@Tag(name = "管理后台 - 盘点计划设备")
@RestController
@RequestMapping("/building/property/check-plan-device")
@Validated
public class CheckPlanDeviceController {

    @Resource
    private CheckPlanDeviceService checkPlanDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建盘点计划设备")
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:create')")
    public CommonResult<Long> createCheckPlanDevice(@Valid @RequestBody CheckPlanDeviceSaveReqVO createReqVO) {
        return success(checkPlanDeviceService.createCheckPlanDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新盘点计划设备")
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:update')")
    public CommonResult<Boolean> updateCheckPlanDevice(@Valid @RequestBody CheckPlanDeviceSaveReqVO updateReqVO) {
        checkPlanDeviceService.updateCheckPlanDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除盘点计划设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:delete')")
    public CommonResult<Boolean> deleteCheckPlanDevice(@RequestParam("id") Long id) {
        checkPlanDeviceService.deleteCheckPlanDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得盘点计划设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:query')")
    public CommonResult<CheckPlanDeviceRespVO> getCheckPlanDevice(@RequestParam("id") Long id) {
        CheckPlanDeviceDO checkPlanDevice = checkPlanDeviceService.getCheckPlanDevice(id);
        return success(BeanUtils.toBean(checkPlanDevice, CheckPlanDeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得盘点计划设备分页")
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:query')")
    public CommonResult<PageResult<CheckPlanDeviceRespVO>> getCheckPlanDevicePage(@Valid CheckPlanDevicePageReqVO pageReqVO) {
        PageResult<CheckPlanDeviceDO> pageResult = checkPlanDeviceService.getCheckPlanDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckPlanDeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出盘点计划设备 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-plan-device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckPlanDeviceExcel(@Valid CheckPlanDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckPlanDeviceDO> list = checkPlanDeviceService.getCheckPlanDevicePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "盘点计划设备.xls", "数据", CheckPlanDeviceRespVO.class,
                        BeanUtils.toBean(list, CheckPlanDeviceRespVO.class));
    }

}