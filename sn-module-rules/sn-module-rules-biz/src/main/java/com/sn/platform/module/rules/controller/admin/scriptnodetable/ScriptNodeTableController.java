package com.sn.platform.module.rules.controller.admin.scriptnodetable;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.*;
import com.sn.platform.module.rules.convert.scriptnodetable.ScriptNodeTableConvert;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import com.sn.platform.module.rules.service.scriptnodetable.ScriptNodeTableService;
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

@Tag(name = "管理后台 - 规则引擎脚本节点")
@RestController
@RequestMapping("/rules/script-node-table")
@Validated
public class ScriptNodeTableController {

    @Resource
    private ScriptNodeTableService scriptNodeTableService;

    @PostMapping("/create")
    @Operation(summary = "创建规则引擎脚本节点")
    public CommonResult<String> createScriptNodeTable(@Valid @RequestBody ScriptNodeTableCreateReqVO createReqVO) {
        return success(scriptNodeTableService.createScriptNodeTable(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则引擎脚本节点")
    public CommonResult<Boolean> updateScriptNodeTable(@Valid @RequestBody ScriptNodeTableUpdateReqVO updateReqVO) {
        scriptNodeTableService.updateScriptNodeTable(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则引擎脚本节点")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteScriptNodeTable(@RequestParam("id") String id) {
        scriptNodeTableService.deleteScriptNodeTable(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规则引擎脚本节点")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchScriptNodeTable(@RequestParam("ids") Set<String> ids) {
        scriptNodeTableService.deleteBatchScriptNodeTable(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得规则引擎脚本节点")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ScriptNodeTableRespVO> getScriptNodeTable(@RequestParam("id") String id) {
        ScriptNodeTableDO scriptNodeTable = scriptNodeTableService.getScriptNodeTable(id);
        return success(ScriptNodeTableConvert.INSTANCE.convert(scriptNodeTable));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有规则引擎脚本节点")
    public CommonResult<List<ScriptNodeTableRespVO>> getAllScriptNodeTable() {
        List<ScriptNodeTableDO> list = scriptNodeTableService.getAllScriptNodeTableList();
        return success(ScriptNodeTableConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得规则引擎脚本节点列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<ScriptNodeTableRespVO>> getScriptNodeTableList(@RequestParam("ids") Collection<String> ids) {
        List<ScriptNodeTableDO> list = scriptNodeTableService.getScriptNodeTableList(ids);
        return success(ScriptNodeTableConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得规则引擎脚本节点分页")
    public CommonResult<PageResult<ScriptNodeTableRespVO>> getScriptNodeTablePage(@Valid ScriptNodeTablePageReqVO pageVO) {
        PageResult<ScriptNodeTableDO> pageResult = scriptNodeTableService.getScriptNodeTablePage(pageVO);
        return success(ScriptNodeTableConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出规则引擎脚本节点 Excel")
    public void exportScriptNodeTableExcel(@Valid ScriptNodeTableExportReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException {
        List<ScriptNodeTableDO> list = scriptNodeTableService.getScriptNodeTableList(exportReqVO);
        // 导出 Excel
        List<ScriptNodeTableExcelVO> datas = ScriptNodeTableConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规则引擎脚本节点.xls", "数据", ScriptNodeTableExcelVO.class, datas);
    }
    
}
