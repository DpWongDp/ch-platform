package com.sn.platform.module.assets.controller.admin.devicespacerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.*;
import com.sn.platform.module.assets.convert.devicespacerelation.DeviceSpaceRelationConvert;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import com.sn.platform.module.assets.service.devicespacerelation.DeviceSpaceRelationService;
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

@Tag(name = "管理后台 - 设备空间关系")
@RestController
@RequestMapping("/assets/device-space-relation")
@Validated
public class DeviceSpaceRelationController {

    @Resource
    private DeviceSpaceRelationService deviceSpaceRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建设备空间关系")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:create')")
    public CommonResult<Long> createDeviceSpaceRelation(@Valid @RequestBody DeviceSpaceRelationCreateReqVO createReqVO) {
        return success(deviceSpaceRelationService.createDeviceSpaceRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备空间关系")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:update')")
    public CommonResult<Boolean> updateDeviceSpaceRelation(@Valid @RequestBody DeviceSpaceRelationUpdateReqVO updateReqVO) {
        deviceSpaceRelationService.updateDeviceSpaceRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备空间关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:delete')")
    public CommonResult<Boolean> deleteDeviceSpaceRelation(@RequestParam("id") Long id) {
        deviceSpaceRelationService.deleteDeviceSpaceRelation(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备空间关系")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:delete')")
    public CommonResult<Boolean> deleteBatchDeviceSpaceRelation(@RequestParam("ids") Set<Long> ids) {
        deviceSpaceRelationService.deleteBatchDeviceSpaceRelation(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备空间关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:query')")
    public CommonResult<DeviceSpaceRelationRespVO> getDeviceSpaceRelation(@RequestParam("id") Long id) {
        DeviceSpaceRelationDO deviceSpaceRelation = deviceSpaceRelationService.getDeviceSpaceRelation(id);
        return success(DeviceSpaceRelationConvert.INSTANCE.convert(deviceSpaceRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备空间关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:query')")
    public CommonResult<List<DeviceSpaceRelationRespVO>> getDeviceSpaceRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceSpaceRelationDO> list = deviceSpaceRelationService.getDeviceSpaceRelationList(ids);
        return success(DeviceSpaceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备空间关系分页")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:query')")
    public CommonResult<PageResult<DeviceSpaceRelationRespVO>> getDeviceSpaceRelationPage(@Valid DeviceSpaceRelationPageReqVO pageVO) {
        PageResult<DeviceSpaceRelationDO> pageResult = deviceSpaceRelationService.getDeviceSpaceRelationPage(pageVO);
        return success(DeviceSpaceRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备空间关系 Excel")
    @PreAuthorize("@ss.hasPermission('assets:device-space-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceSpaceRelationExcel(@Valid DeviceSpaceRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceSpaceRelationDO> list = deviceSpaceRelationService.getDeviceSpaceRelationList(exportReqVO);
        // 导出 Excel
        List<DeviceSpaceRelationExcelVO> datas = DeviceSpaceRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备空间关系.xls", "数据", DeviceSpaceRelationExcelVO.class, datas);
    }

}
