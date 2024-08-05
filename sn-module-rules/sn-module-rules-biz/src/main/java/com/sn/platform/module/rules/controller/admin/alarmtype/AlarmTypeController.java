package com.sn.platform.module.rules.controller.admin.alarmtype;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.*;
import com.sn.platform.module.rules.convert.alarmtype.AlarmTypeConvert;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import com.sn.platform.module.rules.service.alarmtype.AlarmTypeService;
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

@Tag(name = "管理后台 - 规则告警类型")
@RestController
@RequestMapping("/rules/alarm-type")
@Validated
public class AlarmTypeController {

    @Resource
    private AlarmTypeService alarmTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建规则告警类型")
    public CommonResult<String> createAlarmType(@Valid @RequestBody AlarmTypeCreateReqVO createReqVO) {
        return success(alarmTypeService.createAlarmType(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则告警类型")
    public CommonResult<Boolean> updateAlarmType(@Valid @RequestBody AlarmTypeUpdateReqVO updateReqVO) {
        alarmTypeService.updateAlarmType(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则告警类型")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAlarmType(@RequestParam("id") String id) {
        alarmTypeService.deleteAlarmType(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量规则告警类型")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchAlarmType(@RequestParam("ids") Set<String> ids) {
        alarmTypeService.deleteBatchAlarmType(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规则告警类型")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AlarmTypeRespVO> getAlarmType(@RequestParam("id") String id) {
        AlarmTypeDO alarmType = alarmTypeService.getAlarmType(id);
        return success(AlarmTypeConvert.INSTANCE.convert(alarmType));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有规则告警类型")
    public CommonResult<List<AlarmTypeRespVO>> getAllAlarmType() {
        List<AlarmTypeDO> list = alarmTypeService.getAllAlarmTypeList();
        return success(AlarmTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得规则告警类型列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<AlarmTypeRespVO>> getAlarmTypeList(@RequestParam("ids") Collection<String> ids) {
        List<AlarmTypeDO> list = alarmTypeService.getAlarmTypeList(ids);
        return success(AlarmTypeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得规则告警类型分页")
    public CommonResult<PageResult<AlarmTypeRespVO>> getAlarmTypePage(@Valid AlarmTypePageReqVO pageVO) {
        PageResult<AlarmTypeDO> pageResult = alarmTypeService.getAlarmTypePage(pageVO);
        return success(AlarmTypeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规则告警类型 Excel")
    public void exportAlarmTypeExcel(@Valid AlarmTypeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AlarmTypeDO> list = alarmTypeService.getAlarmTypeList(exportReqVO);
        // 导出 Excel
        List<AlarmTypeExcelVO> datas = AlarmTypeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "规则告警类型.xls", "数据", AlarmTypeExcelVO.class, datas);
    }

}
