package com.sn.platform.module.risk.controller.admin.assessments;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assessments.vo.*;
import com.sn.platform.module.risk.convert.assessments.AssessmentsReportConvert;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import com.sn.platform.module.risk.service.assessments.AssessmentsReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

/**
 * <h1>风险研判报告</h1>
 * @author laona
 * @since 2023/12/18
 */
@Tag(name = "风险研判-风险研判报告")
@RestController
@RequestMapping("/risk/assessment/report/")
@Validated
public class AssessmentReportController {

    @Resource
    private AssessmentsReportService assessmentsReportService;

    @PostMapping("/create")
    @Operation(summary = "创建风险研判库报告")
    public CommonResult<Long> createAssessmentsReport(@Valid @RequestBody AssessmentsReportCreateReqVO createReqVO) {
        return success(assessmentsReportService.createAssessmentsReport(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险研判库报告")
    public CommonResult<Boolean> updateAssessmentsReport(@Valid @RequestBody AssessmentsReportUpdateReqVO updateReqVO) {
        assessmentsReportService.updateAssessmentsReport(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险研判库报告")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAssessmentsReport(@RequestParam("id") Long id) {
        assessmentsReportService.deleteAssessmentsReport(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险研判库报告")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchAssessmentsReport(@RequestParam("ids") Set<Long> ids) {
        assessmentsReportService.deleteBatchAssessmentsReport(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险研判库报告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AssessmentsReportRespVO> getAssessmentsReport(@RequestParam("id") Long id) {
        AssessmentsReportDO assessmentsReport = assessmentsReportService.getAssessmentsReport(id);
        return success(AssessmentsReportConvert.INSTANCE.convert(assessmentsReport));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有风险研判库报告")
    public CommonResult<List<AssessmentsReportRespVO>> getAllAssessmentsReport() {
        List<AssessmentsReportDO> list = assessmentsReportService.getAllAssessmentsReportList();
        return success(AssessmentsReportConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险研判库报告列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<AssessmentsReportRespVO>> getAssessmentsReportList(@RequestParam("ids") Collection<Long> ids) {
        List<AssessmentsReportDO> list = assessmentsReportService.getAssessmentsReportList(ids);
        return success(AssessmentsReportConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险研判库报告分页")
    public CommonResult<PageResult<AssessmentsReportRespVO>> getAssessmentsReportPage(@Valid AssessmentsReportPageReqVO pageVO) {
        PageResult<AssessmentsReportDO> pageResult = assessmentsReportService.getAssessmentsReportPage(pageVO);
        return success(AssessmentsReportConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险研判库报告 Excel")
    @OperateLog(type = EXPORT)
    public void exportAssessmentsReportExcel(@Valid AssessmentsReportExportReqVO exportReqVO,
                                             HttpServletResponse response) throws IOException {
        List<AssessmentsReportDO> list = assessmentsReportService.getAssessmentsReportList(exportReqVO);
        // 导出 Excel
        List<AssessmentsReportExcelVO> datas = AssessmentsReportConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险研判库报告.xls", "数据", AssessmentsReportExcelVO.class, datas);
    }

}