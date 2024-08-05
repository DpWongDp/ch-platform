package com.sn.platform.module.energy.controller.admin.carbondataconfiguration;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.*;
import com.sn.platform.module.energy.convert.carbondataconfiguration.CarbonDataConfigurationConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.service.carbondataconfiguration.CarbonDataConfigurationService;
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

@Tag(name = "管理后台 - 碳数据配置关联")
@RestController
@RequestMapping("/energy/carbon-data-configuration")
@Validated
public class CarbonDataConfigurationController {

    @Resource
    private CarbonDataConfigurationService carbonDataConfigurationService;

    @PostMapping("/create")
    @Operation(summary = "创建碳数据配置关联")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:create')")
    public CommonResult<Long> createCarbonDataConfiguration(@Valid @RequestBody CarbonDataConfigurationCreateReqVO createReqVO) {
        return success(carbonDataConfigurationService.createCarbonDataConfiguration(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳数据配置关联")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:update')")
    public CommonResult<Boolean> updateCarbonDataConfiguration(@Valid @RequestBody CarbonDataConfigurationUpdateReqVO updateReqVO) {
        carbonDataConfigurationService.updateCarbonDataConfiguration(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳数据配置关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:delete')")
    public CommonResult<Boolean> deleteCarbonDataConfiguration(@RequestParam("id") Long id) {
        carbonDataConfigurationService.deleteCarbonDataConfiguration(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳数据配置关联")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:delete')")
    public CommonResult<Boolean> deleteBatchCarbonDataConfiguration(@RequestParam("ids") Set<Long> ids) {
        carbonDataConfigurationService.deleteBatchCarbonDataConfiguration(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳数据配置关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:query')")
    public CommonResult<CarbonDataConfigurationRespVO> getCarbonDataConfiguration(@RequestParam("id") Long id) {
        CarbonDataConfigurationDO carbonDataConfiguration = carbonDataConfigurationService.getCarbonDataConfiguration(id);
        return success(CarbonDataConfigurationConvert.INSTANCE.convert(carbonDataConfiguration));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳数据配置关联")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:query')")
    public CommonResult<List<CarbonDataConfigurationRespVO>> getAllCarbonDataConfiguration() {
        List<CarbonDataConfigurationDO> list = carbonDataConfigurationService.getAllCarbonDataConfigurationList();
        return success(CarbonDataConfigurationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳数据配置关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:query')")
    public CommonResult<List<CarbonDataConfigurationRespVO>> getCarbonDataConfigurationList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonDataConfigurationDO> list = carbonDataConfigurationService.getCarbonDataConfigurationList(ids);
        return success(CarbonDataConfigurationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳数据配置关联分页")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:query')")
    public CommonResult<PageResult<CarbonDataConfigurationRespVO>> getCarbonDataConfigurationPage(@Valid CarbonDataConfigurationPageReqVO pageVO) {
        PageResult<CarbonDataConfigurationDO> pageResult = carbonDataConfigurationService.getCarbonDataConfigurationPage(pageVO);
        return success(CarbonDataConfigurationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳数据配置关联 Excel")
    @PreAuthorize("@ss.hasPermission('energy:carbon-data-configuration:export')")
    @OperateLog(type = EXPORT)
    public void exportCarbonDataConfigurationExcel(@Valid CarbonDataConfigurationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonDataConfigurationDO> list = carbonDataConfigurationService.getCarbonDataConfigurationList(exportReqVO);
        // 导出 Excel
        List<CarbonDataConfigurationExcelVO> datas = CarbonDataConfigurationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳数据配置关联.xls", "数据", CarbonDataConfigurationExcelVO.class, datas);
    }

}
