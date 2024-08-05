package com.sn.platform.module.rules.controller.admin.devicerulebind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.*;
import com.sn.platform.module.rules.convert.devicerulebind.DeviceRuleBindConvert;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import com.sn.platform.module.rules.service.devicerulebind.DeviceRuleBindService;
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

@Tag(name = "管理后台 - 设备规则绑定关系")
@RestController
@RequestMapping("/rules/device-rule-bind")
@Validated
public class DeviceRuleBindController {

    @Resource
    private DeviceRuleBindService deviceRuleBindService;

    @PostMapping("/create")
    @Operation(summary = "创建设备规则绑定关系")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:create')")
    public CommonResult<Long> createDeviceRuleBind(@Valid @RequestBody DeviceRuleBindCreateReqVO createReqVO) {
        return success(deviceRuleBindService.createDeviceRuleBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备规则绑定关系")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:update')")
    public CommonResult<Boolean> updateDeviceRuleBind(@Valid @RequestBody DeviceRuleBindUpdateReqVO updateReqVO) {
        deviceRuleBindService.updateDeviceRuleBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备规则绑定关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:delete')")
    public CommonResult<Boolean> deleteDeviceRuleBind(@RequestParam("id") Long id) {
        deviceRuleBindService.deleteDeviceRuleBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备规则绑定关系")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:delete')")
    public CommonResult<Boolean> deleteBatchDeviceRuleBind(@RequestParam("ids") Set<Long> ids) {
        deviceRuleBindService.deleteBatchDeviceRuleBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备规则绑定关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:query')")
    public CommonResult<DeviceRuleBindRespVO> getDeviceRuleBind(@RequestParam("id") Long id) {
        DeviceRuleBindDO deviceRuleBind = deviceRuleBindService.getDeviceRuleBind(id);
        return success(DeviceRuleBindConvert.INSTANCE.convert(deviceRuleBind));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备规则绑定关系")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:query')")
    public CommonResult<List<DeviceRuleBindRespVO>> getAllDeviceRuleBind() {
        List<DeviceRuleBindDO> list = deviceRuleBindService.getAllDeviceRuleBindList();
        return success(DeviceRuleBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备规则绑定关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:query')")
    public CommonResult<List<DeviceRuleBindRespVO>> getDeviceRuleBindList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceRuleBindDO> list = deviceRuleBindService.getDeviceRuleBindList(ids);
        return success(DeviceRuleBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备规则绑定关系分页")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:query')")
    public CommonResult<PageResult<DeviceRuleBindRespVO>> getDeviceRuleBindPage(@Valid DeviceRuleBindPageReqVO pageVO) {
        PageResult<DeviceRuleBindDO> pageResult = deviceRuleBindService.getDeviceRuleBindPage(pageVO);
        return success(DeviceRuleBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备规则绑定关系 Excel")
    @PreAuthorize("@ss.hasPermission('rules:device-rule-bind:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceRuleBindExcel(@Valid DeviceRuleBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceRuleBindDO> list = deviceRuleBindService.getDeviceRuleBindList(exportReqVO);
        // 导出 Excel
        List<DeviceRuleBindExcelVO> datas = DeviceRuleBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备规则绑定关系.xls", "数据", DeviceRuleBindExcelVO.class, datas);
    }

}
