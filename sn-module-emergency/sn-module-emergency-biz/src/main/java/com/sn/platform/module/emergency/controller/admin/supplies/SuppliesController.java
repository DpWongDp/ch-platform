package com.sn.platform.module.emergency.controller.admin.supplies;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.*;
import com.sn.platform.module.emergency.convert.supplies.SuppliesConvert;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.service.supplies.SuppliesService;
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

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 应急物资")
@RestController
@RequestMapping("/emergency/supplies")
@Validated
public class SuppliesController {

    @Resource
    private SuppliesService suppliesService;

    @PostMapping("/create")
    @Operation(summary = "创建应急物资")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:create')")
    public CommonResult<Long> createSupplies(@Valid @RequestBody SuppliesCreateReqVO createReqVO) {
        return success(suppliesService.createSupplies(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新应急物资")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:update')")
    public CommonResult<Boolean> updateSupplies(@Valid @RequestBody SuppliesUpdateReqVO updateReqVO) {
        suppliesService.updateSupplies(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除应急物资")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:supplies:delete')")
    public CommonResult<Boolean> deleteSupplies(@RequestParam("id") Long id) {
        suppliesService.deleteSupplies(id);
        return success(true);
    }
    @DeleteMapping("/deleteByBatchIds")
    @Operation(summary = "批量删除应急物资")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:supplies:delete')")
    public CommonResult<Boolean> deleteSuppliesBatchIds(@RequestParam("ids")  String ids) {
        suppliesService.deleteByBatchIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得应急物资")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:query')")
    public CommonResult<SuppliesRespVO> getSupplies(@RequestParam("id") Long id) {
        SuppliesDO supplies = suppliesService.getSupplies(id);
        return success(SuppliesConvert.INSTANCE.convert(supplies));
    }

    @GetMapping("/list")
    @Operation(summary = "获得应急物资列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:query')")
    public CommonResult<List<SuppliesRespVO>> getSuppliesList(@RequestParam("ids") Collection<Long> ids) {
        List<SuppliesDO> list = suppliesService.getSuppliesList(ids);
        return success(SuppliesConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得应急物资分页")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:query')")
    public CommonResult<PageResult<SuppliesRespVO>> getSuppliesPage(@Valid SuppliesPageReqVO pageVO) {
        PageResult<SuppliesDO> pageResult = suppliesService.getSuppliesPage(pageVO);
        return success(SuppliesConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出应急物资 Excel")
    @PreAuthorize("@ss.hasPermission('emergency:supplies:export')")
    @OperateLog(type = EXPORT)
    public void exportSuppliesExcel(@Valid SuppliesExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<SuppliesDO> list = suppliesService.getSuppliesList(exportReqVO);
        // 导出 Excel
        List<SuppliesExcelVO> datas = SuppliesConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "应急物资.xls", "数据", SuppliesExcelVO.class, datas);
    }

}
