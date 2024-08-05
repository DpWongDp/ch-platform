package com.sn.platform.module.energy.controller.admin.divisionconfig;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.*;
import com.sn.platform.module.energy.convert.divisionconfig.DivisionConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import com.sn.platform.module.energy.service.divisionconfig.DivisionConfigService;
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

@Tag(name = "管理后台 - 产值录入管理")
@RestController
@RequestMapping("/energy/division-config")
@Validated
public class DivisionConfigController {

    @Resource
    private DivisionConfigService divisionConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建产值录入管理")
    @PreAuthorize("@ss.hasPermission('energy:division-config:create')")
    public CommonResult<Long> createDivisionConfig(@Valid @RequestBody DivisionConfigCreateReqVO createReqVO) {
        return success(divisionConfigService.createDivisionConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产值录入管理")
    @PreAuthorize("@ss.hasPermission('energy:division-config:update')")
    public CommonResult<Boolean> updateDivisionConfig(@Valid @RequestBody DivisionConfigUpdateReqVO updateReqVO) {
        divisionConfigService.updateDivisionConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产值录入管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:division-config:delete')")
    public CommonResult<Boolean> deleteDivisionConfig(@RequestParam("id") Long id) {
        divisionConfigService.deleteDivisionConfig(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量产值录入管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:division-config:delete')")
    public CommonResult<Boolean> deleteBatchDivisionConfig(@RequestParam("ids") Set<Long> ids) {
        divisionConfigService.deleteBatchDivisionConfig(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产值录入管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:division-config:query')")
    public CommonResult<DivisionConfigRespVO> getDivisionConfig(@RequestParam("id") Long id) {
        DivisionConfigDO divisionConfig = divisionConfigService.getDivisionConfig(id);
        return success(DivisionConfigConvert.INSTANCE.convert(divisionConfig));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有产值录入管理")
    @PreAuthorize("@ss.hasPermission('energy:division-config:query')")
    public CommonResult<List<DivisionConfigRespVO>> getAllDivisionConfig() {
        List<DivisionConfigDO> list = divisionConfigService.getAllDivisionConfigList();
        return success(DivisionConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得产值录入管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:division-config:query')")
    public CommonResult<List<DivisionConfigRespVO>> getDivisionConfigList(@RequestParam("ids") Collection<Long> ids) {
        List<DivisionConfigDO> list = divisionConfigService.getDivisionConfigList(ids);
        return success(DivisionConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产值录入管理分页")
    @PreAuthorize("@ss.hasPermission('energy:division-config:query')")
    public CommonResult<PageResult<DivisionConfigRespVO>> getDivisionConfigPage(@Valid DivisionConfigPageReqVO pageVO) {
        PageResult<DivisionConfigRespVO> pageResult = divisionConfigService.getDivisionConfigPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产值录入管理 Excel")
    @PreAuthorize("@ss.hasPermission('energy:division-config:export')")
    @OperateLog(type = EXPORT)
    public void exportDivisionConfigExcel(@Valid DivisionConfigExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DivisionConfigDO> list = divisionConfigService.getDivisionConfigList(exportReqVO);
        // 导出 Excel
        List<DivisionConfigExcelVO> datas = DivisionConfigConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "产值录入管理.xls", "数据", DivisionConfigExcelVO.class, datas);
    }

}
