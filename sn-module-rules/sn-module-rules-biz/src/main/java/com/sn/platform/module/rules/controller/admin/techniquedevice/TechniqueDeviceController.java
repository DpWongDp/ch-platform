package com.sn.platform.module.rules.controller.admin.techniquedevice;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.*;
import com.sn.platform.module.rules.convert.techniquedevice.TechniqueDeviceConvert;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import com.sn.platform.module.rules.service.techniquedevice.TechniqueDeviceService;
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

@Tag(name = "管理后台 - 生产工艺设备")
@RestController
@RequestMapping("/rules/technique-device")
@Validated
public class TechniqueDeviceController {

    @Resource
    private TechniqueDeviceService techniqueDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建生产工艺设备")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:create')")
    public CommonResult<String> createTechniqueDevice(@Valid @RequestBody TechniqueDeviceCreateReqVO createReqVO) {
        return success(techniqueDeviceService.createTechniqueDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产工艺设备")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:update')")
    public CommonResult<Boolean> updateTechniqueDevice(@Valid @RequestBody TechniqueDeviceUpdateReqVO updateReqVO) {
        techniqueDeviceService.updateTechniqueDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产工艺设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique-device:delete')")
    public CommonResult<Boolean> deleteTechniqueDevice(@RequestParam("id") String id) {
        techniqueDeviceService.deleteTechniqueDevice(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产工艺设备")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:technique-device:delete')")
    public CommonResult<Boolean> deleteBatchTechniqueDevice(@RequestParam("ids") Set<String> ids) {
        techniqueDeviceService.deleteBatchTechniqueDevice(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产工艺设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:query')")
    public CommonResult<TechniqueDeviceRespVO> getTechniqueDevice(@RequestParam("id") String id) {
        TechniqueDeviceDO techniqueDevice = techniqueDeviceService.getTechniqueDevice(id);
        return success(TechniqueDeviceConvert.INSTANCE.convert(techniqueDevice));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产工艺设备")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:query')")
    public CommonResult<List<TechniqueDeviceRespVO>> getAllTechniqueDevice() {
        List<TechniqueDeviceDO> list = techniqueDeviceService.getAllTechniqueDeviceList();
        return success(TechniqueDeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产工艺设备列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:query')")
    public CommonResult<List<TechniqueDeviceRespVO>> getTechniqueDeviceList(@RequestParam("ids") Collection<String> ids) {
        List<TechniqueDeviceDO> list = techniqueDeviceService.getTechniqueDeviceList(ids);
        return success(TechniqueDeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产工艺设备分页")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:query')")
    public CommonResult<PageResult<TechniqueDeviceRespVO>> getTechniqueDevicePage(@Valid TechniqueDevicePageReqVO pageVO) {
        PageResult<TechniqueDeviceDO> pageResult = techniqueDeviceService.getTechniqueDevicePage(pageVO);
        return success(TechniqueDeviceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产工艺设备 Excel")
    @PreAuthorize("@ss.hasPermission('rules:technique-device:export')")
    @OperateLog(type = EXPORT)
    public void exportTechniqueDeviceExcel(@Valid TechniqueDeviceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TechniqueDeviceDO> list = techniqueDeviceService.getTechniqueDeviceList(exportReqVO);
        // 导出 Excel
        List<TechniqueDeviceExcelVO> datas = TechniqueDeviceConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产工艺设备.xls", "数据", TechniqueDeviceExcelVO.class, datas);
    }

}
