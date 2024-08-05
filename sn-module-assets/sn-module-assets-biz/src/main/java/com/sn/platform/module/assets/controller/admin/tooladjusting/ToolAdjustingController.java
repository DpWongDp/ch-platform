package com.sn.platform.module.assets.controller.admin.tooladjusting;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.*;
import com.sn.platform.module.assets.convert.tooladjusting.ToolAdjustingConvert;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import com.sn.platform.module.assets.dal.mysql.tooladjusting.ToolAdjustingMapper;
import com.sn.platform.module.assets.service.tooladjusting.ToolAdjustingService;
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

@Tag(name = "管理后台 - 计量工具校准")
@RestController
@RequestMapping("/assets/tool-adjusting")
@Validated
public class ToolAdjustingController {

    @Resource
    private ToolAdjustingService toolAdjustingService;
    @Resource
    private ToolAdjustingMapper toolAdjustingMapper;

    @PostMapping("/create")
    @Operation(summary = "创建计量工具校准")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:create')")
    public CommonResult<Long> createToolAdjusting(@Valid @RequestBody ToolAdjustingCreateReqVO createReqVO) {
        return success(toolAdjustingService.createToolAdjusting(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "上传计量工具校准报告")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:update')")
    public CommonResult<Boolean> updateToolAdjusting(@Valid @RequestBody ToolAdjustingUpdateReqVO updateReqVO) {
        toolAdjustingService.updateToolAdjusting(updateReqVO);
        return success(true);
    }

    @GetMapping("/update-state")
    @Operation(summary = "处理/送检计量工具校准报告")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:update')")
    public CommonResult<Boolean> updateState(@RequestParam("id") Long id) {
        toolAdjustingMapper.updateById(new ToolAdjustingDO().setId(id).setState(1));
        return success(true);
    }

    @PostMapping("/dispose-record")
    @Operation(summary = "处理计量工具校准")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> disposeRecord(@RequestParam("id") Long id){
        toolAdjustingService.disposeRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除计量工具校准")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:delete')")
    public CommonResult<Boolean> deleteToolAdjusting(@RequestParam("id") Long id) {
        toolAdjustingService.deleteToolAdjusting(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量计量工具校准")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:delete')")
    public CommonResult<Boolean> deleteBatchToolAdjusting(@RequestParam("ids") Set<Long> ids) {
        toolAdjustingService.deleteBatchToolAdjusting(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得计量工具校准")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:query')")
    public CommonResult<ToolAdjustingRespVO> getToolAdjusting(@RequestParam("id") Long id) {
        ToolAdjustingRespVO toolAdjusting = toolAdjustingService.getToolAdjusting(id);
        return success(toolAdjusting);
    }

    @GetMapping("/list")
    @Operation(summary = "获得计量工具校准列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:query')")
    public CommonResult<List<ToolAdjustingRespVO>> getToolAdjustingList(@RequestParam("ids") Collection<Long> ids) {
        List<ToolAdjustingDO> list = toolAdjustingService.getToolAdjustingList(ids);
        return success(ToolAdjustingConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得计量工具校准分页")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:query')")
    public CommonResult<PageResult<ToolAdjustingRespVO>> getToolAdjustingPage(@Valid ToolAdjustingPageReqVO pageVO) {
        return success(toolAdjustingService.getToolAdjustingPage(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出计量工具校准 Excel")
    @PreAuthorize("@ss.hasPermission('assets:tool-adjusting:export')")
    @OperateLog(type = EXPORT)
    public void exportToolAdjustingExcel(@Valid ToolAdjustingExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ToolAdjustingDO> list = toolAdjustingService.getToolAdjustingList(exportReqVO);
        // 导出 Excel
        List<ToolAdjustingExcelVO> datas = ToolAdjustingConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "计量工具校准.xls", "数据", ToolAdjustingExcelVO.class, datas);
    }

}
