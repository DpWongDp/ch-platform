package com.sn.platform.module.rules.controller.admin.ruleconfig;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleRespVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.*;
import com.sn.platform.module.rules.convert.ruleconfig.RuleConfigConvert;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import com.sn.platform.module.rules.service.ruleconfig.RuleConfigService;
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

@Tag(name = "管理后台 - 告警规则配置")
@RestController
@RequestMapping("/rules/rule-config")
@Validated
public class RuleConfigController {

    @Resource
    private RuleConfigService ruleConfigService;
    
    @GetMapping("/rules/get")
    @Operation(summary = "通过配置ID获得告警规则列表")
    @Parameter(name = "configId", description = "配置ID", required = true, example = "1024")
    public CommonResult<List<RuleRespVO>> getRulesById(String configId) {
        return success(ruleConfigService.getRulesById(configId));
    }
    
    @PostMapping("/config")
    @Operation(summary = "绑定告警规则配置")
    public CommonResult<List<String>> bindRuleConfig(@Valid @RequestBody RuleConfigBindReqVO bindReqVO) {
        return success(ruleConfigService.bindRuleConfig(bindReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建告警规则配置")
    public CommonResult<String> createRuleConfig(@Valid @RequestBody RuleConfigCreateReqVO createReqVO) {
        return success(ruleConfigService.createRuleConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警规则配置")
    public CommonResult<Boolean> updateRuleConfig(@Valid @RequestBody RuleConfigUpdateReqVO updateReqVO) {
        ruleConfigService.updateRuleConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警规则配置")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRuleConfig(@RequestParam("id") String id) {
        ruleConfigService.deleteRuleConfig(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量告警规则配置")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchRuleConfig(@RequestParam("ids") Set<String> ids) {
        ruleConfigService.deleteBatchRuleConfig(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警规则配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<RuleConfigRespVO> getRuleConfig(@RequestParam("id") String id) {
        RuleConfigDO ruleConfig = ruleConfigService.getRuleConfig(id);
        return success(RuleConfigConvert.INSTANCE.convert(ruleConfig));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有告警规则配置")
    public CommonResult<List<RuleConfigRespVO>> getAllRuleConfig() {
        List<RuleConfigDO> list = ruleConfigService.getAllRuleConfigList();
        return success(RuleConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得告警规则配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<RuleConfigRespVO>> getRuleConfigList(@RequestParam("ids") Collection<String> ids) {
        List<RuleConfigDO> list = ruleConfigService.getRuleConfigList(ids);
        return success(RuleConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警规则配置分页")
    public CommonResult<PageResult<RuleConfigRespVO>> getRuleConfigPage(@Valid RuleConfigPageReqVO pageVO) {
        PageResult<RuleConfigDO> pageResult = ruleConfigService.getRuleConfigPage(pageVO);
        return success(RuleConfigConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警规则配置 Excel")
    public void exportRuleConfigExcel(@Valid RuleConfigExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RuleConfigDO> list = ruleConfigService.getRuleConfigList(exportReqVO);
        // 导出 Excel
        List<RuleConfigExcelVO> datas = RuleConfigConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "告警规则配置.xls", "数据", RuleConfigExcelVO.class, datas);
    }

}
