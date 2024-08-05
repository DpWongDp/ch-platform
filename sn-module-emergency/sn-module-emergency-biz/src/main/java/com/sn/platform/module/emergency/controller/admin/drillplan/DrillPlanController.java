package com.sn.platform.module.emergency.controller.admin.drillplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.*;
import com.sn.platform.module.emergency.convert.drillplan.DrillPlanConvert;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import com.sn.platform.module.emergency.service.drillplan.DrillPlanService;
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

@Tag(name = "管理后台 - 应急演练计划管理")
@RestController
@RequestMapping("/emergency/drill-plan")
@Validated
public class DrillPlanController {

    @Resource
    private DrillPlanService drillPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建应急演练计划管理")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:create')")
    public CommonResult<Long> createDrillPlan(@Valid @RequestBody DrillPlanCreateReqVO createReqVO) {
        return success(drillPlanService.createDrillPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新应急演练计划管理")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:update')")
    public CommonResult<Boolean> updateDrillPlan(@Valid @RequestBody DrillPlanUpdateReqVO updateReqVO) {
        drillPlanService.updateDrillPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除应急演练计划管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:delete')")
    public CommonResult<Boolean> deleteDrillPlan(@RequestParam("id") Long id) {
        drillPlanService.deleteDrillPlan(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量应急演练计划管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:delete')")
    public CommonResult<Boolean> deleteBatchDrillPlan(@RequestParam("ids") Set<Long> ids) {
        drillPlanService.deleteBatchDrillPlan(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得应急演练计划管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:query')")
    public CommonResult<DrillPlanRespVO> getDrillPlan(@RequestParam("id") Long id) {
        DrillPlanDO drillPlan = drillPlanService.getDrillPlan(id);
        return success(DrillPlanConvert.INSTANCE.convert(drillPlan));
    }

    @GetMapping("/list")
    @Operation(summary = "获得应急演练计划管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:query')")
    public CommonResult<List<DrillPlanRespVO>> getDrillPlanList(@RequestParam("ids") Collection<Long> ids) {
        List<DrillPlanDO> list = drillPlanService.getDrillPlanList(ids);
        return success(DrillPlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得应急演练计划管理分页")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:query')")
    public CommonResult<PageResult<DrillPlanRespVO>> getDrillPlanPage(@Valid DrillPlanPageReqVO pageVO) {
        PageResult<DrillPlanDO> pageResult = drillPlanService.getDrillPlanPage(pageVO);
        return success(DrillPlanConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出应急演练计划管理 Excel")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:export')")
    @OperateLog(type = EXPORT)
    public void exportDrillPlanExcel(@Valid DrillPlanExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DrillPlanDO> list = drillPlanService.getDrillPlanList(exportReqVO);
        // 导出 Excel
        List<DrillPlanExcelVO> datas = DrillPlanConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "应急演练计划管理.xls", "数据", DrillPlanExcelVO.class, datas);
    }
    @GetMapping("/info")
    @Operation(summary = "获得应急演练计划首页统计")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:query')")
    public CommonResult<DrillPlanCountRespVO> getDrillPlanInfo(@Valid DrillPlanExportReqVO exportReqVO) {
        //已筛选 100 项    未发布 90 项，已发布 10 项，历史累计 900 项
        DrillPlanCountRespVO drillPlanCountRespVO=drillPlanService.getDrillPlanInfo(exportReqVO);
        return success(drillPlanCountRespVO);
    }
}
