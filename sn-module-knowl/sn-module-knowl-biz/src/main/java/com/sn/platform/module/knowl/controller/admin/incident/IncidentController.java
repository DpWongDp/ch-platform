package com.sn.platform.module.knowl.controller.admin.incident;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.incident.vo.*;
import com.sn.platform.module.knowl.convert.incident.IncidentConvert;
import com.sn.platform.module.knowl.dal.dataobject.incident.IncidentDO;
import com.sn.platform.module.knowl.service.incident.IncidentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全知识事故案例库")
@RestController
@RequestMapping("/knowl/incident")
@Validated
public class IncidentController {

    @Resource
    private IncidentService incidentService;

    @PostMapping("/upload-incident-file")
    @Operation(summary = "上传事故案例库文件")
    public CommonResult<String> uploadIncidentFile(@NotNull(message = "文件附件不能为空") MultipartFile file) throws IOException {
        return success(incidentService.uploadIncidentFile(file));
    }

    @PostMapping("/create")
    @Operation(summary = "创建安全知识事故案例库")
    @PreAuthorize("@ss.hasPermission('knowl:incident:create')")
    public CommonResult<Long> createIncident(@Valid @RequestBody IncidentCreateReqVO createReqVO) {
        return success(incidentService.createIncident(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全知识事故案例库")
    @PreAuthorize("@ss.hasPermission('knowl:incident:update')")
    public CommonResult<Boolean> updateIncident(@Valid @RequestBody IncidentUpdateReqVO updateReqVO) {
        incidentService.updateIncident(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全知识事故案例库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:incident:delete')")
    public CommonResult<Boolean> deleteIncident(@RequestParam("id") Long id) {
        incidentService.deleteIncident(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量删除安全知识事故案例库")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:incident:delete')")
    public CommonResult<Boolean> deleteBatchIncident(@RequestParam("ids") Set<Long> ids) {
        incidentService.deleteBatchIncident(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全知识事故案例库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:incident:query')")
    public CommonResult<IncidentRespVO> getIncident(@RequestParam("id") Long id) {
        IncidentDO incident = incidentService.getIncident(id);
        return success(IncidentConvert.INSTANCE.convert(incident));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全知识事故案例库列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:incident:query')")
    public CommonResult<List<IncidentRespVO>> getIncidentList(@RequestParam("ids") Collection<Long> ids) {
        List<IncidentDO> list = incidentService.getIncidentList(ids);
        return success(IncidentConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全知识事故案例库分页")
    @PreAuthorize("@ss.hasPermission('knowl:incident:query')")
    public CommonResult<PageResult<IncidentRespVO>> getIncidentPage(@Valid IncidentPageReqVO pageVO) {
        PageResult<IncidentDO> pageResult = incidentService.getIncidentPage(pageVO);
        return success(IncidentConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全知识事故案例库 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:incident:export')")
    @OperateLog(type = EXPORT)
    public void exportIncidentExcel(@Valid IncidentExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<IncidentDO> list = incidentService.getIncidentList(exportReqVO);
        // 导出 Excel
        List<IncidentExcelVO> datas = IncidentConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全知识事故案例库.xls", "数据", IncidentExcelVO.class, datas);
    }

}
