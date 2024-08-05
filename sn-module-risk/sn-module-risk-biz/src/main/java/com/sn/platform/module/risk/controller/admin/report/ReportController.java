package com.sn.platform.module.risk.controller.admin.report;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.report.vo.*;
import com.sn.platform.module.risk.convert.report.ReportConvert;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import com.sn.platform.module.risk.service.report.ReportService;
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

@Tag(name = "管理后台 - 风险评估报告")
@RestController
@RequestMapping("/risk/report")
@Validated
public class ReportController {

    @Resource
    private ReportService reportService;

    @PostMapping("/create")
    @Operation(summary = "创建风险评估报告(发起流程)")
    @PreAuthorize("@ss.hasPermission('risk:report:create')")
    public CommonResult<Long> createReport(@Valid @RequestBody ReportCreateReqVO createReqVO) {
        return success(reportService.createReport(createReqVO));
    }

    @PutMapping("/approve")
    @Operation(summary = "处理风险评估报告(通过流程)")
    @PreAuthorize("@ss.hasPermission('risk:report:update')")
    public CommonResult<Boolean> approve(@Valid @RequestBody ReportHandleReqVO reqVO) {
        reportService.approveTask(reqVO);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险评估报告")
    @PreAuthorize("@ss.hasPermission('risk:report:update')")
    public CommonResult<Boolean> updateReport(@Valid @RequestBody ReportUpdateReqVO updateReqVO) {
        reportService.updateReport(updateReqVO);
        return success(true);
    }

    @PutMapping("/push-report")
    @Operation(summary = "发布风险评估报告")
    @PreAuthorize("@ss.hasPermission('risk:report:update')")
    public CommonResult<Boolean> pushReport(@RequestParam("id") Long id){
        reportService.pushReport(id);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险评估报告")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:report:delete')")
    public CommonResult<Boolean> deleteReport(@RequestParam("id") Long id) {
        reportService.deleteReport(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险评估报告")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:report:delete')")
    public CommonResult<Boolean> deleteBatchReport(@RequestParam("ids") Set<Long> ids) {
        reportService.deleteBatchReport(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险评估报告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:report:query')")
    public CommonResult<ReportRespVO> getReport(@RequestParam("id") Long id) {
        ReportDO report = reportService.getReport(id);
        return success(ReportConvert.INSTANCE.convert(report));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险评估报告列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:report:query')")
    public CommonResult<List<ReportRespVO>> getReportList(@RequestParam("ids") Collection<Long> ids) {
        List<ReportDO> list = reportService.getReportList(ids);
        return success(ReportConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险评估报告分页")
    @PreAuthorize("@ss.hasPermission('risk:report:query')")
    public CommonResult<PageResult<ReportRespVO>> getReportPage(@Valid ReportPageReqVO pageVO) {
        PageResult<ReportDO> pageResult = reportService.getReportPage(pageVO);
        return success(ReportConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险评估报告 Excel")
    @PreAuthorize("@ss.hasPermission('risk:report:export')")
    @OperateLog(type = EXPORT)
    public void exportReportExcel(@Valid ReportExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ReportDO> list = reportService.getReportList(exportReqVO);
        // 导出 Excel
        List<ReportExcelVO> datas = ReportConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险评估报告.xls", "数据", ReportExcelVO.class, datas);
    }

}
