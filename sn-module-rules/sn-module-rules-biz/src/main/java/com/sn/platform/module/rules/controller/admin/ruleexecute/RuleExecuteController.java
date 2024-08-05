package com.sn.platform.module.rules.controller.admin.ruleexecute;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.*;
import com.sn.platform.module.rules.convert.ruleexecute.RuleExecuteConvert;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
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

@Tag(name = "管理后台 - 规则配置执行记录")
@RestController
@RequestMapping("/rules/rule-execute")
@Validated
public class RuleExecuteController {
    
    @Resource
    private RuleExecuteService ruleExecuteService;
    
    @PostMapping("/create")
    @Operation(summary = "创建规则配置执行记录")
    public CommonResult<String> createRuleExecute(@Valid @RequestBody RuleExecuteCreateReqVO createReqVO) {
        return success(ruleExecuteService.createRuleExecute(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "更新规则配置执行记录")
    public CommonResult<Boolean> updateRuleExecute(@Valid @RequestBody RuleExecuteUpdateReqVO updateReqVO) {
        ruleExecuteService.updateRuleExecute(updateReqVO);
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除规则配置执行记录")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRuleExecute(@RequestParam("id") String id) {
        ruleExecuteService.deleteRuleExecute(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规则配置执行记录")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchRuleExecute(@RequestParam("ids") Set<String> ids) {
        ruleExecuteService.deleteBatchRuleExecute(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得规则配置执行记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<RuleExecuteRespVO> getRuleExecute(@RequestParam("id") String id) {
        RuleExecuteDO ruleExecute = ruleExecuteService.getRuleExecute(id);
        return success(RuleExecuteConvert.INSTANCE.convert(ruleExecute));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有规则配置执行记录")
    public CommonResult<List<RuleExecuteRespVO>> getAllRuleExecute() {
        List<RuleExecuteDO> list = ruleExecuteService.getAllRuleExecuteList();
        return success(RuleExecuteConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得规则配置执行记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<RuleExecuteRespVO>> getRuleExecuteList(@RequestParam("ids") Collection<String> ids) {
        List<RuleExecuteDO> list = ruleExecuteService.getRuleExecuteList(ids);
        return success(RuleExecuteConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得规则配置执行记录分页")
    public CommonResult<PageResult<RuleExecuteRespVO>> getRuleExecutePage(@Valid RuleExecutePageReqVO pageVO) {
        PageResult<RuleExecuteDO> pageResult = ruleExecuteService.getRuleExecutePage(pageVO);
        return success(RuleExecuteConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出规则配置执行记录 Excel")
    public void exportRuleExecuteExcel(@Valid RuleExecuteExportReqVO exportReqVO,
                                       HttpServletResponse response) throws IOException {
        List<RuleExecuteDO> list = ruleExecuteService.getRuleExecuteList(exportReqVO);
        // 导出 Excel
        List<RuleExecuteExcelVO> datas = RuleExecuteConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规则配置执行记录.xls", "数据", RuleExecuteExcelVO.class, datas);
    }
    
}
