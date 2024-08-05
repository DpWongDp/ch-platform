package com.sn.platform.module.assets.controller.admin.pendingdevice;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.*;
import com.sn.platform.module.assets.convert.pendingdevice.PendingDeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import com.sn.platform.module.assets.service.pendingdevice.PendingDeviceService;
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

@Tag(name = "管理后台 - 运行时长待定设备")
@RestController
@RequestMapping("/assets/pending-device")
@Validated
public class PendingDeviceController {

    @Resource
    private PendingDeviceService pendingDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建运行时长待定设备")
    public CommonResult<Long> createPendingDevice(@Valid @RequestBody PendingDeviceCreateReqVO createReqVO) {
        return success(pendingDeviceService.createPendingDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新运行时长待定设备")
    public CommonResult<Boolean> updatePendingDevice(@Valid @RequestBody PendingDeviceUpdateReqVO updateReqVO) {
        pendingDeviceService.updatePendingDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除运行时长待定设备")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deletePendingDevice(@RequestParam("id") Long id) {
        pendingDeviceService.deletePendingDevice(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量运行时长待定设备")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchPendingDevice(@RequestParam("ids") Set<Long> ids) {
        pendingDeviceService.deleteBatchPendingDevice(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得运行时长待定设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<PendingDeviceRespVO> getPendingDevice(@RequestParam("id") Long id) {
        PendingDeviceDO pendingDevice = pendingDeviceService.getPendingDevice(id);
        return success(PendingDeviceConvert.INSTANCE.convert(pendingDevice));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有运行时长待定设备")
    public CommonResult<List<PendingDeviceRespVO>> getAllPendingDevice() {
        List<PendingDeviceDO> list = pendingDeviceService.getAllPendingDeviceList();
        return success(PendingDeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得运行时长待定设备列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<PendingDeviceRespVO>> getPendingDeviceList(@RequestParam("ids") Collection<Long> ids) {
        List<PendingDeviceDO> list = pendingDeviceService.getPendingDeviceList(ids);
        return success(PendingDeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得运行时长待定设备分页")
    public CommonResult<PageResult<PendingDeviceRespVO>> getPendingDevicePage(@Valid PendingDevicePageReqVO pageVO) {
        PageResult<PendingDeviceDO> pageResult = pendingDeviceService.getPendingDevicePage(pageVO);
        return success(PendingDeviceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出运行时长待定设备 Excel")
    @OperateLog(type = EXPORT)
    public void exportPendingDeviceExcel(@Valid PendingDeviceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<PendingDeviceDO> list = pendingDeviceService.getPendingDeviceList(exportReqVO);
        // 导出 Excel
        List<PendingDeviceExcelVO> datas = PendingDeviceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "运行时长待定设备.xls", "数据", PendingDeviceExcelVO.class, datas);
    }

}
