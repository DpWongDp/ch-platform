package com.sn.platform.module.energy.controller.admin.efficiencyconfig;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.*;
import com.sn.platform.module.energy.convert.efficiencyconfig.EfficiencyConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import com.sn.platform.module.energy.service.efficiencyconfig.EfficiencyConfigService;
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

@Tag(name = "管理后台 - 能效目标管理")
@RestController
@RequestMapping("/energy/efficiency-config")
@Validated
public class EfficiencyConfigController {

    @Resource
    private EfficiencyConfigService efficiencyConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:create')")
    public CommonResult<Long> createEfficiencyConfig(@Valid @RequestBody EfficiencyConfigCreateReqVO createReqVO) {
        return success(efficiencyConfigService.createEfficiencyConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:update')")
    public CommonResult<Boolean> updateEfficiencyConfig(@Valid @RequestBody EfficiencyConfigUpdateReqVO updateReqVO) {
        efficiencyConfigService.updateEfficiencyConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除能效目标管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:delete')")
    public CommonResult<Boolean> deleteEfficiencyConfig(@RequestParam("id") Long id) {
        efficiencyConfigService.deleteEfficiencyConfig(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量能效目标管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:delete')")
    public CommonResult<Boolean> deleteBatchEfficiencyConfig(@RequestParam("ids") Set<Long> ids) {
        efficiencyConfigService.deleteBatchEfficiencyConfig(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得能效目标管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:query')")
    public CommonResult<EfficiencyConfigRespVO> getEfficiencyConfig(@RequestParam("id") Long id) {
        EfficiencyConfigDO efficiencyConfig = efficiencyConfigService.getEfficiencyConfig(id);
        return success(EfficiencyConfigConvert.INSTANCE.convert(efficiencyConfig));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有能效目标管理")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:query')")
    public CommonResult<List<EfficiencyConfigRespVO>> getAllEfficiencyConfig() {
        List<EfficiencyConfigDO> list = efficiencyConfigService.getAllEfficiencyConfigList();
        return success(EfficiencyConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得能效目标管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:query')")
    public CommonResult<List<EfficiencyConfigRespVO>> getEfficiencyConfigList(@RequestParam("ids") Collection<Long> ids) {
        List<EfficiencyConfigDO> list = efficiencyConfigService.getEfficiencyConfigList(ids);
        return success(EfficiencyConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得能效目标管理分页")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:query')")
    public CommonResult<PageResult<EfficiencyConfigRespVO>> getEfficiencyConfigPage(@Valid EfficiencyConfigPageReqVO pageVO) {
        PageResult<EfficiencyConfigRespVO> pageResult = efficiencyConfigService.getEfficiencyConfigPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出能效目标管理 Excel")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:export')")
    @OperateLog(type = EXPORT)
    public void exportEfficiencyConfigExcel(@Valid EfficiencyConfigExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<EfficiencyConfigDO> list = efficiencyConfigService.getEfficiencyConfigList(exportReqVO);
        // 导出 Excel
        List<EfficiencyConfigExcelVO> datas = EfficiencyConfigConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "能效目标管理.xls", "数据", EfficiencyConfigExcelVO.class, datas);
    }

}
