package com.sn.platform.module.risk.controller.admin.assessmentmethodlevel;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.*;
import com.sn.platform.module.risk.convert.assessmentmethodlevel.AssessmentMethodLevelConvert;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import com.sn.platform.module.risk.service.assessmentmethodlevel.AssessmentMethodLevelService;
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

@Tag(name = "管理后台 - 风险评估方法")
@RestController
@RequestMapping("/risk/assessment-method-level")
@Validated
public class AssessmentMethodLevelController {

    @Resource
    private AssessmentMethodLevelService assessmentMethodLevelService;

    @PostMapping("/create")
    @Operation(summary = "创建风险评估方法")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:create')")
    public CommonResult<Long> createAssessmentMethodLevel(@Valid @RequestBody AssessmentMethodLevelCreateReqVO createReqVO) {
        return success(assessmentMethodLevelService.createAssessmentMethodLevel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险评估方法")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:update')")
    public CommonResult<Boolean> updateAssessmentMethodLevel(@Valid @RequestBody AssessmentMethodLevelUpdateReqVO updateReqVO) {
        assessmentMethodLevelService.updateAssessmentMethodLevel(updateReqVO);
        return success(true);
    }
    
    @PutMapping("/update-batch")
    @Operation(summary = "批量更新风险评估方法")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:update')")
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> updateBatchAssessmentMethodLevel(
            @Valid @RequestBody List<AssessmentMethodLevelUpdateReqVO> updateReqVOS) {
        updateReqVOS.forEach(assessmentMethodLevelService::updateAssessmentMethodLevel);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险评估方法")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:delete')")
    public CommonResult<Boolean> deleteAssessmentMethodLevel(@RequestParam("id") Long id) {
        assessmentMethodLevelService.deleteAssessmentMethodLevel(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险评估方法")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:delete')")
    public CommonResult<Boolean> deleteBatchAssessmentMethodLevel(@RequestParam("ids") Set<Long> ids) {
        assessmentMethodLevelService.deleteBatchAssessmentMethodLevel(ids);
        return success(true);
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有风险评估方法")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:query')")
    public CommonResult<List<AssessmentMethodLevelRespVO>> getAllAssessmentMethodLevel() {
        List<AssessmentMethodLevelDO> assessmentMethodLevels = assessmentMethodLevelService.getAllAssessmentMethodLevel();
        return success(AssessmentMethodLevelConvert.INSTANCE.convertList(assessmentMethodLevels));
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得风险评估方法")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:query')")
    public CommonResult<AssessmentMethodLevelRespVO> getAssessmentMethodLevel(@RequestParam("id") Long id) {
        AssessmentMethodLevelDO assessmentMethodLevel = assessmentMethodLevelService.getAssessmentMethodLevel(id);
        return success(AssessmentMethodLevelConvert.INSTANCE.convert(assessmentMethodLevel));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险评估方法列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:query')")
    public CommonResult<List<AssessmentMethodLevelRespVO>> getAssessmentMethodLevelList(@RequestParam("ids") Collection<Long> ids) {
        List<AssessmentMethodLevelDO> list = assessmentMethodLevelService.getAssessmentMethodLevelList(ids);
        return success(AssessmentMethodLevelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险评估方法分页")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:query')")
    public CommonResult<PageResult<AssessmentMethodLevelRespVO>> getAssessmentMethodLevelPage(@Valid AssessmentMethodLevelPageReqVO pageVO) {
        PageResult<AssessmentMethodLevelDO> pageResult = assessmentMethodLevelService.getAssessmentMethodLevelPage(pageVO);
        return success(AssessmentMethodLevelConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险评估方法 Excel")
    @PreAuthorize("@ss.hasPermission('risk:assessment-method-level:export')")
    @OperateLog(type = EXPORT)
    public void exportAssessmentMethodLevelExcel(@Valid AssessmentMethodLevelExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AssessmentMethodLevelDO> list = assessmentMethodLevelService.getAssessmentMethodLevelList(exportReqVO);
        // 导出 Excel
        List<AssessmentMethodLevelExcelVO> datas = AssessmentMethodLevelConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险评估方法.xls", "数据", AssessmentMethodLevelExcelVO.class, datas);
    }

}
