package com.sn.platform.module.building.controller.admin.depreciationscheme;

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

import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.service.depreciationscheme.DepreciationSchemeService;

@Tag(name = "管理后台 - 资产折旧方案")
@RestController
@RequestMapping("/building/depreciation-scheme")
@Validated
public class DepreciationSchemeController {

    @Resource
    private DepreciationSchemeService depreciationSchemeService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧方案")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:create')")
    public CommonResult<String> createDepreciationScheme(@Valid @RequestBody DepreciationSchemeSaveReqVO createReqVO) {
        return success(depreciationSchemeService.createDepreciationScheme(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧方案")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:update')")
    public CommonResult<Boolean> updateDepreciationScheme(@Valid @RequestBody DepreciationSchemeSaveReqVO updateReqVO) {
        depreciationSchemeService.updateDepreciationScheme(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧方案")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:delete')")
    public CommonResult<Boolean> deleteDepreciationScheme(@RequestParam("id") String id) {
        depreciationSchemeService.deleteDepreciationScheme(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧方案")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:query')")
    public CommonResult<DepreciationSchemeRespVO> getDepreciationScheme(@RequestParam("id") String id) {
        DepreciationSchemeDO depreciationScheme = depreciationSchemeService.getDepreciationScheme(id);
        return success(BeanUtils.toBean(depreciationScheme, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧方案列表")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:query')")
    public CommonResult<List<DepreciationSchemeRespVO>> getAllDepreciationSchemeList(@Valid DepreciationSchemePageReqVO pageReqVO) {
    List<DepreciationSchemeDO> result = depreciationSchemeService.getAllDepreciationSchemeList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧方案分页")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:query')")
    public CommonResult<PageResult<DepreciationSchemeRespVO>> getDepreciationSchemePage(@Valid DepreciationSchemePageReqVO pageReqVO) {
        PageResult<DepreciationSchemeDO> pageResult = depreciationSchemeService.getDepreciationSchemePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧方案 Excel")
    @PreAuthorize("@ss.hasPermission('building:depreciation-scheme:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDepreciationSchemeExcel(@Valid DepreciationSchemePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationSchemeDO> list = depreciationSchemeService.getDepreciationSchemePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧方案.xls", "数据", DepreciationSchemeRespVO.class,
                        BeanUtils.toBean(list, DepreciationSchemeRespVO.class));
    }

}