package com.sn.platform.module.energy.controller.admin.devicedrawing;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.*;
import com.sn.platform.module.energy.convert.devicedrawing.DeviceDrawingConvert;
import com.sn.platform.module.energy.dal.dataobject.devicedrawing.DeviceDrawingDO;
import com.sn.platform.module.energy.service.devicedrawing.DeviceDrawingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 能源设备图纸关联")
@RestController
@RequestMapping("/energy/device-drawing")
@Validated
public class DeviceDrawingController {

    @Resource
    private DeviceDrawingService deviceDrawingService;

    @PostMapping("/create")
    @Operation(summary = "创建能源设备图纸关联")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:create')")
    public CommonResult<Long> createDeviceDrawing(@Valid @RequestBody DeviceDrawingCreateReqVO createReqVO) {
        return success(deviceDrawingService.createDeviceDrawing(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源设备图纸关联")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:update')")
    public CommonResult<Boolean> updateDeviceDrawing(@Valid @RequestBody DeviceDrawingUpdateReqVO updateReqVO) {
        deviceDrawingService.updateDeviceDrawing(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源设备图纸关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:delete')")
    public CommonResult<Boolean> deleteDeviceDrawing(@RequestParam("id") Long id) {
        deviceDrawingService.deleteDeviceDrawing(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量能源设备图纸关联")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:delete')")
    public CommonResult<Boolean> deleteBatchDeviceDrawing(@RequestParam("ids") Set<Long> ids) {
        deviceDrawingService.deleteBatchDeviceDrawing(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源设备图纸关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:query')")
    public CommonResult<DeviceDrawingRespVO> getDeviceDrawing(@RequestParam("id") Long id) {
        DeviceDrawingDO deviceDrawing = deviceDrawingService.getDeviceDrawing(id);
        return success(DeviceDrawingConvert.INSTANCE.convert(deviceDrawing));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有能源设备图纸关联")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:query')")
    public CommonResult<List<DeviceDrawingRespVO>> getAllDeviceDrawing() {
        List<DeviceDrawingDO> list = deviceDrawingService.getAllDeviceDrawingList();
        return success(DeviceDrawingConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得能源设备图纸关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:query')")
    public CommonResult<List<DeviceDrawingRespVO>> getDeviceDrawingList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceDrawingDO> list = deviceDrawingService.getDeviceDrawingList(ids);
        return success(DeviceDrawingConvert.INSTANCE.convertList(list));
    }

    @PostMapping("/energyList")
    @Operation(summary = "根据能源设备id获取图纸文件列表")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:query')")
    public CommonResult<List<DeviceDrawingRespVO>> getFileOnEnergyDeviceList(@Valid @RequestBody DeviceDrawingExportReqVO deviceId) {
        List<DeviceDrawingDO> list = deviceDrawingService.getFileOnEnergyDeviceList(deviceId);
        return success(DeviceDrawingConvert.INSTANCE.convertList(list));
    }
    @GetMapping("/page")
    @Operation(summary = "获得能源设备图纸关联分页")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:query')")
    public CommonResult<PageResult<DeviceDrawingRespVO>> getDeviceDrawingPage(@Valid DeviceDrawingPageReqVO pageVO) {

        return success(deviceDrawingService.getDeviceDrawingPage(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源设备图纸关联 Excel")
    @PreAuthorize("@ss.hasPermission('energy:device-drawing:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceDrawingExcel(@Valid DeviceDrawingExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceDrawingDO> list = deviceDrawingService.getDeviceDrawingList(exportReqVO);
        // 导出 Excel
        List<DeviceDrawingExcelVO> datas = DeviceDrawingConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "能源设备图纸关联.xls", "数据", DeviceDrawingExcelVO.class, datas);
    }

}
