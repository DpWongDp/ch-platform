package com.sn.platform.module.energy.controller.admin.locationdevicerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.locationdevicerelation.LocationDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceRelationService;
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

@Tag(name = "管理后台 - 区域用能配置和设备关联")
@RestController
@RequestMapping("/energy/location-device-relation")
@Validated
public class LocationDeviceRelationController {

    @Resource
    private LocationDeviceRelationService locationDeviceRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建区域用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:create')")
    public CommonResult<Boolean> createLocationDeviceRelation(@Valid @RequestBody LocationDeviceCreateReqVO createReqVO) {
        return success(locationDeviceRelationService.createLocationDeviceRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新区域用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:update')")
    public CommonResult<Boolean> updateLocationDeviceRelation(@Valid @RequestBody LocationDeviceRelationUpdateReqVO updateReqVO) {
        locationDeviceRelationService.updateLocationDeviceRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除区域用能配置和设备关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:delete')")
    public CommonResult<Boolean> deleteLocationDeviceRelation(@RequestParam("id") Long id) {
        locationDeviceRelationService.deleteLocationDeviceRelation(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量区域用能配置和设备关联")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:delete')")
    public CommonResult<Boolean> deleteBatchLocationDeviceRelation(@RequestParam("ids") Set<Long> ids) {
        locationDeviceRelationService.deleteBatchLocationDeviceRelation(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得区域用能配置和设备关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:query')")
    public CommonResult<LocationDeviceRelationRespVO> getLocationDeviceRelation(@RequestParam("id") Long id) {
        LocationDeviceRelationDO locationDeviceRelation = locationDeviceRelationService.getLocationDeviceRelation(id);
        return success(LocationDeviceRelationConvert.INSTANCE.convert(locationDeviceRelation));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有区域用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:query')")
    public CommonResult<List<LocationDeviceRelationRespVO>> getAllLocationDeviceRelation(@RequestParam("id") String id,
            @RequestParam("type") Integer type) {
        List<LocationDeviceRelationDO> list = locationDeviceRelationService.getAllEnergyLocationDeviceRelationList(id, type);
        return success(LocationDeviceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得区域用能配置和设备关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:query')")
    public CommonResult<List<LocationDeviceRelationRespVO>> getLocationDeviceRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<LocationDeviceRelationDO> list = locationDeviceRelationService.getLocationDeviceRelationList(ids);
        return success(LocationDeviceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得区域用能配置和设备关联分页")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:query')")
    public CommonResult<PageResult<LocationRelationRespVO>> getLocationDeviceRelationPage(@Valid LocationDeviceRelationPageReqVO pageVO) {
        return success(locationDeviceRelationService.getLocationDeviceRelationPage(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出区域用能配置和设备关联 Excel")
    @PreAuthorize("@ss.hasPermission('energy:location-device-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportLocationDeviceRelationExcel(@Valid LocationDeviceRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<LocationDeviceRelationDO> list = locationDeviceRelationService.getLocationDeviceRelationList(exportReqVO);
        // 导出 Excel
        List<LocationDeviceRelationExcelVO> datas = LocationDeviceRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "区域用能配置和设备关联.xls", "数据", LocationDeviceRelationExcelVO.class, datas);
    }

}
