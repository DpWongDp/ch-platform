package com.sn.platform.module.assets.controller.admin.deviceruntime;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.*;
import com.sn.platform.module.assets.convert.deviceruntime.DeviceRunTimeConvert;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import com.sn.platform.module.assets.service.deviceruntime.DeviceRunTimeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 设备运行时长记录")
@RestController
@RequestMapping("/assets/device-run-time")
@Validated
public class DeviceRunTimeController {

    @Resource
    private DeviceRunTimeService deviceRunTimeService;

    @PostMapping("/create")
    @Operation(summary = "创建设备运行时长记录")
    public CommonResult<Long> createDeviceRunTime(@Valid @RequestBody DeviceRunTimeCreateReqVO createReqVO) {
        return success(deviceRunTimeService.createDeviceRunTime(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备运行时长记录")
    public CommonResult<Boolean> updateDeviceRunTime(@Valid @RequestBody DeviceRunTimeUpdateReqVO updateReqVO) {
        deviceRunTimeService.updateDeviceRunTime(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备运行时长记录")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteDeviceRunTime(@RequestParam("id") Long id) {
        deviceRunTimeService.deleteDeviceRunTime(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备运行时长记录")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchDeviceRunTime(@RequestParam("ids") Set<Long> ids) {
        deviceRunTimeService.deleteBatchDeviceRunTime(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备运行时长记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<DeviceRunTimeRespVO> getDeviceRunTime(@RequestParam("id") Long id) {
        DeviceRunTimeDO deviceRunTime = deviceRunTimeService.getDeviceRunTime(id);
        return success(DeviceRunTimeConvert.INSTANCE.convert(deviceRunTime));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备运行时长记录")
    public CommonResult<List<DeviceRunTimeRespVO>> getAllDeviceRunTime() {
        List<DeviceRunTimeDO> list = deviceRunTimeService.getAllDeviceRunTimeList();
        return success(DeviceRunTimeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备运行时长记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<DeviceRunTimeRespVO>> getDeviceRunTimeList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceRunTimeDO> list = deviceRunTimeService.getDeviceRunTimeList(ids);
        return success(DeviceRunTimeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备运行时长记录分页")
    public CommonResult<PageResult<DeviceRunTimeRespVO>> getDeviceRunTimePage(@Valid DeviceRunTimePageReqVO pageVO) {
        PageResult<DeviceRunTimeDO> pageResult = deviceRunTimeService.getDeviceRunTimePage(pageVO);
        return success(DeviceRunTimeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备运行时长记录 Excel")
    @OperateLog(type = EXPORT)
    public void exportDeviceRunTimeExcel(@Valid DeviceRunTimeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceRunTimeDO> list = deviceRunTimeService.getDeviceRunTimeList(exportReqVO);
        // 导出 Excel
        List<DeviceRunTimeExcelVO> datas = DeviceRunTimeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备运行时长记录.xls", "数据", DeviceRunTimeExcelVO.class, datas);
    }

}
