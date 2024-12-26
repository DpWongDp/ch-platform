package com.sn.platform.module.building.controller.admin.checkeventalarm;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmExcelRespVO;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmRespVO;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmSaveReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkeventalarm.CheckEventAlarmDO;
import com.sn.platform.module.building.service.checkeventalarm.CheckEventAlarmService;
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

@Tag(name = "管理后台 - 盘点告警信息管理")
@RestController
@RequestMapping("/building/property/check-event-alarm")
@Validated
public class CheckEventAlarmController {

    @Resource
    private CheckEventAlarmService checkEventAlarmService;

    @PostMapping("/create")
    @Operation(summary = "创建盘点告警信息管理")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:create')")
    public CommonResult<Long> createCheckEventAlarm(@Valid @RequestBody CheckEventAlarmSaveReqVO createReqVO) {
        return success(checkEventAlarmService.createCheckEventAlarm(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新盘点告警信息管理")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:update')")
    public CommonResult<Boolean> updateCheckEventAlarm(@Valid @RequestBody CheckEventAlarmSaveReqVO updateReqVO) {
        checkEventAlarmService.updateCheckEventAlarm(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除盘点告警信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:delete')")
    public CommonResult<Boolean> deleteCheckEventAlarm(@RequestParam("id") Long id) {
        checkEventAlarmService.deleteCheckEventAlarm(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得盘点告警信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:query')")
    public CommonResult<CheckEventAlarmRespVO> getCheckEventAlarm(@RequestParam("id") Long id) {
        CheckEventAlarmDO checkEventAlarm = checkEventAlarmService.getCheckEventAlarm(id);
        return success(BeanUtils.toBean(checkEventAlarm, CheckEventAlarmRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得盘点告警信息管理分页")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:query')")
    public CommonResult<PageResult<CheckEventAlarmRespVO>> getCheckEventAlarmPage(@Valid CheckEventAlarmPageReqVO pageReqVO) {
        PageResult<CheckEventAlarmDO> pageResult = checkEventAlarmService.getCheckEventAlarmPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckEventAlarmRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出盘点告警信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckEventAlarmExcel(@Valid CheckEventAlarmPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckEventAlarmDO> list = checkEventAlarmService.getCheckEventAlarmList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "盘点告警信息管理.xls", "数据", CheckEventAlarmExcelRespVO.class,
                        BeanUtils.toBean(list, CheckEventAlarmExcelRespVO.class));
    }
    @PutMapping("/update-status")
    @Operation(summary = "盘点告警信息管理-处理按钮")
    @PreAuthorize("@ss.hasPermission('property:check-event-alarm:update')")
    public CommonResult<Boolean> updateEventAlarmStatus(@Valid @RequestBody EventAlarmSaveReqVO updateReqVO) {
        checkEventAlarmService.updateCheckEventAlarmStatus(updateReqVO);
        return success(true);
    }
}