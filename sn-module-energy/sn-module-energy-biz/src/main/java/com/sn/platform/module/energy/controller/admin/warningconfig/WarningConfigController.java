package com.sn.platform.module.energy.controller.admin.warningconfig;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.*;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningCreateReqVO;
import com.sn.platform.module.energy.convert.warningconfig.WarningConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.warningconfig.WarningConfigDO;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import com.sn.platform.module.energy.service.warningconfig.WarningConfigService;
import com.sn.platform.module.energy.service.warningconfigdevice.WarningConfigDeviceService;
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

@Tag(name = "管理后台 - 用能预警配置")
@RestController
@RequestMapping("/energy/warning-config")
@Validated
public class WarningConfigController {

    @Resource
    private WarningConfigService warningConfigService;
    @Resource
    private WarningConfigDeviceService warningConfigDeviceService;
    @PostMapping("/create")
    @Operation(summary = "创建用能预警配置")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:create')")
    public CommonResult<Long> createWarningConfig(@Valid @RequestBody WarningConfigCreateReqVO createReqVO) {
        return success(warningConfigService.createWarningConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新用能预警配置")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:update')")
    public CommonResult<Boolean> updateWarningConfig(@Valid @RequestBody WarningConfigUpdateReqVO updateReqVO) {
        warningConfigService.updateWarningConfig(updateReqVO);
        return success(true);
    }
    @PutMapping("/update-status")
    @Operation(summary = "更新用能预警配置状态")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:update')")
    public CommonResult<Boolean> updateWarningConfigByStatus(@Valid @RequestBody WarningConfigUpdateReqVO updateReqVO) {
        warningConfigService.updateWarningConfigByStatus(updateReqVO);
        return success(true);
    }
    @DeleteMapping("/delete")
    @Operation(summary = "删除用能预警配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:warning-config:delete')")
    public CommonResult<Boolean> deleteWarningConfig(@RequestParam("id") Long id) {
        warningConfigService.deleteWarningConfig(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量用能预警配置")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:warning-config:delete')")
    public CommonResult<Boolean> deleteBatchWarningConfig(@RequestParam("ids") Set<Long> ids) {
        warningConfigService.deleteBatchWarningConfig(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得用能预警配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:query')")
    public CommonResult<WarningConfigRespVO> getWarningConfig(@RequestParam("id") Long id) {
        WarningConfigDO warningConfig = warningConfigService.getWarningConfig(id);
        return success(WarningConfigConvert.INSTANCE.convert(warningConfig));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有用能预警配置")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:query')")
    public CommonResult<List<WarningConfigRespVO>> getAllWarningConfig() {
        List<WarningConfigDO> list = warningConfigService.getAllWarningConfigList();
        return success(WarningConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得用能预警配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:query')")
    public CommonResult<List<WarningConfigRespVO>> getWarningConfigList(@RequestParam("ids") Collection<Long> ids) {
        List<WarningConfigDO> list = warningConfigService.getWarningConfigList(ids);
        return success(WarningConfigConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得用能预警配置分页")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:query')")
    public CommonResult<PageResult<WarningConfigRespVO>> getWarningConfigPage(@Valid WarningConfigPageReqVO pageVO) {
        PageResult<WarningConfigDO> pageResult = warningConfigService.getWarningConfigPage(pageVO);
        return success(WarningConfigConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出用能预警配置 Excel")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:export')")
    @OperateLog(type = EXPORT)
    public void exportWarningConfigExcel(@Valid WarningConfigExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<WarningConfigDO> list = warningConfigService.getWarningConfigList(exportReqVO);
        // 导出 Excel
        List<WarningConfigExcelVO> datas = WarningConfigConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "用能预警配置.xls", "数据", WarningConfigExcelVO.class, datas);
    }
    @PostMapping("/createDevice")
    @Operation(summary = "创建用能预警配置设备关联")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:create')")
    public CommonResult<Long> createWarningConfigDevice(@Valid @RequestBody WarningCreateReqVO createReqVO) {
        return success(warningConfigDeviceService.createWarningDeviceByList(createReqVO));
    }
    @GetMapping("/getWarningDeviceList")
    @Operation(summary = "获取用能预警配置设备关联列表")
    @PreAuthorize("@ss.hasPermission('energy:warning-config:query')")
    public CommonResult<List<WarningConfigDeviceDO>> getWarningDeviceList(@RequestParam("warnConfigId") Long warnConfigId) {
        return success(warningConfigDeviceService.getWarningDeviceList(warnConfigId));
    }
}
