package com.sn.platform.module.risk.controller.admin.assessmentmethodscore;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.*;
import com.sn.platform.module.risk.convert.assessmentmethodscore.AssessmentMethodScoreConvert;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import com.sn.platform.module.risk.service.assessmentmethodscore.AssessmentMethodScoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 风险评估方法分值")
@RestController
@RequestMapping("/risk/assessment-method-score")
@Validated
public class AssessmentMethodScoreController {
    
    @Resource
    private AssessmentMethodScoreService assessmentMethodScoreService;
    
    @PostMapping("/create")
    @Operation(summary = "创建风险评估方法分值")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:create')")
    public CommonResult<Long> createAssessmentMethodScore(
            @Valid @RequestBody AssessmentMethodScoreCreateReqVO createReqVO) {
        return success(assessmentMethodScoreService.createAssessmentMethodScore(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "更新风险评估方法分值")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:update')")
    public CommonResult<Boolean> updateAssessmentMethodScore(
            @Valid @RequestBody AssessmentMethodScoreUpdateReqVO updateReqVO) {
        assessmentMethodScoreService.updateAssessmentMethodScore(updateReqVO);
        return success(true);
    }
    
    @PutMapping("/update-batch")
    @Operation(summary = "批量更新风险评估方法分值")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:update')")
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> updateBatchAssessmentMethodScore(
            @Valid @RequestBody AssessmentMethodScoreUpdateBatchReqVO batchReqVO) {
        assessmentMethodScoreService.updateAssessmentMethodScore(batchReqVO.getType(), batchReqVO.getUpdateReqVOs());
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除风险评估方法分值")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:delete')")
    public CommonResult<Boolean> deleteAssessmentMethodScore(@RequestParam("id") Long id) {
        assessmentMethodScoreService.deleteAssessmentMethodScore(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险评估方法分值")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:delete')")
    public CommonResult<Boolean> deleteBatchAssessmentMethodScore(@RequestParam("ids") Set<Long> ids) {
        assessmentMethodScoreService.deleteBatchAssessmentMethodScore(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得风险评估方法分值")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:query')")
    public CommonResult<AssessmentMethodScoreRespVO> getAssessmentMethodScore(@RequestParam("id") Long id) {
        AssessmentMethodScoreDO assessmentMethodScore = assessmentMethodScoreService.getAssessmentMethodScore(id);
        return success(AssessmentMethodScoreConvert.INSTANCE.convert(assessmentMethodScore));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有风险评估方法分值")
    @Parameter(name = "type", description = "方法分值类型", required = true, example = "L")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:query')")
    public CommonResult<List<AssessmentMethodScoreRespVO>> getAllAssessmentMethodScore(String type) {
        List<AssessmentMethodScoreDO> list = assessmentMethodScoreService.getAllAssessmentMethodScore(type);
        return success(AssessmentMethodScoreConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得风险评估方法分值列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:query')")
    public CommonResult<List<AssessmentMethodScoreRespVO>> getAssessmentMethodScoreList(
            @RequestParam("ids") Collection<Long> ids) {
        List<AssessmentMethodScoreDO> list = assessmentMethodScoreService.getAssessmentMethodScoreList(ids);
        return success(AssessmentMethodScoreConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得风险评估方法分值分页")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:query')")
    public CommonResult<PageResult<AssessmentMethodScoreRespVO>> getAssessmentMethodScorePage(
            @Valid AssessmentMethodScorePageReqVO pageVO) {
        PageResult<AssessmentMethodScoreDO> pageResult = assessmentMethodScoreService.getAssessmentMethodScorePage(pageVO);
        return success(AssessmentMethodScoreConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出风险评估方法分值 Excel")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-score:export')")
    @OperateLog(type = EXPORT)
    public void exportAssessmentMethodScoreExcel(@Valid AssessmentMethodScoreExportReqVO exportReqVO,
                                                 HttpServletResponse response) throws IOException {
        List<AssessmentMethodScoreDO> list = assessmentMethodScoreService.getAssessmentMethodScoreList(exportReqVO);
        // 导出 Excel
        List<AssessmentMethodScoreExcelVO> datas = AssessmentMethodScoreConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险评估方法分值.xls", "数据", AssessmentMethodScoreExcelVO.class, datas);
    }
    
}
