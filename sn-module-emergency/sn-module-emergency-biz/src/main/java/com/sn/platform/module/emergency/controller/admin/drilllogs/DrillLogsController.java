package com.sn.platform.module.emergency.controller.admin.drilllogs;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.*;
import com.sn.platform.module.emergency.convert.drilllogs.DrillLogsConvert;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import com.sn.platform.module.emergency.service.drilllogs.DrillLogsService;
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

@Tag(name = "管理后台 - 应急演练记录管理")
@RestController
@RequestMapping("/emergency/drill-logs")
@Validated
public class DrillLogsController {

    @Resource
    private DrillLogsService drillLogsService;

    @PostMapping("/create")
    @Operation(summary = "创建应急演练记录管理")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:create')")
    public CommonResult<Long> createDrillLogs(@Valid @RequestBody DrillLogsCreateReqVO createReqVO) {
        return success(drillLogsService.createDrillLogs(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新应急演练记录管理")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:update')")
    public CommonResult<Boolean> updateDrillLogs(@Valid @RequestBody DrillLogsUpdateReqVO updateReqVO) {
        drillLogsService.updateDrillLogs(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除应急演练记录管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:delete')")
    public CommonResult<Boolean> deleteDrillLogs(@RequestParam("id") Long id) {
        drillLogsService.deleteDrillLogs(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量应急演练记录管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:delete')")
    public CommonResult<Boolean> deleteBatchDrillLogs(@RequestParam("ids") Set<Long> ids) {
        drillLogsService.deleteBatchDrillLogs(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得应急演练记录管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    public CommonResult<DrillLogsRespVO> getDrillLogs(@RequestParam("id") Long id) {
        return success(drillLogsService.getDrillLogs(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获得应急演练记录管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    public CommonResult<List<DrillLogsRespVO>> getDrillLogsList(@RequestParam("ids") Collection<Long> ids) {
        List<DrillLogsDO> list = drillLogsService.getDrillLogsList(ids);
        return success(DrillLogsConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得应急演练记录管理分页")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    public CommonResult<PageResult<DrillLogsRespVO>> getDrillLogsPage(@Valid DrillLogsPageReqVO pageVO) {
        return success(drillLogsService.getDrillLogsPage(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出应急演练记录管理 Excel")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:export')")
    @OperateLog(type = EXPORT)
    public void exportDrillLogsExcel(@Valid DrillLogsExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DrillLogsDO> list = drillLogsService.getDrillLogsList(exportReqVO);
        // 导出 Excel
        List<DrillLogsExcelVO> datas = DrillLogsConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "应急演练记录管理.xls", "数据", DrillLogsExcelVO.class, datas);
    }
    @GetMapping("/emergency-drill-count")
    @Operation(summary = "应急演练记录统计")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    @OperateLog(type = EXPORT)
    public CommonResult<DrillLogsCountByTimeRespVO> emergencyDrillCount(String type) throws IOException {
       return success(drillLogsService.getDrillLogsCountByTime(type));
    }
    @GetMapping("/emergency-proposal-count")
    @Operation(summary = "按照预案类型统计")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    @OperateLog(type = EXPORT)
    public CommonResult<DrillLogsCountByProposalRespVO> emergencyProposalCount(String type) throws IOException {
        return success(drillLogsService.getDrillLogsCountByProposalType(type));
    }
    @GetMapping("/emergency-proposal-count-year")
    @Operation(summary = "应急演练统计")
    @PreAuthorize("@ss.hasPermission('emergency:drill-logs:query')")
    public CommonResult<List<DrillLogsCountByYearVo>> emergencyProposalCountByYear() throws IOException {
        return success(drillLogsService.getProposalCountByYear());
    }
    @GetMapping("/info")
    @Operation(summary = "应急演练记录首页统计")
    @PreAuthorize("@ss.hasPermission('emergency:drill-plan:query')")
    public CommonResult<DrillLogsCountRespVO> getDrillPlanInfo(@Valid DrillLogsExportReqVO exportReqVO) {
        //已筛选 100 项    未发布 90 项，已发布 10 项，历史累计 900 项
        DrillLogsCountRespVO drillLogsInfo=drillLogsService.getDrillLogsCountInfo(exportReqVO);
        return success(drillLogsInfo);
    }
}
