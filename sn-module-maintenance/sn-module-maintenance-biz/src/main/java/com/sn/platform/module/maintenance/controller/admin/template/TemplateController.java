package com.sn.platform.module.maintenance.controller.admin.template;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.template.vo.*;
import com.sn.platform.module.maintenance.convert.template.TemplateConvert;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import com.sn.platform.module.maintenance.service.template.TemplateService;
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

@Tag(name = "管理后台 -保养管理 - 保养标准配置")
@RestController
@RequestMapping("/maintenance/template")
@Validated
public class TemplateController {

    @Resource
    private TemplateService templateService;

    @PostMapping("/create")
    @Operation(summary = "创建保养标准配置")
    @PreAuthorize("@ss.hasPermission('maintenance:template:create')")
    public CommonResult<Long> createTemplate(@Valid @RequestBody TemplateCreateReqVO createReqVO) {
        return success(templateService.createTemplate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养标准配置")
    @PreAuthorize("@ss.hasPermission('maintenance:template:update')")
    public CommonResult<Boolean> updateTemplate(@Valid @RequestBody TemplateUpdateReqVO updateReqVO) {
        templateService.updateTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养标准配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template:delete')")
    public CommonResult<Boolean> deleteTemplate(@RequestParam("id") Long id) {
        templateService.deleteTemplate(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量保养标准配置")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template:delete')")
    public CommonResult<Boolean> deleteBatchTemplate(@RequestParam("ids") Set<Long> ids) {
        templateService.deleteBatchTemplate(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养标准配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:template:query')")
    public CommonResult<TemplateRespVO> getTemplate(@RequestParam("id") Long id) {
        TemplateDO template = templateService.getTemplate(id);
        return success(TemplateConvert.INSTANCE.convert(template));
    }

    @GetMapping("/list")
    @Operation(summary = "获得保养标准配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:template:query')")
    public CommonResult<List<TemplateRespVO>> getTemplateList(@RequestParam("ids") Collection<Long> ids) {
        List<TemplateDO> list = templateService.getTemplateList(ids);
        return success(TemplateConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养标准配置分页")
    @PreAuthorize("@ss.hasPermission('maintenance:template:query')")
    public CommonResult<PageResult<TemplateRespVO>> getTemplatePage(@Valid TemplatePageReqVO pageVO) {
        PageResult<TemplateDO> pageResult = templateService.getTemplatePage(pageVO);
        return success(TemplateConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养标准配置Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:template:export')")
    @OperateLog(type = EXPORT)
    public void exportTemplateExcel(@Valid TemplateExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TemplateDO> list = templateService.getTemplateList(exportReqVO);
        // 导出 Excel
        List<TemplateExcelVO> datas = TemplateConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "维保标准配置.xls", "数据", TemplateExcelVO.class, datas);
    }
    @GetMapping("/getInfoByDeviceId")
    @Operation(summary = "根据设备id获得保养标准配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:template:query')")
    public CommonResult<TemplateRespVO> getInfoByDeviceId(@RequestParam("id") String id) {
        TemplateDO template = templateService.getInfoByDeviceId(id);
        return success(TemplateConvert.INSTANCE.convert(template));
    }
}
