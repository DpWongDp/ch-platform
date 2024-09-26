package com.sn.platform.module.linkage.controller.admin.rulesaction;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionRespVO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import com.sn.platform.module.linkage.service.rulesaction.LinkageRulesActionService;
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

@Tag(name = "管理后台 - 设备联动动作执行")
@RestController
@RequestMapping("/linkage/rules/action")
@Validated
public class LinkageRulesActionController {

    @Resource
    private LinkageRulesActionService linkageRulesActionService;

    @PostMapping("/create")
    @Operation(summary = "创建设备联动动作执行")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:create')")
    public CommonResult<Long> createLinkageRulesAction(@Valid @RequestBody LinkageRulesActionSaveReqVO createReqVO) {
        return success(linkageRulesActionService.createLinkageRulesAction(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备联动动作执行")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:update')")
    public CommonResult<Boolean> updateLinkageRulesAction(@Valid @RequestBody LinkageRulesActionSaveReqVO updateReqVO) {
        linkageRulesActionService.updateLinkageRulesAction(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备联动动作执行")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:delete')")
    public CommonResult<Boolean> deleteLinkageRulesAction(@RequestParam("id") Long id) {
        linkageRulesActionService.deleteLinkageRulesAction(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备联动动作执行")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:query')")
    public CommonResult<LinkageRulesActionRespVO> getLinkageRulesAction(@RequestParam("id") Long id) {
        LinkageRulesActionDO linkageRulesAction = linkageRulesActionService.getLinkageRulesAction(id);
        return success(BeanUtils.toBean(linkageRulesAction, LinkageRulesActionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备联动动作执行分页")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:query')")
    public CommonResult<PageResult<LinkageRulesActionRespVO>> getLinkageRulesActionPage(@Valid LinkageRulesActionPageReqVO pageReqVO) {
        PageResult<LinkageRulesActionDO> pageResult = linkageRulesActionService.getLinkageRulesActionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LinkageRulesActionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备联动动作执行 Excel")
    @PreAuthorize("@ss.hasPermission('el:linkage-rules-action:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLinkageRulesActionExcel(@Valid LinkageRulesActionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LinkageRulesActionDO> list = linkageRulesActionService.getLinkageRulesActionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "设备联动动作执行.xls", "数据", LinkageRulesActionRespVO.class,
                        BeanUtils.toBean(list, LinkageRulesActionRespVO.class));
    }

}