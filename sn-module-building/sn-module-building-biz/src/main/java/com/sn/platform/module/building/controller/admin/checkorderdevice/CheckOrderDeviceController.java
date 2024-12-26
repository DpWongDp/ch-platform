package com.sn.platform.module.building.controller.admin.checkorderdevice;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.*;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import com.sn.platform.module.building.service.checkorderdevice.CheckOrderDeviceService;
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

@Tag(name = "管理后台 - 资产盘点设备")
@RestController
@RequestMapping("/building/property/check-order-device")
@Validated
public class CheckOrderDeviceController {

    @Resource
    private CheckOrderDeviceService checkOrderDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建资产盘点设备")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:create')")
    public CommonResult<Long> createCheckOrderDevice(@Valid @RequestBody CheckOrderDeviceSaveReqVO createReqVO) {
        return success(checkOrderDeviceService.createCheckOrderDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产盘点设备")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:update')")
    public CommonResult<Boolean> updateCheckOrderDevice(@Valid @RequestBody CheckOrderDeviceSaveReqVO updateReqVO) {
        checkOrderDeviceService.updateCheckOrderDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产盘点设备")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:check-order-device:delete')")
    public CommonResult<Boolean> deleteCheckOrderDevice(@RequestParam("id") Long id) {
        checkOrderDeviceService.deleteCheckOrderDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产盘点设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:query')")
    public CommonResult<CheckOrderDeviceRespVO> getCheckOrderDevice(@RequestParam("id") Long id) {
        CheckOrderDeviceDO checkOrderDevice = checkOrderDeviceService.getCheckOrderDevice(id);
        return success(BeanUtils.toBean(checkOrderDevice, CheckOrderDeviceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产盘点设备分页")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:query')")
    public CommonResult<PageResult<CheckOrderDeviceRespVO>> getCheckOrderDevicePage(@Valid CheckOrderDevicePageReqVO pageReqVO) {
        PageResult<CheckOrderDeviceDO> pageResult = checkOrderDeviceService.getCheckOrderDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckOrderDeviceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产盘点设备 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckOrderDeviceExcel(@Valid CheckOrderDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckDeviceExcelRespVO> list = checkOrderDeviceService.getCheckOrderDeviceList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产盘点设备.xls", "数据", CheckDeviceExcelRespVO.class,
                       list);
    }
    @GetMapping("/check-page")
    @Operation(summary = "获得资产盘点记录分页")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:query')")
    public CommonResult<PageResult<CheckOrderDeviceRespVO>> getCheckDevicePage(@Valid CheckOrderDevicePageReqVO pageReqVO) {
        PageResult<CheckOrderDeviceDO> pageResult = checkOrderDeviceService.getCheckDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckOrderDeviceRespVO.class));
    }
    @GetMapping("/check-export-excel")
    @Operation(summary = "导出资产盘点记录 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-order-device:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckDeviceOrderExcel(@Valid CheckOrderDevicePageReqVO pageReqVO,
                                            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckOrderDeviceExcelRespVO> list = checkOrderDeviceService.getCheckDeviceList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产盘点记录.xls", "数据", CheckOrderDeviceExcelRespVO.class,list);
    }

}