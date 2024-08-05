package com.sn.platform.module.rules.controller.admin.configrulebind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.*;
import com.sn.platform.module.rules.convert.configrulebind.ConfigRuleBindConvert;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import com.sn.platform.module.rules.service.configrulebind.ConfigRuleBindService;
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

@Tag(name = "管理后台 - 规则配置和规则参数关系")
@RestController
@RequestMapping("/rules/config-rule-bind")
@Validated
public class ConfigRuleBindController {

    @Resource
    private ConfigRuleBindService configRuleBindService;
    
    @PostMapping("/binding")
    @Operation(summary = "绑定规则配置和规则参数关系")
    public CommonResult<String> bindRuleConfigRule(@Valid @RequestBody ConfigRuleBindsCreateReqVO createReqVO) {
        return success(configRuleBindService.bindRuleConfigRule(createReqVO));
    }
    
    @PostMapping("/create")
    @Operation(summary = "创建规则配置和规则参数关系")
    public CommonResult<String> createConfigRuleBind(@Valid @RequestBody ConfigRuleBindCreateReqVO createReqVO) {
        return success(configRuleBindService.createConfigRuleBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则配置和规则参数关系")
    public CommonResult<Boolean> updateConfigRuleBind(@Valid @RequestBody ConfigRuleBindUpdateReqVO updateReqVO) {
        configRuleBindService.updateConfigRuleBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则配置和规则参数关系")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteConfigRuleBind(@RequestParam("id") String id) {
        configRuleBindService.deleteConfigRuleBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规则配置和规则参数关系")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchConfigRuleBind(@RequestParam("ids") Set<String> ids) {
        configRuleBindService.deleteBatchConfigRuleBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规则配置和规则参数关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<ConfigRuleBindRespVO> getConfigRuleBind(@RequestParam("id") String id) {
        ConfigRuleBindDO configRuleBind = configRuleBindService.getConfigRuleBind(id);
        return success(ConfigRuleBindConvert.INSTANCE.convert(configRuleBind));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有规则配置和规则参数关系")
    public CommonResult<List<ConfigRuleBindRespVO>> getAllConfigRuleBind() {
        List<ConfigRuleBindDO> list = configRuleBindService.getAllConfigRuleBindList();
        return success(ConfigRuleBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得规则配置和规则参数关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<ConfigRuleBindRespVO>> getConfigRuleBindList(@RequestParam("ids") Collection<String> ids) {
        List<ConfigRuleBindDO> list = configRuleBindService.getConfigRuleBindList(ids);
        return success(ConfigRuleBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得规则配置和规则参数关系分页")
    public CommonResult<PageResult<ConfigRuleBindRespVO>> getConfigRuleBindPage(@Valid ConfigRuleBindPageReqVO pageVO) {
        PageResult<ConfigRuleBindDO> pageResult = configRuleBindService.getConfigRuleBindPage(pageVO);
        return success(ConfigRuleBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规则配置和规则参数关系 Excel")
    public void exportConfigRuleBindExcel(@Valid ConfigRuleBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ConfigRuleBindDO> list = configRuleBindService.getConfigRuleBindList(exportReqVO);
        // 导出 Excel
        List<ConfigRuleBindExcelVO> datas = ConfigRuleBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规则配置和规则参数关系.xls", "数据", ConfigRuleBindExcelVO.class, datas);
    }

}
