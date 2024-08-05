package com.sn.platform.module.risk.controller.admin.gradedcontrol;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.*;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.convert.gradedcontrol.GradedControlConvert;
import com.sn.platform.module.risk.dal.dataobject.gradedcontrol.GradedControlDO;
import com.sn.platform.module.risk.service.gradedcontrol.GradedControlService;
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

@Tag(name = "管理后台 - 风险分级管控")
@RestController
@RequestMapping("/risk/graded-control")
@Validated
public class GradedControlController {

    @Resource
    private GradedControlService gradedControlService;

    @PostMapping("/create")
    @Operation(summary = "创建风险分级管控")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:create')")
    public CommonResult<Long> createGradedControl(@Valid @RequestBody GradedControlCreateReqVO createReqVO) {
        return success(gradedControlService.createGradedControl(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险分级管控")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:update')")
    public CommonResult<Boolean> updateGradedControl(@Valid @RequestBody GradedControlUpdateReqVO updateReqVO) {
        gradedControlService.updateGradedControl(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险分级管控")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:graded-control:delete')")
    public CommonResult<Boolean> deleteGradedControl(@RequestParam("id") Long id) {
        gradedControlService.deleteGradedControl(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量风险分级管控")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:graded-control:delete')")
    public CommonResult<Boolean> deleteBatchGradedControl(@RequestParam("ids") Set<Long> ids) {
        gradedControlService.deleteBatchGradedControl(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险分级管控")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:query')")
    public CommonResult<GradedControlRespVO> getGradedControl(@RequestParam("id") Long id) {
        GradedControlDO gradedControl = gradedControlService.getGradedControl(id);
        return success(GradedControlConvert.INSTANCE.convert(gradedControl));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有风险分级管控")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:query')")
    public CommonResult<List<GradedControlRespVO>> getAllGradedControl() {
        List<GradedControlDO> list = gradedControlService.getAllGradedControlList();
        return success(GradedControlConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险分级管控列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:query')")
    public CommonResult<List<GradedControlRespVO>> getGradedControlList(@RequestParam("ids") Collection<Long> ids) {
        List<GradedControlDO> list = gradedControlService.getGradedControlList(ids);
        return success(GradedControlConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险分级管控分页")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:query')")
    public CommonResult<PageResult<GradedControlRespVO>> getGradedControlPage(@Valid GradedControlPageReqVO pageVO) {
        PageResult<GradedControlDO> pageResult = gradedControlService.getGradedControlPage(pageVO);
        return success(GradedControlConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险分级管控 Excel")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:export')")
    @OperateLog(type = EXPORT)
    public void exportGradedControlExcel(@Valid GradedControlExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<GradedControlDO> list = gradedControlService.getGradedControlList(exportReqVO);
        // 导出 Excel
        List<GradedControlExcelVO> datas = GradedControlConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险分级管控.xls", "数据", GradedControlExcelVO.class, datas);
    }

    @GetMapping("/info-export-list")
    @Operation(summary = "获取最新报告风险清单列表")
    @PreAuthorize("@ss.hasPermission('risk:graded-control:query')")
    public CommonResult<List<RiskInfoRespVO>> getInfoByExportId(@Valid ReportRiskPageReqVO pageVO){
        return success(gradedControlService.getInfoByExportId(pageVO));
    }

}
