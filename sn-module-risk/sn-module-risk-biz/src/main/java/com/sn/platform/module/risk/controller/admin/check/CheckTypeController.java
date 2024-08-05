package com.sn.platform.module.risk.controller.admin.check;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.check.vo.*;
import com.sn.platform.module.risk.convert.check.CheckTypeConvert;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import com.sn.platform.module.risk.service.check.CheckTypeService;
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

@Tag(name = "管理后台 - 风险-检查类型")
@RestController
@RequestMapping("/risk/check-type")
@Validated
public class CheckTypeController {

    @Resource
    private CheckTypeService checkTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建风险-检查类型")
    @PreAuthorize("@ss.hasPermission('risk:check-type:create')")
    public CommonResult<Long> createCheckType(@Valid @RequestBody CheckTypeCreateReqVO createReqVO) {
        return success(checkTypeService.createCheckType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险-检查类型")
    @PreAuthorize("@ss.hasPermission('risk:check-type:update')")
    public CommonResult<Boolean> updateCheckType(@Valid @RequestBody CheckTypeUpdateReqVO updateReqVO) {
        checkTypeService.updateCheckType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险-检查类型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:check-type:delete')")
    public CommonResult<Boolean> deleteCheckType(@RequestParam("id") Long id) {
        checkTypeService.deleteCheckType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量删除风险-检查类型")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:check-type:delete')")
    public CommonResult<Boolean> deleteBatchCheckType(@RequestParam("ids") Set<Long> ids) {
        checkTypeService.deleteBatchCheckType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险-检查类型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:check-type:query')")
    public CommonResult<CheckTypeRespVO> getCheckType(@RequestParam("id") Long id) {
        CheckTypeDO checkType = checkTypeService.getCheckType(id);
        return success(CheckTypeConvert.INSTANCE.convert(checkType));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险-检查类型列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:check-type:query')")
    public CommonResult<List<CheckTypeRespVO>> getCheckTypeList(@RequestParam("ids") Collection<Long> ids) {
        List<CheckTypeDO> list = checkTypeService.getCheckTypeList(ids);
        return success(CheckTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险-检查类型分页")
    @PreAuthorize("@ss.hasPermission('risk:check-type:query')")
    public CommonResult<PageResult<CheckTypeRespVO>> getCheckTypePage(@Valid CheckTypePageReqVO pageVO) {
        PageResult<CheckTypeDO> pageResult = checkTypeService.getCheckTypePage(pageVO);
        return success(CheckTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险-检查类型 Excel")
    @PreAuthorize("@ss.hasPermission('risk:check-type:export')")
    @OperateLog(type = EXPORT)
    public void exportCheckTypeExcel(@Valid CheckTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CheckTypeDO> list = checkTypeService.getCheckTypeList(exportReqVO);
        // 导出 Excel
        List<CheckTypeExcelVO> datas = CheckTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "风险-检查类型.xls", "数据", CheckTypeExcelVO.class, datas);
    }

}
