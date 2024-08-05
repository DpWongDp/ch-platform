package com.sn.platform.module.risk.controller.admin.inspectplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.*;
import com.sn.platform.module.risk.convert.inspectplan.InspectPlanConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.service.inspectplan.InspectPlanService;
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

@Tag(name = "管理后台 - 安全检查计划")
@RestController
@RequestMapping("/risk/inspect-plan")
@Validated
public class InspectPlanController {

    @Resource
    private InspectPlanService inspectPlanService;
    @Resource
    private InspectPlanBindService bindService;

    @PostMapping("/enabled/{id}")
    @Operation(summary = "启用安全检查计划")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:update')")
    public CommonResult<Boolean> enabledInspectPlan(@PathVariable("id") Long id) {
        return success(inspectPlanService.enabledInspectPlan(id));
    }
    
    @PostMapping("/disable/{id}")
    @Operation(summary = "禁用安全检查计划")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:update')")
    public CommonResult<Boolean> disableInspectPlan(@PathVariable("id") Long id) {
        return success(inspectPlanService.disableInspectPlan(id));
    }


    @PostMapping("/create")
    @Operation(summary = "创建安全检查计划")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:create')")
    public CommonResult<Long> createInspectPlan(@Valid @RequestBody InspectPlanCreateReqVO createReqVO) {
        return success(inspectPlanService.createInspectPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全检查计划")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:update')")
    public CommonResult<Boolean> updateInspectPlan(@Valid @RequestBody InspectPlanUpdateReqVO updateReqVO) {
        inspectPlanService.updateInspectPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全检查计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:delete')")
    public CommonResult<Boolean> deleteInspectPlan(@RequestParam("id") Long id) {
        inspectPlanService.deleteInspectPlan(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全检查计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:delete')")
    public CommonResult<Boolean> deleteBatchInspectPlan(@RequestParam("ids") Set<Long> ids) {
        inspectPlanService.deleteBatchInspectPlan(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全检查计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:query')")
    public CommonResult<InspectPlanRespVO> getInspectPlan(@RequestParam("id") Long id) {
        InspectPlanDO inspectPlan = inspectPlanService.getInspectPlan(id);
        InspectPlanRespVO result = InspectPlanConvert.INSTANCE.convert(inspectPlan);
        // 重写 projectIds
        result.setProjectIds(bindService.generateProjectIdsByPlanId(result.getId()));
        return success(result);
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有安全检查计划")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:query')")
    public CommonResult<List<InspectPlanRespVO>> getAllInspectPlan() {
        List<InspectPlanDO> list = inspectPlanService.getInspectPlanList(new InspectPlanExportReqVO());
        List<InspectPlanRespVO> resultList = InspectPlanConvert.INSTANCE.convertList(list);
        // 重写 projectIds
        resultList.forEach(respVO -> respVO.setProjectIds(bindService.generateProjectIdsByPlanId(respVO.getId())));
        return success(resultList);
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全检查计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:query')")
    public CommonResult<List<InspectPlanRespVO>> getInspectPlanList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectPlanDO> list = inspectPlanService.getInspectPlanList(ids);
        List<InspectPlanRespVO> resultList = InspectPlanConvert.INSTANCE.convertList(list);
        // 重写 projectIds
        resultList.forEach(respVO -> respVO.setProjectIds(bindService.generateProjectIdsByPlanId(respVO.getId())));
        return success(resultList);
    }

    @PostMapping("/page")
    @Operation(summary = "获得安全检查计划分页")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:query')")
    public CommonResult<PageResult<InspectPlanRespVO>> getInspectPlanPage(
            @RequestBody @Valid InspectPlanPageReqVO pageVO) {
        PageResult<InspectPlanDO> pageResult = inspectPlanService.getInspectPlanPage(pageVO);
        return success(InspectPlanConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全检查计划 Excel")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportInspectPlanExcel(@Valid InspectPlanExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<InspectPlanDO> list = inspectPlanService.getInspectPlanList(exportReqVO);
        // 导出 Excel
        List<InspectPlanExcelVO> datas = InspectPlanConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全检查计划.xls", "数据", InspectPlanExcelVO.class, datas);
    }

    
}
