package com.sn.platform.module.security.controller.admin.alarmdetailrules;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.*;
import com.sn.platform.module.security.convert.alarmdetailrules.AlarmDetailRulesConvert;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import com.sn.platform.module.security.service.alarmdetailrules.AlarmDetailRulesService;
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

@Tag(name = "管理后台 - 告警类型接收规则")
@RestController
@RequestMapping("/security/alarm-detail-rules")
@Validated
public class AlarmDetailRulesController {

    @Resource
    private AlarmDetailRulesService alarmDetailRulesService;

    @PostMapping("/create")
    @Operation(summary = "创建告警类型接收规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:create')")
    public CommonResult<Long> createAlarmDetailRules(@Valid @RequestBody AlarmDetailRulesCreateReqVO createReqVO) {
        return success(alarmDetailRulesService.createAlarmDetailRules(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警类型接收规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:update')")
    public CommonResult<Boolean> updateAlarmDetailRules(@Valid @RequestBody AlarmDetailRulesUpdateReqVO updateReqVO) {
        alarmDetailRulesService.updateAlarmDetailRules(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警类型接收规则")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:delete')")
    public CommonResult<Boolean> deleteAlarmDetailRules(@RequestParam("id") Long id) {
        alarmDetailRulesService.deleteAlarmDetailRules(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量告警类型接收规则")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:delete')")
    public CommonResult<Boolean> deleteBatchAlarmDetailRules(@RequestParam("ids") Set<Long> ids) {
        alarmDetailRulesService.deleteBatchAlarmDetailRules(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警类型接收规则")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:query')")
    public CommonResult<AlarmDetailRulesRespVO> getAlarmDetailRules(@RequestParam("id") Long id) {
        AlarmDetailRulesDO alarmDetailRules = alarmDetailRulesService.getAlarmDetailRules(id);
        return success(AlarmDetailRulesConvert.INSTANCE.convert(alarmDetailRules));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有告警类型接收规则")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:query')")
    public CommonResult<List<AlarmDetailRulesRespVO>> getAllAlarmDetailRules() {
        List<AlarmDetailRulesDO> list = alarmDetailRulesService.getAllAlarmDetailRulesList();
        return success(AlarmDetailRulesConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得告警类型接收规则列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:query')")
    public CommonResult<List<AlarmDetailRulesRespVO>> getAlarmDetailRulesList(@RequestParam("ids") Collection<Long> ids) {
        List<AlarmDetailRulesDO> list = alarmDetailRulesService.getAlarmDetailRulesList(ids);
        return success(AlarmDetailRulesConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警类型接收规则分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:query')")
    public CommonResult<PageResult<AlarmDetailRulesRespVO>> getAlarmDetailRulesPage(@Valid AlarmDetailRulesPageReqVO pageVO) {
        PageResult<AlarmDetailRulesDO> pageResult = alarmDetailRulesService.getAlarmDetailRulesPage(pageVO);
        return success(AlarmDetailRulesConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警类型接收规则 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-detail-rules:export')")
    @OperateLog(type = EXPORT)
    public void exportAlarmDetailRulesExcel(@Valid AlarmDetailRulesExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AlarmDetailRulesDO> list = alarmDetailRulesService.getAlarmDetailRulesList(exportReqVO);
        // 导出 Excel
        List<AlarmDetailRulesExcelVO> datas = AlarmDetailRulesConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "告警类型接收规则.xls", "数据", AlarmDetailRulesExcelVO.class, datas);
    }

}
