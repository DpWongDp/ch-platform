package com.sn.platform.module.risk.controller.admin.reform;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.reform.vo.*;
import com.sn.platform.module.risk.convert.reform.ReformConvert;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import com.sn.platform.module.risk.service.reform.ReformService;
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

@Tag(name = "管理后台 - 风险-隐患整改")
@RestController
@RequestMapping("/risk/reform")
@Validated
public class ReformController {

    @Resource
    private ReformService reformService;

    @PostMapping("/create")
    @Operation(summary = "创建风险-隐患整改")
    @PreAuthorize("@ss.hasPermission('risk:reform:create')")
    public CommonResult<Long> createReform(@Valid @RequestBody ReformCreateReqVO createReqVO) {
        return success(reformService.createReform(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险-隐患整改")
    @PreAuthorize("@ss.hasPermission('risk:reform:update')")
    public CommonResult<Boolean> updateReform(@Valid @RequestBody ReformUpdateReqVO updateReqVO) {
        reformService.updateReform(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险-隐患整改")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:reform:delete')")
    public CommonResult<Boolean> deleteReform(@RequestParam("id") Long id) {
        reformService.deleteReform(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "删除风险-隐患整改")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:reform:delete')")
    public CommonResult<Boolean> deleteBatchReform(@RequestParam("id") Set<Long> ids) {
        reformService.deleteBatchReform(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险-隐患整改")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:reform:query')")
    public CommonResult<ReformRespVO> getReform(@RequestParam("id") Long id) {
        ReformDO reform = reformService.getReform(id);
        return success(ReformConvert.INSTANCE.convert(reform));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险-隐患整改列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:reform:query')")
    public CommonResult<List<ReformRespVO>> getReformList(@RequestParam("ids") Collection<Long> ids) {
        List<ReformDO> list = reformService.getReformList(ids);
        return success(ReformConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险-隐患整改分页")
    @PreAuthorize("@ss.hasPermission('risk:reform:query')")
    public CommonResult<PageResult<ReformRespVO>> getReformPage(@Valid ReformPageReqVO pageVO) {
        PageResult<ReformDO> pageResult = reformService.getReformPage(pageVO);
        return success(ReformConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险-隐患整改 Excel")
    @PreAuthorize("@ss.hasPermission('risk:reform:export')")
    @OperateLog(type = EXPORT)
    public void exportReformExcel(@Valid ReformExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ReformDO> list = reformService.getReformList(exportReqVO);
        // 导出 Excel
        List<ReformExcelVO> datas = ReformConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险-隐患整改.xls", "数据", ReformExcelVO.class, datas);
    }

}
