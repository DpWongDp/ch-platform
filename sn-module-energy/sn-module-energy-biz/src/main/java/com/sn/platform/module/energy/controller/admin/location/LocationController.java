package com.sn.platform.module.energy.controller.admin.location;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

import com.sn.platform.framework.excel.core.util.ExcelUtils;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.*;

import com.sn.platform.module.energy.controller.admin.location.vo.*;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.service.location.LocationService;

@Tag(name = "管理后台 - 能源区域维度")
@RestController
@RequestMapping("/energy/location")
@Validated
public class LocationController {

    @Resource
    private LocationService locationService;

    @PostMapping("/create")
    @Operation(summary = "创建能源区域维度")
    @PreAuthorize("@ss.hasPermission('energy:location:create')")
    public CommonResult<String> createLocation(@Valid @RequestBody LocationSaveReqVO createReqVO) {
        return success(locationService.createLocation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能源区域维度")
    @PreAuthorize("@ss.hasPermission('energy:location:update')")
    public CommonResult<Boolean> updateLocation(@Valid @RequestBody LocationSaveReqVO updateReqVO) {
        locationService.updateLocation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能源区域维度")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:location:delete')")
    public CommonResult<Boolean> deleteLocation(@RequestParam("id") String id) {
        locationService.deleteLocation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能源区域维度")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:location:query')")
    public CommonResult<LocationRespVO> getLocation(@RequestParam("id") String id) {
        LocationDO location = locationService.getLocation(id);
        return success(BeanUtils.toBean(location, LocationRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部能源区域维度列表")
    @PreAuthorize("@ss.hasPermission('energy:location:query')")
    public CommonResult<List<LocationRespVO>> getAllLocationList(@Valid LocationPageReqVO pageReqVO) {
    List<LocationDO> result = locationService.getAllLocationList(pageReqVO);
        return success(BeanUtils.toBean(result, LocationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能源区域维度分页")
    @PreAuthorize("@ss.hasPermission('energy:location:query')")
    public CommonResult<PageResult<LocationRespVO>> getLocationPage(@Valid LocationPageReqVO pageReqVO) {
        PageResult<LocationDO> pageResult = locationService.getLocationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LocationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能源区域维度 Excel")
    @PreAuthorize("@ss.hasPermission('energy:location:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLocationExcel(@Valid LocationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LocationDO> list = locationService.getLocationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "能源区域维度.xls", "数据", LocationRespVO.class,
                        BeanUtils.toBean(list, LocationRespVO.class));
    }

}