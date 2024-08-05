package com.sn.platform.module.rules.controller.admin.devicerule;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.*;
import com.sn.platform.module.rules.convert.devicerule.DeviceRuleConvert;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.service.devicerule.DeviceRuleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 设备规则")
@RestController
@RequestMapping("/rules/device-rule")
@Validated
public class DeviceRuleController {

    @Resource
    private DeviceRuleService deviceRuleService;
    
    @PostMapping("/config")
    @Operation(summary = "绑定设备规则")
    public CommonResult<List<Long>> bindDeviceRule(@Valid @RequestBody DeviceRuleBindReqVO bindReqVO) {
        return success(deviceRuleService.bindDeviceRules(bindReqVO));
    }
    
    @PostMapping("/create")
    @Operation(summary = "创建设备规则")
    public CommonResult<Long> createDeviceRule(@Valid @RequestBody DeviceRuleCreateReqVO createReqVO) {
        return success(deviceRuleService.createDeviceRule(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备规则")
    public CommonResult<Boolean> updateDeviceRule(@Valid @RequestBody DeviceRuleUpdateReqVO updateReqVO) {
        deviceRuleService.updateDeviceRule(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备规则")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteDeviceRule(@RequestParam("id") Long id) {
        deviceRuleService.deleteDeviceRule(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备规则")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchDeviceRule(@RequestParam("ids") Set<Long> ids) {
        deviceRuleService.deleteBatchDeviceRule(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备规则")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<DeviceRuleRespVO> getDeviceRule(@RequestParam("id") Long id) {
        DeviceRuleDO deviceRule = deviceRuleService.getDeviceRule(id);
        return success(DeviceRuleConvert.INSTANCE.convert(deviceRule));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备规则")
    public CommonResult<List<DeviceRuleRespVO>> getAllDeviceRule() {
        List<DeviceRuleDO> list = deviceRuleService.getAllDeviceRuleList();
        return success(DeviceRuleConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备规则列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<DeviceRuleRespVO>> getDeviceRuleList(@RequestParam("ids") Collection<Long> ids) {
        List<DeviceRuleDO> list = deviceRuleService.getDeviceRuleList(ids);
        return success(DeviceRuleConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备规则分页")
    public CommonResult<PageResult<DeviceRuleRespVO>> getDeviceRulePage(@Valid DeviceRulePageReqVO pageVO) {
        PageResult<DeviceRuleDO> pageResult = deviceRuleService.getDeviceRulePage(pageVO);
        return success(DeviceRuleConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备规则 Excel")
    public void exportDeviceRuleExcel(@Valid DeviceRuleExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceRuleDO> list = deviceRuleService.getDeviceRuleList(exportReqVO);
        // 导出 Excel
        List<DeviceRuleExcelVO> datas = DeviceRuleConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备规则.xls", "数据", DeviceRuleExcelVO.class, datas);
    }

}
