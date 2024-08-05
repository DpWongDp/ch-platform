package com.sn.platform.module.energy.controller.admin.standard;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.standard.vo.*;
import com.sn.platform.module.energy.convert.standard.StandardConvert;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.service.standard.StandardService;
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

@Tag(name = "管理后台 - 基准值配置")
@RestController
@RequestMapping("/energy/standard")
@Validated
public class StandardController {

    @Resource
    private StandardService standardService;

    @PostMapping("/create")
    @Operation(summary = "创建基准值配置")
    @PreAuthorize("@ss.hasPermission('energy:standard:create')")
    public CommonResult<Long> createStandard(@Valid @RequestBody StandardCreateReqVO createReqVO) {
        return success(standardService.createStandard(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新基准值配置")
    @PreAuthorize("@ss.hasPermission('energy:standard:update')")
    public CommonResult<Boolean> updateStandard(@Valid @RequestBody StandardUpdateReqVO updateReqVO) {
        standardService.updateStandard(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除基准值配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:standard:delete')")
    public CommonResult<Boolean> deleteStandard(@RequestParam("id") Long id) {
        standardService.deleteStandard(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量基准值配置")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:standard:delete')")
    public CommonResult<Boolean> deleteBatchStandard(@RequestParam("ids") Set<Long> ids) {
        standardService.deleteBatchStandard(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得基准值配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:standard:query')")
    public CommonResult<StandardRespVO> getStandard(@RequestParam("id") Long id) {
        StandardDO standard = standardService.getStandard(id);
        return success(StandardConvert.INSTANCE.convert(standard));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有基准值配置")
    @PreAuthorize("@ss.hasPermission('energy:standard:query')")
    public CommonResult<List<StandardRespVO>> getAllStandard() {
        List<StandardDO> list = standardService.getAllStandardList();
        return success(StandardConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得基准值配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:standard:query')")
    public CommonResult<List<StandardRespVO>> getStandardList(@RequestParam("ids") Collection<Long> ids) {
        List<StandardDO> list = standardService.getStandardList(ids);
        return success(StandardConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得基准值配置分页")
    @PreAuthorize("@ss.hasPermission('energy:standard:query')")
    public CommonResult<PageResult<StandardRespVO>> getStandardPage(@Valid StandardPageReqVO pageVO) {
        PageResult<StandardDO> pageResult = standardService.getStandardPage(pageVO);
        return success(StandardConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出基准值配置 Excel")
    @PreAuthorize("@ss.hasPermission('energy:standard:export')")
    @OperateLog(type = EXPORT)
    public void exportStandardExcel(@Valid StandardExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<StandardDO> list = standardService.getStandardList(exportReqVO);
        // 导出 Excel
        List<StandardExcelVO> datas = StandardConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "基准值配置.xls", "数据", StandardExcelVO.class, datas);
    }

}
