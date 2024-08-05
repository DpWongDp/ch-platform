package com.sn.platform.module.risk.controller.admin.inspectplanjob;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.*;
import com.sn.platform.module.risk.convert.inspectplanjob.InspectPlanJobConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import com.sn.platform.module.risk.service.inspectplanjob.InspectPlanJobService;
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

@Tag(name = "管理后台 - 检查计划定时任务")
@RestController
@RequestMapping("/risk/inspect-plan-job")
@Validated
public class InspectPlanJobController {

    @Resource
    private InspectPlanJobService inspectPlanJobService;

    @PostMapping("/create")
    @Operation(summary = "创建检查计划定时任务")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:create')")
    public CommonResult<Long> createInspectPlanJob(@Valid @RequestBody InspectPlanJobCreateReqVO createReqVO) {
        return success(inspectPlanJobService.createInspectPlanJob(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新检查计划定时任务")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:update')")
    public CommonResult<Boolean> updateInspectPlanJob(@Valid @RequestBody InspectPlanJobUpdateReqVO updateReqVO) {
        inspectPlanJobService.updateInspectPlanJob(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除检查计划定时任务")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:delete')")
    public CommonResult<Boolean> deleteInspectPlanJob(@RequestParam("id") Long id) {
        inspectPlanJobService.deleteInspectPlanJob(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量检查计划定时任务")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:delete')")
    public CommonResult<Boolean> deleteBatchInspectPlanJob(@RequestParam("ids") Set<Long> ids) {
        inspectPlanJobService.deleteBatchInspectPlanJob(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得检查计划定时任务")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:query')")
    public CommonResult<InspectPlanJobRespVO> getInspectPlanJob(@RequestParam("id") Long id) {
        InspectPlanJobDO inspectPlanJob = inspectPlanJobService.getInspectPlanJob(id);
        return success(InspectPlanJobConvert.INSTANCE.convert(inspectPlanJob));
    }

    @GetMapping("/list")
    @Operation(summary = "获得检查计划定时任务列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:query')")
    public CommonResult<List<InspectPlanJobRespVO>> getInspectPlanJobList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectPlanJobDO> list = inspectPlanJobService.getInspectPlanJobList(ids);
        return success(InspectPlanJobConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得检查计划定时任务分页")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:query')")
    public CommonResult<PageResult<InspectPlanJobRespVO>> getInspectPlanJobPage(@Valid InspectPlanJobPageReqVO pageVO) {
        PageResult<InspectPlanJobDO> pageResult = inspectPlanJobService.getInspectPlanJobPage(pageVO);
        return success(InspectPlanJobConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出检查计划定时任务 Excel")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-job:export')")
    @OperateLog(type = EXPORT)
    public void exportInspectPlanJobExcel(@Valid InspectPlanJobExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<InspectPlanJobDO> list = inspectPlanJobService.getInspectPlanJobList(exportReqVO);
        // 导出 Excel
        List<InspectPlanJobExcelVO> datas = InspectPlanJobConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "检查计划定时任务.xls", "数据", InspectPlanJobExcelVO.class, datas);
    }

}
