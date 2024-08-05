package com.sn.platform.module.assets.controller.admin.devicerunlogs;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.*;
import com.sn.platform.module.assets.convert.devicerunlogs.DeviceRunLogsConvert;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import com.sn.platform.module.assets.service.devicerunlogs.DeviceRunLogsService;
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

@Tag(name = "管理后台 - 设备运行时长日志记录")
@RestController
@RequestMapping("/assets/device-run-logs")
@Validated
public class DeviceRunLogsController {

    @Resource
    private DeviceRunLogsService deviceRunLogsService;

    @PostMapping("/create")
    @Operation(summary = "创建设备运行时长日志记录")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:create')")
    public CommonResult<Long> createDeviceRunLogs(@Valid @RequestBody DeviceRunLogsCreateReqVO createReqVO) {
        return success(deviceRunLogsService.createDeviceRunLogs(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备运行时长日志记录")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:update')")
    public CommonResult<Boolean> updateDeviceRunLogs(@Valid @RequestBody DeviceRunLogsUpdateReqVO updateReqVO) {
        deviceRunLogsService.updateDeviceRunLogs(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备运行时长日志记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:delete')")
    public CommonResult<Boolean> deleteDeviceRunLogs(@RequestParam("id") Long id) {
        deviceRunLogsService.deleteDeviceRunLogs(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备运行时长日志记录")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:delete')")
    public CommonResult<Boolean> deleteBatchDeviceRunLogs(@RequestParam("ids") Set<Long> ids) {
        deviceRunLogsService.deleteBatchDeviceRunLogs(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备运行时长日志记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:query')")
    public CommonResult<DeviceRunLogsRespVO> getDeviceRunLogs(@RequestParam("id") Long id) {
        DeviceRunLogsDO deviceRunLogs = deviceRunLogsService.getDeviceRunLogs(id);
        return success(DeviceRunLogsConvert.INSTANCE.convert(deviceRunLogs));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备运行时长日志记录")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:query')")
    public CommonResult<List<DeviceRunLogsRespVO>> getAllDeviceRunLogs() {
        List<DeviceRunLogsDO> list = deviceRunLogsService.getAllDeviceRunLogsList();
        return success(DeviceRunLogsConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备运行时长日志记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:query')")
    public CommonResult<List<DeviceRunLogsRespVO>> getDeviceRunLogsList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceRunLogsDO> list = deviceRunLogsService.getDeviceRunLogsList(ids);
        return success(DeviceRunLogsConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备运行时长日志记录分页")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:query')")
    public CommonResult<PageResult<DeviceRunLogsRespVO>> getDeviceRunLogsPage(@Valid DeviceRunLogsPageReqVO pageVO) {
        PageResult<DeviceRunLogsDO> pageResult = deviceRunLogsService.getDeviceRunLogsPage(pageVO);
        return success(DeviceRunLogsConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备运行时长日志记录 Excel")
    @PreAuthorize("@ss.hasPermission('assets:device-run-logs:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceRunLogsExcel(@Valid DeviceRunLogsExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceRunLogsDO> list = deviceRunLogsService.getDeviceRunLogsList(exportReqVO);
        // 导出 Excel
        List<DeviceRunLogsExcelVO> datas = DeviceRunLogsConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备运行时长日志记录.xls", "数据", DeviceRunLogsExcelVO.class, datas);
    }
}
