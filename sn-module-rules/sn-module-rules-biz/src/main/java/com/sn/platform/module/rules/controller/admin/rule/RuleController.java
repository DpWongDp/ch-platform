package com.sn.platform.module.rules.controller.admin.rule;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.rules.controller.admin.rule.vo.*;
import com.sn.platform.module.rules.convert.rule.RuleConvert;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.service.rule.RuleService;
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

@Tag(name = "管理后台 - 规则设置")
@RestController
@RequestMapping("/rules/rule")
@Validated
public class RuleController {

    @Resource
    private RuleService ruleService;

    @PostMapping("/create")
    @Operation(summary = "创建规则设置")
    public CommonResult<String> createRule(@Valid @RequestBody RuleCreateReqVO createReqVO) {
        return success(ruleService.createRule(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则设置")
    public CommonResult<Boolean> updateRule(@Valid @RequestBody RuleUpdateReqVO updateReqVO) {
        ruleService.updateRule(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则设置")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRule(@RequestParam("id") String id) {
        ruleService.deleteRule(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规则设置")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchRule(@RequestParam("ids") Set<String> ids) {
        ruleService.deleteBatchRule(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规则设置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<RuleRespVO> getRule(@RequestParam("id") String id) {
        RuleDO rule = ruleService.getRule(id);
        return success(RuleConvert.INSTANCE.convert(rule));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有规则设置")
    public CommonResult<List<RuleRespVO>> getAllRule() {
        List<RuleDO> list = ruleService.getAllRuleList();
        return success(RuleConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得规则设置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<RuleRespVO>> getRuleList(@RequestParam("ids") Collection<String> ids) {
        List<RuleDO> list = ruleService.getRuleList(ids);
        return success(RuleConvert.INSTANCE.convertList(list));
    }

    @OperateLog(enable = false)
    @GetMapping("/page")
    @Operation(summary = "获得规则设置分页")
    public CommonResult<PageResult<RuleRespVO>> getRulePage(@Valid RulePageReqVO pageVO) {
        PageResult<RuleDO> pageResult = ruleService.getRulePage(pageVO);
        return success(RuleConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规则设置 Excel")
    public void exportRuleExcel(@Valid RuleExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RuleDO> list = ruleService.getRuleList(exportReqVO);
        // 导出 Excel
        List<RuleExcelVO> datas = RuleConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规则设置.xls", "数据", RuleExcelVO.class, datas);
    }
    
}
