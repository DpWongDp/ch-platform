package com.sn.platform.module.assets.controller.admin.eventalarm;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.*;
import com.sn.platform.module.assets.convert.eventalarm.EventAlarmConvert;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.assets.service.eventalarm.EventAlarmService;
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

@Tag(name = "管理后台 - 设备管理告警")
@RestController
@RequestMapping("/assets/event-alarm")
@Validated
public class EventAlarmController {

    @Resource
    private EventAlarmService eventAlarmService;

    @PostMapping("/create")
    @Operation(summary = "创建设备管理告警")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:create')")
    public CommonResult<String> createEventAlarm(@Valid @RequestBody EventAlarmCreateReqVO createReqVO) {
        return success(eventAlarmService.createEventAlarm(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备管理告警")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:update')")
    public CommonResult<Boolean> updateEventAlarm(@Valid @RequestBody EventAlarmUpdateReqVO updateReqVO) {
        eventAlarmService.updateEventAlarm(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备管理告警")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:delete')")
    public CommonResult<Boolean> deleteEventAlarm(@RequestParam("id") String id) {
        eventAlarmService.deleteEventAlarm(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备管理告警")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:delete')")
    public CommonResult<Boolean> deleteBatchEventAlarm(@RequestParam("ids") Set<String> ids) {
        eventAlarmService.deleteBatchEventAlarm(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备管理告警")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<EventAlarmRespVO> getEventAlarm(@RequestParam("id") String id) {
        EventAlarmDO eventAlarm = eventAlarmService.getEventAlarm(id);
        return success(EventAlarmConvert.INSTANCE.convert(eventAlarm));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备管理告警")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<List<EventAlarmRespVO>> getAllEventAlarm() {
        List<EventAlarmDO> list = eventAlarmService.getAllEventAlarmList();
        return success(EventAlarmConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备管理告警列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<List<EventAlarmRespVO>> getEventAlarmList(@RequestParam("ids") Collection<String> ids) {
        List<EventAlarmDO> list = eventAlarmService.getEventAlarmList(ids);
        return success(EventAlarmConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备管理告警分页")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getEventAlarmPage(@Valid EventAlarmPageReqVO pageVO) {
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPage(pageVO);
        return success(EventAlarmConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备管理告警 Excel")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:export')")
    @OperateLog(type = EXPORT)
    public void exportEventAlarmExcel(@Valid EventAlarmExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<EventAlarmDO> list = eventAlarmService.getEventAlarmList(exportReqVO);
        // 导出 Excel
        List<EventAlarmExcelVO> datas = EventAlarmConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备管理告警.xls", "数据", EventAlarmExcelVO.class, datas);
    }
    @GetMapping("/info")
    @Operation(summary = "获得设备管理告警分页上统计")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<EventAlarmCountRespVO> getEventAlarmInfo(@Valid EventAlarmExportReqVO exportReqVO) {
        //已筛选 10 项 累计告警 100 次，已处理 85 次，处理中 5 次，待处理 10 次，历史累计总告警 800 次
        EventAlarmCountRespVO eventAlarmCountRespVO = eventAlarmService.getEventAlarmInfo(exportReqVO);
        return success(eventAlarmCountRespVO);
    }


    @GetMapping("/get-product-code-page")
    @Operation(summary = "低碳工厂-生产工艺-根据产品编号查询所有告警分页")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getAllEventAlarm(@Valid EventAlarmProcessPageReqVO pageVO) {
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPageByLeft(pageVO);
        return success(EventAlarmConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/get-product-code-list")
    @Operation(summary = "低碳工厂-生产工艺-获得设备管理告警列表")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<List<EventAlarmRespVO>> getEventAlarmList(@Valid EventAlarmProcessReqVO eventAlarmProcessReqVO) {
        List<EventAlarmDO> list = eventAlarmService.getCarbonEventAlarmList(eventAlarmProcessReqVO);
        return success(EventAlarmConvert.INSTANCE.convertList(list));
    }
    @GetMapping("/get-space-code-page")
    @Operation(summary = "低碳工厂-环境监测-根据空间id查询所有告警分页")
    @PreAuthorize("@ss.hasPermission('assets:event-alarm:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getSpaceCodePage(@Valid EventAlarmSpacePageReqVO pageVO) {
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getSpaceCodePage(pageVO);
        return success(EventAlarmConvert.INSTANCE.convertPage(pageResult));
    }
}
