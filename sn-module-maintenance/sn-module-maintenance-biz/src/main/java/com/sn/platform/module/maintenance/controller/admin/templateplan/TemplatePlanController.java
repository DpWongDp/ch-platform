package com.sn.platform.module.maintenance.controller.admin.templateplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.*;
import com.sn.platform.module.maintenance.convert.templateplan.TemplatePlanConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import com.sn.platform.module.maintenance.service.templateplan.TemplatePlanService;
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

@Tag(name = "管理后台-保养管理 - 保养计划")
@RestController
@RequestMapping("/maintenance/template-plan")
@Validated
public class TemplatePlanController {

    @Resource
    private TemplatePlanService templatePlanService;

    @PostMapping("/create")
    @Operation(summary = "创建保养计划")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:create')")
    public CommonResult<Long> createTemplatePlan(@Valid @RequestBody TemplatePlanCreateReqVO createReqVO) {
        return success(templatePlanService.createPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新保养计划")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:update')")
    public CommonResult<Boolean> updateTemplatePlan(@Valid @RequestBody TemplatePlanUpdateReqVO updateReqVO) {
        templatePlanService.updateTemplatePlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除保养计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:delete')")
    public CommonResult<Boolean> deleteTemplatePlan(@RequestParam("id") Long id) {
        templatePlanService.deleteTemplatePlan(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量保养计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:delete')")
    public CommonResult<Boolean> deleteBatchTemplatePlan(@RequestParam("ids") Set<Long> ids) {
        templatePlanService.deleteBatchTemplatePlan(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得保养计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:query')")
    public CommonResult<TemplatePlanRespVO> getTemplatePlan(@RequestParam("id") Long id) {
        TemplatePlanDO templatePlan = templatePlanService.getTemplatePlan(id);
        return success(TemplatePlanConvert.INSTANCE.convert(templatePlan));
    }

    @GetMapping("/list")
    @Operation(summary = "获得保养计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:query')")
    public CommonResult<List<TemplatePlanRespVO>> getTemplatePlanList(@RequestParam("ids") Collection<Long> ids) {
        List<TemplatePlanDO> list = templatePlanService.getTemplatePlanList(ids);
        return success(TemplatePlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得保养计划分页")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:query')")
    public CommonResult<PageResult<TemplatePlanRespVO>> getTemplatePlanPage(@Valid TemplatePlanPageReqVO pageVO) {
        PageResult<TemplatePlanDO> pageResult = templatePlanService.getTemplatePlanPage(pageVO);
        return success(TemplatePlanConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出保养计划 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportTemplatePlanExcel(@Valid TemplatePlanExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TemplatePlanDO> list = templatePlanService.getTemplatePlanList(exportReqVO);
        // 导出 Excel
        List<TemplatePlanExcelVO> datas = TemplatePlanConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "保养计划.xls", "数据", TemplatePlanExcelVO.class, datas);
    }
    @GetMapping("/updateStatusById")
    @Operation(summary = "启停保养计划状态(0:停止,1:启动)")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:update')")
    public CommonResult<Boolean> updateStatusById(@Valid Integer status,Long id) {
        templatePlanService.updateStatusById(status, id);
        return success(true);
    }

}
