package com.sn.platform.module.building.controller.admin.depreciationscheme;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemePageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemeRespVO;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemeSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.service.depreciationscheme.DepreciationSchemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产折旧方案")
@RestController
@RequestMapping("/building/depreciation-scheme")
@Validated
public class DepreciationSchemeController {

    @Resource
    private DepreciationSchemeService depreciationSchemeService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧方案")
    public CommonResult<String> createDepreciationScheme(@Valid @RequestBody DepreciationSchemeSaveReqVO createReqVO) {
        return success(depreciationSchemeService.createDepreciationScheme(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧方案")
    public CommonResult<Boolean> updateDepreciationScheme(@Valid @RequestBody DepreciationSchemeSaveReqVO updateReqVO) {
        depreciationSchemeService.updateDepreciationScheme(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧方案")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteDepreciationScheme(@RequestParam("id") String id) {
        depreciationSchemeService.deleteDepreciationScheme(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧方案")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<DepreciationSchemeRespVO> getDepreciationScheme(@RequestParam("id") String id) {
        DepreciationSchemeDO depreciationScheme = depreciationSchemeService.getDepreciationScheme(id);
        return success(BeanUtils.toBean(depreciationScheme, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧方案列表")
    public CommonResult<List<DepreciationSchemeRespVO>> getAllDepreciationSchemeList(@Valid DepreciationSchemePageReqVO pageReqVO) {
    List<DepreciationSchemeDO> result = depreciationSchemeService.getAllDepreciationSchemeList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧方案分页")
    public CommonResult<PageResult<DepreciationSchemeRespVO>> getDepreciationSchemePage(@Valid DepreciationSchemePageReqVO pageReqVO) {
        PageResult<DepreciationSchemeDO> pageResult = depreciationSchemeService.getDepreciationSchemePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepreciationSchemeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧方案 Excel")
    public void exportDepreciationSchemeExcel(@Valid DepreciationSchemePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationSchemeDO> list = depreciationSchemeService.getDepreciationSchemePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧方案.xls", "数据", DepreciationSchemeRespVO.class,
                        BeanUtils.toBean(list, DepreciationSchemeRespVO.class));
    }

}