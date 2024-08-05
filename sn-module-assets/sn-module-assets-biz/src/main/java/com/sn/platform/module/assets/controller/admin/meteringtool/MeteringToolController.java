package com.sn.platform.module.assets.controller.admin.meteringtool;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.*;
import com.sn.platform.module.assets.convert.meteringtool.MeteringToolConvert;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import com.sn.platform.module.assets.service.meteringtool.MeteringToolService;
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

@Tag(name = "管理后台 - 计量工具")
@RestController
@RequestMapping("/assets/metering-tool")
@Validated
public class MeteringToolController {

    @Resource
    private MeteringToolService meteringToolService;

    @PostMapping("/create")
    @Operation(summary = "创建计量工具")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:create')")
    public CommonResult<Long> createMeteringTool(@Valid @RequestBody MeteringToolCreateReqVO createReqVO) {
        return success(meteringToolService.createMeteringTool(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新计量工具")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:update')")
    public CommonResult<Boolean> updateMeteringTool(@Valid @RequestBody MeteringToolUpdateReqVO updateReqVO) {
        meteringToolService.updateMeteringTool(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除计量工具")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:delete')")
    public CommonResult<Boolean> deleteMeteringTool(@RequestParam("id") Long id) {
        meteringToolService.deleteMeteringTool(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量计量工具")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:delete')")
    public CommonResult<Boolean> deleteBatchMeteringTool(@RequestParam("ids") Set<Long> ids) {
        meteringToolService.deleteBatchMeteringTool(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得计量工具")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:query')")
    public CommonResult<MeteringToolRespVO> getMeteringTool(@RequestParam("id") Long id) {
        MeteringToolDO meteringTool = meteringToolService.getMeteringTool(id);
        return success(MeteringToolConvert.INSTANCE.convert(meteringTool));
    }

    @GetMapping("/list")
    @Operation(summary = "获得计量工具列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:query')")
    public CommonResult<List<MeteringToolRespVO>> getMeteringToolList(@RequestParam("ids") Collection<Long> ids) {
        List<MeteringToolDO> list = meteringToolService.getMeteringToolList(ids);
        return success(MeteringToolConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得计量工具分页")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:query')")
    public CommonResult<PageResult<MeteringToolRespVO>> getMeteringToolPage(@Valid MeteringToolPageReqVO pageVO) {
        PageResult<MeteringToolDO> pageResult = meteringToolService.getMeteringToolPage(pageVO);
        return success(MeteringToolConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出计量工具 Excel")
    @PreAuthorize("@ss.hasPermission('assets:metering-tool:export')")
    @OperateLog(type = EXPORT)
    public void exportMeteringToolExcel(@Valid MeteringToolExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<MeteringToolDO> list = meteringToolService.getMeteringToolList(exportReqVO);
        // 导出 Excel
        List<MeteringToolExcelVO> datas = MeteringToolConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "计量工具.xls", "数据", MeteringToolExcelVO.class, datas);
    }

}
