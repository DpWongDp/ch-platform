package com.sn.platform.module.risk.controller.admin.inspectplanbind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.*;
import com.sn.platform.module.risk.convert.inspectplanbind.InspectPlanBindConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.service.inspectplanbind.InspectPlanBindService;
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

@Tag(name = "管理后台 - 安全检查计划&检查项目关系")
@RestController
@RequestMapping("/risk/inspect-plan-bind")
@Validated
public class InspectPlanBindController {

    @Resource
    private InspectPlanBindService inspectPlanBindService;

    @PostMapping("/create")
    @Operation(summary = "创建安全检查计划&检查项目关系")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:create')")
    public CommonResult<Long> createInspectPlanBind(@Valid @RequestBody InspectPlanBindCreateReqVO createReqVO) {
        return success(inspectPlanBindService.createInspectPlanBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全检查计划&检查项目关系")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:update')")
    public CommonResult<Boolean> updateInspectPlanBind(@Valid @RequestBody InspectPlanBindUpdateReqVO updateReqVO) {
        inspectPlanBindService.updateInspectPlanBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全检查计划&检查项目关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:delete')")
    public CommonResult<Boolean> deleteInspectPlanBind(@RequestParam("id") Long id) {
        inspectPlanBindService.deleteInspectPlanBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全检查计划&检查项目关系")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:delete')")
    public CommonResult<Boolean> deleteBatchInspectPlanBind(@RequestParam("ids") Set<Long> ids) {
        inspectPlanBindService.deleteBatchInspectPlanBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全检查计划&检查项目关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:query')")
    public CommonResult<InspectPlanBindRespVO> getInspectPlanBind(@RequestParam("id") Long id) {
        InspectPlanBindDO inspectPlanBind = inspectPlanBindService.getInspectPlanBind(id);
        return success(InspectPlanBindConvert.INSTANCE.convert(inspectPlanBind));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全检查计划&检查项目关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:query')")
    public CommonResult<List<InspectPlanBindRespVO>> getInspectPlanBindList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectPlanBindDO> list = inspectPlanBindService.getInspectPlanBindList(ids);
        return success(InspectPlanBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全检查计划&检查项目关系分页")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:query')")
    public CommonResult<PageResult<InspectPlanBindRespVO>> getInspectPlanBindPage(@Valid InspectPlanBindPageReqVO pageVO) {
        PageResult<InspectPlanBindDO> pageResult = inspectPlanBindService.getInspectPlanBindPage(pageVO);
        return success(InspectPlanBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全检查计划&检查项目关系 Excel")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-bind:export')")
    @OperateLog(type = EXPORT)
    public void exportInspectPlanBindExcel(@Valid InspectPlanBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<InspectPlanBindDO> list = inspectPlanBindService.getInspectPlanBindList(exportReqVO);
        // 导出 Excel
        List<InspectPlanBindExcelVO> datas = InspectPlanBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全检查计划&检查项目关系.xls", "数据", InspectPlanBindExcelVO.class, datas);
    }

}
