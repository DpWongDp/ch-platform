package com.sn.platform.module.energy.controller.admin.devicelevel;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.*;
import com.sn.platform.module.energy.convert.devicelevel.DeviceLevelConvert;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.service.devicelevel.DeviceLevelService;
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

@Tag(name = "管理后台 - 仪表层级配置管理")
@RestController
@RequestMapping("/energy/device-level")
@Validated
public class DeviceLevelController {

    @Resource
    private DeviceLevelService deviceLevelService;

    @PostMapping("/create")
    @Operation(summary = "创建仪表层级配置管理")
    @PreAuthorize("@ss.hasPermission('energy:device-level:create')")
    public CommonResult<Long> createDeviceLevel(@Valid @RequestBody DeviceLevelCreateReqVO createReqVO) {
        return success(deviceLevelService.createDeviceLevel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新仪表层级配置管理")
    @PreAuthorize("@ss.hasPermission('energy:device-level:update')")
    public CommonResult<Boolean> updateDeviceLevel(@Valid @RequestBody DeviceLevelUpdateReqVO updateReqVO) {
        deviceLevelService.updateDeviceLevel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除仪表层级配置管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:device-level:delete')")
    public CommonResult<Boolean> deleteDeviceLevel(@RequestParam("id") Long id) {
        deviceLevelService.deleteDeviceLevel(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量仪表层级配置管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:device-level:delete')")
    public CommonResult<Boolean> deleteBatchDeviceLevel(@RequestParam("ids") Set<Long> ids) {
        deviceLevelService.deleteBatchDeviceLevel(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得仪表层级配置管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<DeviceLevelRespVO> getDeviceLevel(@RequestParam("id") Long id) {
        DeviceLevelDO deviceLevel = deviceLevelService.getDeviceLevel(id);
        return success(DeviceLevelConvert.INSTANCE.convert(deviceLevel));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有仪表层级配置管理")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    @Parameter(name = "parantId", description = "编号", required = true)
    @Parameter(name = "type", description = "类型", required = true)
    public CommonResult<List<DeviceLevelRespVO>> getAllDeviceLevel(@Valid DeviceLevelExportReqVO exportReqVO) {
        List<DeviceLevelDO> list = deviceLevelService.getDeviceLevelList(exportReqVO);
        return success(DeviceLevelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/filter-location-relation/get-all")
    @Operation(summary = "获得所有仪表层级配置管理-区域用能")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    @Parameter(name = "parentId", description = "编号", required = true)
    @Parameter(name = "type", description = "类型", required = true)
    @Parameter(name = "spaceId", description = "区域id", required = true)
    public CommonResult<List<DeviceLevelRespVO>> getAllDeviceLevelFilterLocationRelation(
            Long parentId, Integer type, String spaceId
    ) {
        List<DeviceLevelDO> list = deviceLevelService.getAllDeviceLevelFilterLocationRelation(parentId, type, spaceId);
        return success(DeviceLevelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/filter-subitem-relation/get-all")
    @Operation(summary = "获得所有仪表层级配置管理-分项用能")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    @Parameter(name = "parentId", description = "编号", required = true)
    @Parameter(name = "type", description = "类型", required = true)
    @Parameter(name = "subitemId", description = "分项id", required = true)
    public CommonResult<List<DeviceLevelRespVO>> getAllDeviceLevelFilterSubitemRelation(
            Long parentId, Integer type, Long subitemId
    ) {
        List<DeviceLevelDO> list = deviceLevelService.getAllDeviceLevelFilterSubitemRelation(parentId, type, subitemId);
        return success(DeviceLevelConvert.INSTANCE.convertList(list));
    }

    @PostMapping("/createList")
    @Operation(summary = "创建仪表层级配置管理(List)")
    @PreAuthorize("@ss.hasPermission('energy:device-level:create')")
    public CommonResult<Boolean> createDeviceLevelList(@Valid @RequestBody List<DeviceLevelCreateReqVO> createReqVO) {
        return success(deviceLevelService.createDeviceLevelList(createReqVO));
    }

    @GetMapping("/list")
    @Operation(summary = "获得仪表层级配置管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<List<DeviceLevelRespVO>> getDeviceLevelList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceLevelDO> list = deviceLevelService.getDeviceLevelList(ids);
        return success(DeviceLevelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得仪表层级配置管理分页")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<PageResult<DeviceLevelRespVO>> getDeviceLevelPage(@Valid DeviceLevelPageReqVO pageVO) {
        PageResult<DeviceLevelDO> pageResult = deviceLevelService.getDeviceLevelPage(pageVO);
        return success(DeviceLevelConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仪表层级配置管理 Excel")
    @PreAuthorize("@ss.hasPermission('energy:device-level:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceLevelExcel(@Valid DeviceLevelExportReqVO exportReqVO,
                                       HttpServletResponse response) throws IOException {
        List<DeviceLevelDO> list = deviceLevelService.getDeviceLevelList(exportReqVO);
        // 导出 Excel
        List<DeviceLevelExcelVO> datas = DeviceLevelConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "仪表层级配置管理.xls", "数据", DeviceLevelExcelVO.class, datas);
    }

    @GetMapping("/level-tree")
    @Operation(summary = "获取设备层级目录树(树结构)")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<List<DeviceLevelTreeRepVO>> deviceLevelListByTree(Integer type) {
        return CommonResult.success(deviceLevelService.deviceLevelListByTree(type));
    }

    @GetMapping("/device-list-page")
    @Operation(summary = "通过分页和产品code获得设备管理分页")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<PageResult<DeviceRespDTO>> getDevicePage(@Valid DevicePageReqVO pageVO) {
        PageResult<DeviceRespDTO> pageResult = deviceLevelService.getDevicePage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/get-list-by-spaceId")
    @Operation(summary = "通过类型和区域id获得设备管理分页")
    @PreAuthorize("@ss.hasPermission('energy:device-level:query')")
    public CommonResult<List<DeviceRespDTO>> getListBySpaceId(@Valid DevicePageReqVO pageVO) {
        List<DeviceRespDTO> pageResult = deviceLevelService.getListBySpaceId(pageVO);
        return success(pageResult);
    }
}
