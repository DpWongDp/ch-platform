package com.sn.platform.module.risk.controller.admin.assesstaskrisk;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.RiskRangeVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.convert.assesstaskrisk.AssessTaskRiskConvert;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import com.sn.platform.module.risk.service.assesstaskrisk.AssessTaskRiskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import static com.sn.platform.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 风险评估任务")
@RestController
@RequestMapping("/risk/assess-task-risk")
@Validated
public class AssessTaskRiskController {

    @Resource
    private AssessTaskRiskService assessTaskRiskService;

    @GetMapping("/risk-list")
    @Operation(summary = "根据风险范围获取风险清单")
    public CommonResult<List<RiskInfoRespVO>> getTaskRiskByRange(@Valid RiskRangeVO rangeVO){
        return success(assessTaskRiskService.getTaskRiskByRange(rangeVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建风险评估任务(发起流程)")
    public CommonResult<Long> createAssessTaskRisk(@Valid @RequestBody AssessTaskRiskCreateReqVO createReqVO) {
        return success(assessTaskRiskService.createAssessTaskRisk(createReqVO));
    }

    @PutMapping("/approve")
    @Operation(summary = "处理风险评估任务(处理流程)")
    public CommonResult<Boolean> approveTask(@Valid @RequestBody AssessTaskRiskHandleReqVO reqVO) {
        assessTaskRiskService.approveTask(reqVO);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险评估任务-风险清单")
    public CommonResult<Boolean> updateAssessTaskRisk(@Valid @RequestBody AssessTaskRiskUpdateReqVO updateReqVO) {
        assessTaskRiskService.updateAssessTaskRisk(updateReqVO);
        return success(true);
    }

    @PutMapping("/batch-update")
    @Operation(summary = "批量更新风险评估任务")
    public CommonResult<Boolean> batchUpdate(@Valid @RequestBody List<UpdateSortReqVO> vos) {
        assessTaskRiskService.batchUpdate(vos);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险评估任务-风险清单")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAssessTaskRisk(@RequestParam("id") Long id) {
        assessTaskRiskService.deleteAssessTaskRisk(id);
        return success(true);
    }

    @DeleteMapping("/delete-info")
    @Operation(summary = "删除风险清单", description = "删除风险清单并解除风险评估任务信息")
    @Parameters({
        @Parameter(name = "id", description = "编号", required = true),
        @Parameter(name = "version", description = "版本", required = true)
    })
    public CommonResult<Boolean> deleteRiskInfo(@RequestParam("id") Long id, @RequestParam("version") Integer version) {
        assessTaskRiskService.deleteRiskInfo(id, version);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险评估任务-风险清单")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchAssessTaskRisk(@RequestParam("ids") Set<Long> ids) {
        assessTaskRiskService.deleteBatchAssessTaskRisk(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险评估任务-风险清单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AssessTaskRiskRespVO> getAssessTaskRisk(@RequestParam("id") Long id) {
        AssessTaskRiskDO assessTaskRisk = assessTaskRiskService.getAssessTaskRisk(id);
        return success(AssessTaskRiskConvert.INSTANCE.convert(assessTaskRisk));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险评估任务-风险清单列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<AssessTaskRiskRespVO>> getAssessTaskRiskList(@RequestParam("ids") Collection<Long> ids) {
        List<AssessTaskRiskDO> list = assessTaskRiskService.getAssessTaskRiskList(ids);
        return success(AssessTaskRiskConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获取评估任务分页列表(过滤当前处理人)")
    public CommonResult<PageResult<AssessTaskRiskRespVO>> getAssessTaskRiskPage(@Valid AssessTaskRiskPageReqVO pageVO) {
        pageVO.setLoginUserId(getLoginUserId());
        PageResult<AssessTaskRiskRespVO> pageResult = assessTaskRiskService.getAssessTaskRiskPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险评估任务-风险清单 Excel")
    @OperateLog(type = EXPORT)
    public void exportAssessTaskRiskExcel(@Valid AssessTaskRiskExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AssessTaskRiskDO> list = assessTaskRiskService.getAssessTaskRiskList(exportReqVO);
        // 导出 Excel
        List<AssessTaskRiskExcelVO> datas = AssessTaskRiskConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险评估任务-风险清单.xls", "数据", AssessTaskRiskExcelVO.class, datas);
    }

}
