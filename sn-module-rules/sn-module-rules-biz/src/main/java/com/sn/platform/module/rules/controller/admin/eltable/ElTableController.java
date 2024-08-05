package com.sn.platform.module.rules.controller.admin.eltable;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.eltable.vo.*;
import com.sn.platform.module.rules.convert.eltable.ElTableConvert;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import com.sn.platform.module.rules.service.eltable.ElTableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 规格引擎EL表达式")
@RestController
@RequestMapping("/rules/el-table")
@Validated
public class ElTableController {

    @Resource
    private ElTableService elTableService;

    @PostMapping("/create")
    @Operation(summary = "创建规格引擎EL表达式")
    public CommonResult<String> createElTable(@Valid @RequestBody ElTableCreateReqVO createReqVO) {
        return success(elTableService.createElTable(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规格引擎EL表达式")
    public CommonResult<Boolean> updateElTable(@Valid @RequestBody ElTableUpdateReqVO updateReqVO) {
        elTableService.updateElTable(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规格引擎EL表达式")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteElTable(@RequestParam("id") String id) {
        elTableService.deleteElTable(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规格引擎EL表达式")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchElTable(@RequestParam("ids") Set<String> ids) {
        elTableService.deleteBatchElTable(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规格引擎EL表达式")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ElTableRespVO> getElTable(@RequestParam("id") String id) {
        ElTableDO elTable = elTableService.getElTable(id);
        return success(ElTableConvert.INSTANCE.convert(elTable));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有规格引擎EL表达式")
    public CommonResult<List<ElTableRespVO>> getAllElTable() {
        List<ElTableDO> list = elTableService.getAllElTableList();
        return success(ElTableConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得规格引擎EL表达式列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<ElTableRespVO>> getElTableList(@RequestParam("ids") Collection<String> ids) {
        List<ElTableDO> list = elTableService.getElTableList(ids);
        return success(ElTableConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得规格引擎EL表达式分页")
    public CommonResult<PageResult<ElTableRespVO>> getElTablePage(@Valid ElTablePageReqVO pageVO) {
        PageResult<ElTableDO> pageResult = elTableService.getElTablePage(pageVO);
        return success(ElTableConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规格引擎EL表达式 Excel")
    public void exportElTableExcel(@Valid ElTableExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ElTableDO> list = elTableService.getElTableList(exportReqVO);
        // 导出 Excel
        List<ElTableExcelVO> datas = ElTableConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规格引擎EL表达式.xls", "数据", ElTableExcelVO.class, datas);
    }

}
