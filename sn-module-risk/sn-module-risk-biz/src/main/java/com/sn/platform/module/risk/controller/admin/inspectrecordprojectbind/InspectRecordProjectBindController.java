package com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.*;
import com.sn.platform.module.risk.convert.inspectrecordprojectbind.InspectRecordProjectBindConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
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

@Tag(name = "管理后台 - 安全检查记录关系")
@RestController
@RequestMapping("/risk/inspect-record-project-bind")
@Validated
public class InspectRecordProjectBindController {

    @Resource
    private InspectRecordProjectBindService inspectRecordProjectBindService;

    @PostMapping("/create")
    @Operation(summary = "创建安全检查记录关系")
    public CommonResult<Long> createInspectRecordProjectBind(@Valid @RequestBody InspectRecordProjectBindCreateReqVO createReqVO) {
        return success(inspectRecordProjectBindService.createInspectRecordProjectBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全检查记录关系")
    public CommonResult<Boolean> updateInspectRecordProjectBind(@Valid @RequestBody InspectRecordProjectBindUpdateReqVO updateReqVO) {
        inspectRecordProjectBindService.updateInspectRecordProjectBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全检查记录关系")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteInspectRecordProjectBind(@RequestParam("id") Long id) {
        inspectRecordProjectBindService.deleteInspectRecordProjectBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全检查记录关系")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchInspectRecordProjectBind(@RequestParam("ids") Set<Long> ids) {
        inspectRecordProjectBindService.deleteBatchInspectRecordProjectBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全检查记录关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<InspectRecordProjectBindRespVO> getInspectRecordProjectBind(@RequestParam("id") Long id) {
        InspectRecordProjectBindDO inspectRecordProjectBind = inspectRecordProjectBindService.getInspectRecordProjectBind(id);
        return success(InspectRecordProjectBindConvert.INSTANCE.convert(inspectRecordProjectBind));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有安全检查记录关系")
    public CommonResult<List<InspectRecordProjectBindRespVO>> getAllInspectRecordProjectBind() {
        List<InspectRecordProjectBindDO> list = inspectRecordProjectBindService.getAllInspectRecordProjectBindList();
        return success(InspectRecordProjectBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全检查记录关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<InspectRecordProjectBindRespVO>> getInspectRecordProjectBindList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectRecordProjectBindDO> list = inspectRecordProjectBindService.getInspectRecordProjectBindList(ids);
        return success(InspectRecordProjectBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全检查记录关系分页")
    public CommonResult<PageResult<InspectRecordProjectBindRespVO>> getInspectRecordProjectBindPage(@Valid InspectRecordProjectBindPageReqVO pageVO) {
        PageResult<InspectRecordProjectBindDO> pageResult = inspectRecordProjectBindService.getInspectRecordProjectBindPage(pageVO);
        return success(InspectRecordProjectBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全检查记录关系 Excel")
    public void exportInspectRecordProjectBindExcel(@Valid InspectRecordProjectBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<InspectRecordProjectBindDO> list = inspectRecordProjectBindService.getInspectRecordProjectBindList(exportReqVO);
        // 导出 Excel
        List<InspectRecordProjectBindExcelVO> datas = InspectRecordProjectBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全检查记录关系.xls", "数据", InspectRecordProjectBindExcelVO.class, datas);
    }

}
