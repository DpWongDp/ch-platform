package com.sn.platform.module.energy.controller.admin.analysisprocess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.convert.analysisprocess.AnalysisProcessConvert;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import com.sn.platform.module.energy.service.analysisprocess.AnalysisProcessService;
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
import java.text.ParseException;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 产品、工艺能耗统计")
@RestController
@RequestMapping("/energy/analysis-process")
@Validated
public class AnalysisProcessController {

    @Resource
    private AnalysisProcessService analysisProcessService;

    @PostMapping("/create")
    @Operation(summary = "创建产品、工艺能耗统计")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:create')")
    public CommonResult<Long> createAnalysisProcess(@Valid @RequestBody AnalysisProcessCreateReqVO createReqVO) {
        return success(analysisProcessService.createAnalysisProcess(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品、工艺能耗统计")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:update')")
    public CommonResult<Boolean> updateAnalysisProcess(@Valid @RequestBody AnalysisProcessUpdateReqVO updateReqVO) {
        analysisProcessService.updateAnalysisProcess(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品、工艺能耗统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:delete')")
    public CommonResult<Boolean> deleteAnalysisProcess(@RequestParam("id") Long id) {
        analysisProcessService.deleteAnalysisProcess(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量产品、工艺能耗统计")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:delete')")
    public CommonResult<Boolean> deleteBatchAnalysisProcess(@RequestParam("ids") Set<Long> ids) {
        analysisProcessService.deleteBatchAnalysisProcess(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品、工艺能耗统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:query')")
    public CommonResult<AnalysisProcessRespVO> getAnalysisProcess(@RequestParam("id") Long id) {
        AnalysisProcessDO analysisProcess = analysisProcessService.getAnalysisProcess(id);
        return success(AnalysisProcessConvert.INSTANCE.convert(analysisProcess));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有产品、工艺能耗统计")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:query')")
    public CommonResult<List<AnalysisProcessGroupPageVO>> getAllAnalysisProcess() {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAllAnalysisProcessList();
        return success(list);
    }

    @GetMapping("/page")
    @Operation(summary = "产品能耗统计与工艺能耗统计-获得产品、工艺能耗统计分页")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:query')")
    public CommonResult<PageResult<AnalysisProcessGroupPageVO>> getAnalysisProcessPage(@Valid AnalysisProcessPageReqVO pageVO) throws ParseException {
        PageResult<AnalysisProcessGroupPageVO> pageResult = analysisProcessService.getAnalysisProcessPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品、工艺能耗统计 Excel")
    @PreAuthorize("@ss.hasPermission('energy:analysis-process:export')")
    @OperateLog(type = EXPORT)
    public void exportAnalysisProcessExcel(@Valid AnalysisProcessExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException, ParseException {
        List<AnalysisProcessGroupPageVO> list = analysisProcessService.getAnalysisProcessList(exportReqVO);
        // 导出 Excel
        List<AnalysisProcessExcelVO> datas = AnalysisProcessConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "产品、工艺能耗统计.xls", "数据", AnalysisProcessExcelVO.class, datas);
    }

}
