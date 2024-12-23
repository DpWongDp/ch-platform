package com.sn.platform.module.maintenance.controller.admin.patrolstandard;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.*;
import com.sn.platform.module.maintenance.convert.patrolstandard.PatrolStandardConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import com.sn.platform.module.maintenance.service.patrolstandard.PatrolStandardService;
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

@Tag(name = "管理后台 - 巡检管理 -巡检标准配置")
@RestController
@RequestMapping("/maintenance/patrol-standard")
@Validated
public class PatrolStandardController {

    @Resource
    private PatrolStandardService patrolStandardService;

    @PostMapping("/create")
    @Operation(summary = "创建巡检标准配置")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:create')")
    public CommonResult<Long> createPatrolStandard(@Valid @RequestBody PatrolStandardCreateReqVO createReqVO) {
        return success(patrolStandardService.createPatrolStandard(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新巡检标准配置")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:update')")
    public CommonResult<Boolean> updatePatrolStandard(@Valid @RequestBody PatrolStandardUpdateReqVO updateReqVO) {
        patrolStandardService.updatePatrolStandard(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除巡检标准配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:delete')")
    public CommonResult<Boolean> deletePatrolStandard(@RequestParam("id") Long id) {
        patrolStandardService.deletePatrolStandard(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量巡检标准配置")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:delete')")
    public CommonResult<Boolean> deleteBatchPatrolStandard(@RequestParam("ids") Set<Long> ids) {
        patrolStandardService.deleteBatchPatrolStandard(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得巡检标准配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:query')")
    public CommonResult<PatrolStandardRespVO> getPatrolStandard(@RequestParam("id") Long id) {
        PatrolStandardDO patrolStandard = patrolStandardService.getPatrolStandard(id);
        return success(PatrolStandardConvert.INSTANCE.convert(patrolStandard));
    }

    @GetMapping("/list")
    @Operation(summary = "获得巡检标准配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:query')")
    public CommonResult<List<PatrolStandardRespVO>> getPatrolStandardList(@RequestParam("ids") Collection<Long> ids) {
        List<PatrolStandardDO> list = patrolStandardService.getPatrolStandardList(ids);
        return success(PatrolStandardConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得巡检标准配置分页")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:query')")
    public CommonResult<PageResult<PatrolStandardRespVO>> getPatrolStandardPage(@Valid PatrolStandardPageReqVO pageVO) {
        PageResult<PatrolStandardDO> pageResult = patrolStandardService.getPatrolStandardPage(pageVO);
        return success(PatrolStandardConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出巡检标准配置 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:export')")
    @OperateLog(type = EXPORT)
    public void exportPatrolStandardExcel(@Valid PatrolStandardExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<PatrolStandardDO> list = patrolStandardService.getPatrolStandardList(exportReqVO);
        // 导出 Excel
        List<PatrolStandardExcelVO> datas = PatrolStandardConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "巡检标准配置.xls", "数据", PatrolStandardExcelVO.class, datas);
    }
    @GetMapping("/getInfoByDeviceId")
    @Operation(summary = "获得巡检标准配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-standard:query')")
    public CommonResult<PatrolStandardRespVO> getInfoByDeviceId(@RequestParam("id") String id) {
        PatrolStandardDO patrolStandard = patrolStandardService.getInfoByDeviceId(id);
        return success(PatrolStandardConvert.INSTANCE.convert(patrolStandard));
    }
}
