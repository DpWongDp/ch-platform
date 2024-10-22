package com.sn.platform.module.security.controller.admin.eventalarm;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmRespVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.OrderHandleReqVO;
import com.sn.platform.module.security.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.security.enums.security.AlarmOrderGenEnum;
import com.sn.platform.module.security.service.eventalarm.EventAlarmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - [新]告警记录管理")
@RestController
@RequestMapping("/security/event-alarm")
@Validated
public class EventAlarmController {

    @Resource
    private EventAlarmService eventAlarmService;

    @PostMapping("/create")
    @Operation(summary = "创建安全管理告警")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:create')")
    public CommonResult<String> createEventAlarm(@Valid @RequestBody EventAlarmSaveReqVO createReqVO) {
        return success(eventAlarmService.createEventAlarm(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全管理告警")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:update')")
    public CommonResult<Boolean> updateEventAlarm(@Valid @RequestBody EventAlarmSaveReqVO updateReqVO) {
        eventAlarmService.updateEventAlarm(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全管理告警")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:event-alarm:delete')")
    public CommonResult<Boolean> deleteEventAlarm(@RequestParam("id") String id) {
        eventAlarmService.deleteEventAlarm(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全管理告警")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:query')")
    public CommonResult<EventAlarmRespVO> getEventAlarm(@RequestParam("id") String id) {
        EventAlarmDO eventAlarm = eventAlarmService.getEventAlarm(id);
        return success(BeanUtils.toBean(eventAlarm, EventAlarmRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部安全管理告警列表")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:query')")
    public CommonResult<List<EventAlarmRespVO>> getAllEventAlarmList(@Valid EventAlarmPageReqVO pageReqVO) {
    List<EventAlarmDO> result = eventAlarmService.getAllEventAlarmList(pageReqVO);
        return success(BeanUtils.toBean(result, EventAlarmRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全管理告警分页")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getEventAlarmPage(@Valid EventAlarmPageReqVO pageReqVO) {
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EventAlarmRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全管理告警 Excel")
    @PreAuthorize("@ss.hasPermission('security:event-alarm:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEventAlarmExcel(@Valid EventAlarmPageReqVO pageReqVO,
            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EventAlarmDO> list = eventAlarmService.getEventAlarmPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "安全管理告警.xls", "数据", EventAlarmRespVO.class,
                        BeanUtils.toBean(list, EventAlarmRespVO.class));
    }
    
    @GetMapping("/mistake/mark")
    @Operation(summary = "批量误报安全管理告警")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:update')")
    public CommonResult<Boolean> markAsMistake(@RequestParam("ids") Collection<String> ids,
            @RequestParam(value = "suggest", required = false) String suggest) {
        return Mono.just(ids)
                .map(list -> eventAlarmService.markAsMistake(list, suggest))
                .map(CommonResult::success)
                .block();
    }
    
    @GetMapping("/alarm/cancel")
    @Operation(summary = "批量消警安全管理告警")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:update')")
    public CommonResult<Boolean> cancelAlarmRecord(@RequestParam("ids") Collection<String> ids,
            @RequestParam(value = "suggest", required = false) String suggest) {
        return Mono.just(ids)
                .map(list -> eventAlarmService.cancelAlarmRecord(list, suggest))
                .map(CommonResult::success)
                .block();
    }
    
    @GetMapping("/order/send")
    @Operation(summary = "批量派单安全管理告警")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:update')")
    public CommonResult<Boolean> sendAlarmOrder(
            @RequestParam("ids") Collection<String> ids,
            @RequestParam(value = "suggest", required = false) String suggest,
            @RequestParam(value = "userId") Long userId,
            @RequestParam(value = "mobile", required = false) String mobile) {
        return Mono.just(ids)
                .map(list -> eventAlarmService.sendAlarmOrder(list, suggest, userId, mobile))
                .map(CommonResult::success)
                .block();
    }
    
    @GetMapping("/order/page")
    @Operation(summary = "获得安全管理告警工单分页")
    @PreAuthorize("@ss.hasPermission('security:event-alarm-order:query')")
    public CommonResult<PageResult<EventAlarmRespVO>> getAlarmEventOrderPage(@Valid EventAlarmPageReqVO pageReqVO) {
        if (ObjectUtil.equal(pageReqVO.getIsOrder(), AlarmOrderGenEnum.NO.getValue())) {
            throw ServiceExceptionUtil.exception("[isOrder]字段异常");
        }
        pageReqVO.setIsOrder(AlarmOrderGenEnum.YES.getValue());
        PageResult<EventAlarmDO> pageResult = eventAlarmService.getEventAlarmPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EventAlarmRespVO.class));
    }
    
    @GetMapping("/order/submit")
    @Operation(summary = "提交安全管理告警工单")
    @PreAuthorize("@ss.hasPermission('security:event-alarm-order:query')")
    public CommonResult<Boolean> submitAlarmEventOrder(@Valid OrderHandleReqVO handleReqDTO) {
        Boolean result = eventAlarmService.submitAlarmEventOrder(handleReqDTO);
        return success(result);
    }
}