package com.sn.platform.module.linkage.controller.admin.rules;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesRespVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesSaveReqVO;
import com.sn.platform.module.linkage.service.rules.LinkageRulesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 规则")
@RestController
@RequestMapping("/linkage/rules")
@Validated
public class LinkageRulesController {

    @Resource
    private LinkageRulesService linkageRulesService;

    @PostMapping("/create")
    @Operation(summary = "创建规则")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:create')")
    public CommonResult<Long> createLinkageRules(@Valid @RequestBody LinkageRulesSaveReqVO createReqVO) {
        return success(linkageRulesService.createLinkageRules(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:update')")
    public CommonResult<Boolean> updateLinkageRules(@Valid @RequestBody LinkageRulesSaveReqVO updateReqVO) {
        linkageRulesService.updateLinkageRules(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:delete')")
    public CommonResult<Boolean> deleteLinkageRules(@RequestParam("id") Long id) {
        linkageRulesService.deleteLinkageRules(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规则")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:query')")
    public CommonResult<LinkageRulesRespVO> getLinkageRules(@RequestParam("id") Long id) {
        LinkageRulesRespVO linkageRules = linkageRulesService.getLinkageRules(id);
        return success(linkageRules);
    }

    @GetMapping("/page")
    @Operation(summary = "获得规则分页")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:query')")
    public CommonResult<PageResult<LinkageRulesRespVO>> getLinkageRulesPage(@Valid LinkageRulesPageReqVO pageReqVO) {
        PageResult<LinkageRulesRespVO> pageResult = linkageRulesService.getLinkageRulesPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规则 Excel")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLinkageRulesExcel(@Valid LinkageRulesPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LinkageRulesRespVO> list = linkageRulesService.getLinkageRulesPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "规则.xls", "数据", LinkageRulesRespVO.class,
                        BeanUtils.toBean(list, LinkageRulesRespVO.class));
    }

    @GetMapping("/action/{id}/")
    @Operation(summary = "一键全开/全关")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules:control')")
    @Parameter(name = "action", description = "动作true开/false关", required = true, example = "1024")
    public CommonResult<Boolean> actionForRules(@PathVariable("id") Long id, @RequestParam("action") Boolean action) {
        linkageRulesService.actionForRules(id, action);
        return success(true);
    }

}