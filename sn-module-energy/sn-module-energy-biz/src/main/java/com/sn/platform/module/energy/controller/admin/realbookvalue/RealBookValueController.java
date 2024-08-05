package com.sn.platform.module.energy.controller.admin.realbookvalue;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.*;
import com.sn.platform.module.energy.convert.realbookvalue.RealBookValueConvert;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import com.sn.platform.module.energy.service.realbookvalue.RealBookValueService;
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

@Tag(name = "管理后台 - 实际产值")
@RestController
@RequestMapping("/energy/real-book-value")
@Validated
public class RealBookValueController {

    @Resource
    private RealBookValueService realBookValueService;

    @PostMapping("/create")
    @Operation(summary = "创建实际产值")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:create')")
    public CommonResult<Long> createRealBookValue(@Valid @RequestBody RealBookValueCreateReqVO createReqVO) {
        return success(realBookValueService.createRealBookValue(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新实际产值")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:update')")
    public CommonResult<Boolean> updateRealBookValue(@Valid @RequestBody RealBookValueUpdateReqVO updateReqVO) {
        realBookValueService.updateRealBookValue(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除实际产值")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:delete')")
    public CommonResult<Boolean> deleteRealBookValue(@RequestParam("id") Long id) {
        realBookValueService.deleteRealBookValue(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量实际产值")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:delete')")
    public CommonResult<Boolean> deleteBatchRealBookValue(@RequestParam("ids") Set<Long> ids) {
        realBookValueService.deleteBatchRealBookValue(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得实际产值")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:query')")
    public CommonResult<RealBookValueRespVO> getRealBookValue(@RequestParam("id") Long id) {
        RealBookValueDO realBookValue = realBookValueService.getRealBookValue(id);
        return success(RealBookValueConvert.INSTANCE.convert(realBookValue));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有实际产值")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:query')")
    public CommonResult<List<RealBookValueRespVO>> getAllRealBookValue() {
        List<RealBookValueDO> list = realBookValueService.getAllRealBookValueList();
        return success(RealBookValueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得实际产值列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:query')")
    public CommonResult<List<RealBookValueRespVO>> getRealBookValueList(@RequestParam("ids") Collection<Long> ids) {
        List<RealBookValueDO> list = realBookValueService.getRealBookValueList(ids);
        return success(RealBookValueConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得实际产值分页")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:query')")
    public CommonResult<PageResult<RealBookValueRespVO>> getRealBookValuePage(@Valid RealBookValuePageReqVO pageVO) {
        PageResult<RealBookValueDO> pageResult = realBookValueService.getRealBookValuePage(pageVO);
        return success(RealBookValueConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出实际产值 Excel")
    @PreAuthorize("@ss.hasPermission('energy:real-book-value:export')")
    @OperateLog(type = EXPORT)
    public void exportRealBookValueExcel(@Valid RealBookValueExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RealBookValueDO> list = realBookValueService.getRealBookValueList(exportReqVO);
        // 导出 Excel
        List<RealBookValueExcelVO> datas = RealBookValueConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "实际产值.xls", "数据", RealBookValueExcelVO.class, datas);
    }

}
