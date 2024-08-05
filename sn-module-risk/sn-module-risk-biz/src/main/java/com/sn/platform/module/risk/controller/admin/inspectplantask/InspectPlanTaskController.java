package com.sn.platform.module.risk.controller.admin.inspectplantask;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.*;
import com.sn.platform.module.risk.convert.inspectplantask.InspectPlanTaskConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import com.sn.platform.module.risk.service.inspectplantask.InspectPlanTaskService;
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

@Tag(name = "管理后台 - 检查计划任务")
@RestController
@RequestMapping("/risk/inspect-plan-task")
@Validated
public class InspectPlanTaskController {

    @Resource
    private InspectPlanTaskService inspectPlanTaskService;

    @PostMapping("/create")
    @Operation(summary = "创建检查计划任务")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:create')")
    public CommonResult<Long> createInspectPlanTask(@Valid @RequestBody InspectPlanTaskCreateReqVO createReqVO) {
        return success(inspectPlanTaskService.createInspectPlanTask(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新检查计划任务")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:update')")
    public CommonResult<Boolean> updateInspectPlanTask(@Valid @RequestBody InspectPlanTaskUpdateReqVO updateReqVO) {
        inspectPlanTaskService.updateInspectPlanTask(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除检查计划任务")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:delete')")
    public CommonResult<Boolean> deleteInspectPlanTask(@RequestParam("id") Long id) {
        inspectPlanTaskService.deleteInspectPlanTask(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量检查计划任务")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:delete')")
    public CommonResult<Boolean> deleteBatchInspectPlanTask(@RequestParam("ids") Set<Long> ids) {
        inspectPlanTaskService.deleteBatchInspectPlanTask(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得检查计划任务")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:query')")
    public CommonResult<InspectPlanTaskRespVO> getInspectPlanTask(@RequestParam("id") Long id) {
        InspectPlanTaskDO inspectPlanTask = inspectPlanTaskService.getInspectPlanTask(id);
        return success(InspectPlanTaskConvert.INSTANCE.convert(inspectPlanTask));
    }

    @GetMapping("/list")
    @Operation(summary = "获得检查计划任务列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:query')")
    public CommonResult<List<InspectPlanTaskRespVO>> getInspectPlanTaskList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectPlanTaskDO> list = inspectPlanTaskService.getInspectPlanTaskList(ids);
        return success(InspectPlanTaskConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得检查计划任务分页")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:query')")
    public CommonResult<PageResult<InspectPlanTaskRespVO>> getInspectPlanTaskPage(@Valid InspectPlanTaskPageReqVO pageVO) {
        PageResult<InspectPlanTaskDO> pageResult = inspectPlanTaskService.getInspectPlanTaskPage(pageVO);
        return success(InspectPlanTaskConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出检查计划任务 Excel")
    @PreAuthorize("@ss.hasPermission('risk:inspect-plan-task:export')")
    @OperateLog(type = EXPORT)
    public void exportInspectPlanTaskExcel(@Valid InspectPlanTaskExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<InspectPlanTaskDO> list = inspectPlanTaskService.getInspectPlanTaskList(exportReqVO);
        // 导出 Excel
        List<InspectPlanTaskExcelVO> datas = InspectPlanTaskConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "检查计划任务.xls", "数据", InspectPlanTaskExcelVO.class, datas);
    }

}
