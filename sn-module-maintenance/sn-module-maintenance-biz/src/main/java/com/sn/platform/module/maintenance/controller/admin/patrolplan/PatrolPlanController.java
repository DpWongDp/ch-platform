package com.sn.platform.module.maintenance.controller.admin.patrolplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.*;
import com.sn.platform.module.maintenance.convert.patrolplan.PatrolPlanConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import com.sn.platform.module.maintenance.service.patrolplan.PatrolPlanService;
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

@Tag(name = "管理后台 -巡检管理 -巡检计划")
@RestController
@RequestMapping("/maintenance/patrol-plan")
@Validated
public class PatrolPlanController {

    @Resource
    private PatrolPlanService patrolPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建巡检计划")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:create')")
    public CommonResult<Long> createPatrolPlan(@Valid @RequestBody PatrolPlanCreateReqVO createReqVO) {
        return success(patrolPlanService.createPatrolPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新巡检计划")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:update')")
    public CommonResult<Boolean> updatePatrolPlan(@Valid @RequestBody PatrolPlanUpdateReqVO updateReqVO) {
        patrolPlanService.updatePatrolPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除巡检计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:delete')")
    public CommonResult<Boolean> deletePatrolPlan(@RequestParam("id") Long id) {
        patrolPlanService.deletePatrolPlan(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量巡检计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:delete')")
    public CommonResult<Boolean> deleteBatchPatrolPlan(@RequestParam("ids") Set<Long> ids) {
        patrolPlanService.deleteBatchPatrolPlan(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得巡检计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:query')")
    public CommonResult<PatrolPlanRespVO> getPatrolPlan(@RequestParam("id") Long id) {
        PatrolPlanDO patrolPlan = patrolPlanService.getPatrolPlan(id);
        return success(PatrolPlanConvert.INSTANCE.convert(patrolPlan));
    }

    @GetMapping("/list")
    @Operation(summary = "获得巡检计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:query')")
    public CommonResult<List<PatrolPlanRespVO>> getPatrolPlanList(@RequestParam("ids") Collection<Long> ids) {
        List<PatrolPlanDO> list = patrolPlanService.getPatrolPlanList(ids);
        return success(PatrolPlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得巡检计划分页")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:query')")
    public CommonResult<PageResult<PatrolPlanRespVO>> getPatrolPlanPage(@Valid PatrolPlanPageReqVO pageVO) {
        PageResult<PatrolPlanDO> pageResult = patrolPlanService.getPatrolPlanPage(pageVO);
        return success(PatrolPlanConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出巡检计划 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportPatrolPlanExcel(@Valid PatrolPlanExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<PatrolPlanDO> list = patrolPlanService.getPatrolPlanList(exportReqVO);
        // 导出 Excel
        List<PatrolPlanExcelVO> datas = PatrolPlanConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "巡检计划.xls", "数据", PatrolPlanExcelVO.class, datas);
    }
    @GetMapping("/updateStatusById")
    @Operation(summary = "启停保养计划状态(0:停止,1:启动)")
    @PreAuthorize("@ss.hasPermission('maintenance:template-plan:update')")
    public CommonResult<Boolean> updateStatusById(@Valid Integer status,Long id) {
        patrolPlanService.updateStatusById(status, id);
        return success(true);
    }
}
