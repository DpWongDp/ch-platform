package com.sn.platform.module.security.controller.admin.alarmrules;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.*;
import com.sn.platform.module.security.convert.alarmrules.AlarmRulesDOConvert;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import com.sn.platform.module.security.service.alarmrules.AlarmRulesDOService;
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

@Tag(name = "管理后台 - 告警规则")
@RestController
@RequestMapping("/security/alarm-rules")
@Validated
public class AlarmRulesDOController {

    @Resource
    private AlarmRulesDOService alarmRulesDOService;

    @PostMapping("/create")
    @Operation(summary = "创建告警规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:create')")
    public CommonResult<String> createAlarmRulesDO(@Valid @RequestBody AlarmRulesDOCreateReqVO createReqVO) {
        return success(alarmRulesDOService.createAlarmRulesDO(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:update')")
    public CommonResult<Boolean> updateAlarmRulesDO(@Valid @RequestBody AlarmRulesDOUpdateReqVO updateReqVO) {
        alarmRulesDOService.updateAlarmRulesDO(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警规则")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:delete')")
    public CommonResult<Boolean> deleteAlarmRulesDO(@RequestParam("id") String id) {
        alarmRulesDOService.deleteAlarmRulesDO(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量告警规则")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:delete')")
    public CommonResult<Boolean> deleteBatchAlarmRulesDO(@RequestParam("ids") Set<String> ids) {
        alarmRulesDOService.deleteBatchAlarmRulesDO(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警规则")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:query')")
    public CommonResult<AlarmRulesDORespVO> getAlarmRulesDO(@RequestParam("id") String id) {
        AlarmRulesDO alarmRulesDO = alarmRulesDOService.getAlarmRulesDO(id);
        return success(AlarmRulesDOConvert.INSTANCE.convert(alarmRulesDO));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有告警规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:query')")
    public CommonResult<List<AlarmRulesDORespVO>> getAllAlarmRulesDO() {
        List<AlarmRulesDO> list = alarmRulesDOService.getAllAlarmRulesDOList();
        return success(AlarmRulesDOConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得告警规则列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:query')")
    public CommonResult<List<AlarmRulesDORespVO>> getAlarmRulesDOList(@RequestParam("ids") Collection<String> ids) {
        List<AlarmRulesDO> list = alarmRulesDOService.getAlarmRulesDOList(ids);
        return success(AlarmRulesDOConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警规则分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:query')")
    public CommonResult<PageResult<AlarmRulesDORespVO>> getAlarmRulesDOPage(@Valid AlarmRulesDOPageReqVO pageVO) {
        PageResult<AlarmRulesDO> pageResult = alarmRulesDOService.getAlarmRulesDOPage(pageVO);
        return success(AlarmRulesDOConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警规则 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-rules:export')")
    @OperateLog(type = EXPORT)
    public void exportAlarmRulesDOExcel(@Valid AlarmRulesDOExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AlarmRulesDO> list = alarmRulesDOService.getAlarmRulesDOList(exportReqVO);
        // 导出 Excel
        List<AlarmRulesDOExcelVO> datas = AlarmRulesDOConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "告警规则.xls", "数据", AlarmRulesDOExcelVO.class, datas);
    }

}
