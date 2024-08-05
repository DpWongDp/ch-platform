package com.sn.platform.module.assets.controller.admin.toolfile;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.*;
import com.sn.platform.module.assets.convert.toolfile.ToolFileConvert;
import com.sn.platform.module.assets.dal.dataobject.toolfile.ToolFileDO;
import com.sn.platform.module.assets.service.toolfile.ToolFileService;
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

@Tag(name = "管理后台 - 计量工具设备资料")
@RestController
@RequestMapping("/assets/tool-file")
@Validated
public class ToolFileController {

    @Resource
    private ToolFileService toolFileService;

    @PostMapping("/create")
    @Operation(summary = "创建计量工具设备资料")
    @PreAuthorize("@ss.hasPermission('assets:tool-file:create')")
    public CommonResult<Long> createToolFile(@Valid @RequestBody ToolFileCreateReqVO createReqVO) {
        return success(toolFileService.createToolFile(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新计量工具设备资料")
    @PreAuthorize("@ss.hasPermission('assets:tool-file:update')")
    public CommonResult<Boolean> updateToolFile(@Valid @RequestBody ToolFileUpdateReqVO updateReqVO) {
        toolFileService.updateToolFile(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除计量工具设备资料")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:tool-file:delete')")
    public CommonResult<Boolean> deleteToolFile(@RequestParam("id") Long id) {
        toolFileService.deleteToolFile(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量计量工具设备资料")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:tool-file:delete')")
    public CommonResult<Boolean> deleteBatchToolFile(@RequestParam("ids") Set<Long> ids) {
        toolFileService.deleteBatchToolFile(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得计量工具设备资料")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:tool-file:query')")
    public CommonResult<ToolFileRespVO> getToolFile(@RequestParam("id") Long id) {
        ToolFileDO toolFile = toolFileService.getToolFile(id);
        return success(ToolFileConvert.INSTANCE.convert(toolFile));
    }

    @GetMapping("/list")
    @Operation(summary = "获得计量工具设备资料列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:tool-file:query')")
    public CommonResult<List<ToolFileRespVO>> getToolFileList(@RequestParam("ids") Collection<Long> ids) {
        return success(toolFileService.getToolFileList(ids));
    }

//    @GetMapping("/page")
//    @Operation(summary = "获得计量工具设备资料分页")
//    @PreAuthorize("@ss.hasPermission('assets:tool-file:query')")
//    public CommonResult<PageResult<ToolFileRespVO>> getToolFilePage(@Valid ToolFilePageReqVO pageVO) {
//        PageResult<ToolFileDO> pageResult = toolFileService.getToolFilePage(pageVO);
//        return success(ToolFileConvert.INSTANCE.convertPage(pageResult));
//    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出计量工具设备资料 Excel")
    @PreAuthorize("@ss.hasPermission('assets:tool-file:export')")
    @OperateLog(type = EXPORT)
    public void exportToolFileExcel(@Valid ToolFileExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ToolFileDO> list = toolFileService.getToolFileList(exportReqVO);
        // 导出 Excel
        List<ToolFileExcelVO> datas = ToolFileConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "计量工具设备资料.xls", "数据", ToolFileExcelVO.class, datas);
    }

}
