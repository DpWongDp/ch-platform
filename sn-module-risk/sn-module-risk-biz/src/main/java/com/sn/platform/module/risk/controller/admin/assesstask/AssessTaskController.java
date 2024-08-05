package com.sn.platform.module.risk.controller.admin.assesstask;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoPageReqVO;
import com.sn.platform.module.risk.convert.assesstask.AssessTaskConvert;
import com.sn.platform.module.risk.dal.dataobject.assesstask.AssessTaskDO;
import com.sn.platform.module.risk.service.assesstask.AssessTaskService;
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

@Tag(name = "管理后台 - 风险评估")
@RestController
@RequestMapping("/risk/assess-task")
@Validated
public class AssessTaskController {

    @Resource
    private AssessTaskService assessTaskService;

    @PostMapping("/create")
    @Operation(summary = "创建风险评估(发起流程)")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:create')")
    public CommonResult<Boolean> createAssessTask(@Valid @RequestBody AssessTaskCreateReqVO createReqVO) {
        assessTaskService.createAssessTask(createReqVO);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险评估")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:update')")
    public CommonResult<Boolean> updateAssessTask(@Valid @RequestBody AssessTaskUpdateReqVO updateReqVO) {
        assessTaskService.updateAssessTask(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险评估")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assess-task:delete')")
    public CommonResult<Boolean> deleteAssessTask(@RequestParam("id") Long id) {
        assessTaskService.deleteAssessTask(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险评估")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assess-task:delete')")
    public CommonResult<Boolean> deleteBatchAssessTask(@RequestParam("ids") Set<Long> ids) {
        assessTaskService.deleteBatchAssessTask(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险评估(查看)")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:query')")
    public CommonResult<AssessTaskRespVO> getAssessTask(@Valid ObjectInfoReqVO reqVO) {
        return success(assessTaskService.getAssessTask(reqVO));
    }

    @GetMapping("/handle")
    @Operation(summary = "获得风险评估(操作)")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:query')")
    public CommonResult<AssessTaskRespVO> handleAssessTask(@Valid ObjectInfoReqVO reqVO){
        return success(assessTaskService.handleAssessTask(reqVO));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险评估列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:query')")
    public CommonResult<List<AssessTaskRespVO>> getAssessTaskList(@RequestParam("ids") Collection<Long> ids) {
        List<AssessTaskRespVO> list = assessTaskService.getAssessTaskList(ids);
        return success(list);
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险评估分页")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:query')")
    public CommonResult<PageResult<AssessTaskRespVO>> getAssessTaskPage(@Valid AssessTaskPageReqVO pageVO) {
        return success(assessTaskService.getAssessTaskPage(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险评估 Excel")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:export')")
    @OperateLog(type = EXPORT)
    public void exportAssessTaskExcel(@Valid AssessTaskExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AssessTaskDO> list = assessTaskService.getAssessTaskList(exportReqVO);
        // 导出 Excel
        List<AssessTaskExcelVO> datas = AssessTaskConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险评估任务.xls", "数据", AssessTaskExcelVO.class, datas);
    }

    @PutMapping("/approve")
    @Operation(summary = "处理风险评估(通过流程)")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:update')")
    public CommonResult<Boolean> approve(@Valid @RequestBody AssessTaskHandleReqVO reqVO) {
        assessTaskService.approveTask(reqVO);
        return success(true);
    }

    @GetMapping("/info-by-export-id")
    @Operation(summary = "根据报告id获取风险清单列表(分页)")
    @PreAuthorize("@ss.hasPermission('risk:assess-task:query')")
    public CommonResult<PageResult<RiskReportReqVO>> getInfoByExportIdPage(@Valid RiskInfoPageReqVO pageVO){
        return success(assessTaskService.getInfoByExportIdPage(pageVO));
    }

}
