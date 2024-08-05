package com.sn.platform.module.assets.controller.admin.devicemodelhis;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.*;
import com.sn.platform.module.assets.convert.devicemodelhis.DeviceModelHisConvert;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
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

@Tag(name = "管理后台 - 设备历史数据关联")
@RestController
@RequestMapping("/assets/device-model-his")
@Validated
public class DeviceModelHisController {

    @Resource
    private DeviceModelHisService deviceModelHisService;

    @PostMapping("/create")
    @Operation(summary = "创建设备历史数据关联")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:create')")
    public CommonResult<Long> createDeviceModelHis(@Valid @RequestBody DeviceModelHisCreateReqVO createReqVO) {
        return success(deviceModelHisService.createDeviceModelHis(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备历史数据关联")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:update')")
    public CommonResult<Boolean> updateDeviceModelHis(@Valid @RequestBody DeviceModelHisUpdateReqVO updateReqVO) {
        deviceModelHisService.updateDeviceModelHis(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备历史数据关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:delete')")
    public CommonResult<Boolean> deleteDeviceModelHis(@RequestParam("id") Long id) {
        deviceModelHisService.deleteDeviceModelHis(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备历史数据关联")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:delete')")
    public CommonResult<Boolean> deleteBatchDeviceModelHis(@RequestParam("ids") Set<Long> ids) {
        deviceModelHisService.deleteBatchDeviceModelHis(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备历史数据关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:query')")
    public CommonResult<DeviceModelHisRespVO> getDeviceModelHis(@RequestParam("id") Long id) {
        DeviceModelHisDO deviceModelHis = deviceModelHisService.getDeviceModelHis(id);
        return success(DeviceModelHisConvert.INSTANCE.convert(deviceModelHis));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备历史数据关联")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:query')")
    public CommonResult<List<DeviceModelHisRespVO>> getAllDeviceModelHis() {
        List<DeviceModelHisDO> list = deviceModelHisService.getAllDeviceModelHisList();
        return success(DeviceModelHisConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备历史数据关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:query')")
    public CommonResult<List<DeviceModelHisRespVO>> getDeviceModelHisList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceModelHisDO> list = deviceModelHisService.getDeviceModelHisList(ids);
        return success(DeviceModelHisConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备历史数据关联分页")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:query')")
    public CommonResult<PageResult<DeviceModelHisRespVO>> getDeviceModelHisPage(@Valid DeviceModelHisPageReqVO pageVO) {
        PageResult<DeviceModelHisDO> pageResult = deviceModelHisService.getDeviceModelHisPage(pageVO);
        return success(DeviceModelHisConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备历史数据关联 Excel")
    @PreAuthorize("@ss.hasPermission('assets:device-model-his:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceModelHisExcel(@Valid DeviceModelHisExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceModelHisDO> list = deviceModelHisService.getDeviceModelHisList(exportReqVO);
        // 导出 Excel
        List<DeviceModelHisExcelVO> datas = DeviceModelHisConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备历史数据关联.xls", "数据", DeviceModelHisExcelVO.class, datas);
    }

}
