package com.sn.platform.module.building.controller.admin.eventalarm;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmRespVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.building.service.eventalarm.EventAlarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产类型告警信息管理")
@RestController
@RequestMapping("/building/property/event-alarm")
@Validated
public class EventAlarmController {

    @Resource
    private EventAlarmService eventAlarmService;

    @PostMapping("/create")
    @Operation(summary = "创建资产类型告警信息管理")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:create')")
    public CommonResult<Long> createEventAlarm(@Valid @RequestBody EventAlarmSaveReqVO createReqVO) {
        return success(eventAlarmService.createEventAlarm(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产类型告警信息管理")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:update')")
    public CommonResult<Boolean> updateEventAlarm(@Valid @RequestBody EventAlarmSaveReqVO updateReqVO) {
        eventAlarmService.updateEventAlarm(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产类型告警信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:event-alarm:delete')")
    public CommonResult<Boolean> deleteEventAlarm(@RequestParam("id") Long id) {
        eventAlarmService.deleteEventAlarm(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产类型告警信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:query')")
    public CommonResult<EventAlarmRespVO> getEventAlarm(@RequestParam("id") Long id) {
        EventAlarmDO eventAlarm = eventAlarmService.getEventAlarm(id);
        return success(BeanUtils.toBean(eventAlarm, EventAlarmRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产类型告警信息管理分页")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getEventAlarmPage(@Valid EventAlarmPageReqVO pageReqVO) {
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EventAlarmRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产类型告警信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEventAlarmExcel(@Valid EventAlarmPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EventAlarmDO> list = eventAlarmService.getEventAlarmPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产类型告警信息管理.xls", "数据", EventAlarmRespVO.class,
                        BeanUtils.toBean(list, EventAlarmRespVO.class));
    }
    @GetMapping("/get-device")
    @Operation(summary = "获得资产类型告警信息中资产关联的摄像头设备管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:query')")
    public CommonResult<EventAlarmRespVO> getDeviceEventAlarm(@RequestParam("id") Long id) {
        EventAlarmDO eventAlarm = eventAlarmService.getDeviceEventAlarm(id);
        return success(BeanUtils.toBean(eventAlarm, EventAlarmRespVO.class));
    }
    @PutMapping("/update-status")
    @Operation(summary = "资产类型告警信息管理-处理按钮")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:update')")
    public CommonResult<Boolean> updateEventAlarmStatus(@Valid @RequestBody EventAlarmSaveReqVO updateReqVO) {
        eventAlarmService.updateEventAlarmStatus(updateReqVO);
        return success(true);
    }
}