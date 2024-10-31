package com.sn.platform.module.security.controller.admin.alarmrecord;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordRespVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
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

@Tag(name = "管理后台 - 告警记录")
@RestController
@RequestMapping("/security/alarm-record")
@Validated
public class AlarmRecordController {

    @Resource
    private AlarmRecordService alarmRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建告警记录")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:create')")
    public CommonResult<String> createAlarmRecord(@Valid @RequestBody AlarmRecordSaveReqVO createReqVO) {
        return success(alarmRecordService.createAlarmRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警记录")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:update')")
    public CommonResult<Boolean> updateAlarmRecord(@Valid @RequestBody AlarmRecordSaveReqVO updateReqVO) {
        alarmRecordService.updateAlarmRecord(updateReqVO);
        return success(true);
    }

    @PutMapping("/batch-handle")
    @Operation(summary = "批量处理告警记录")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:update')")
    public CommonResult<Boolean> batchHandle(@Valid @RequestBody AlarmRecordHandleReqVO handleReqVO){
        alarmRecordService.batchHandle(handleReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-record:delete')")
    public CommonResult<Boolean> deleteAlarmRecord(@RequestParam("id") String id) {
        alarmRecordService.deleteAlarmRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:query')")
    public CommonResult<AlarmRecordRespVO> getAlarmRecord(@RequestParam("id") String id) {
        return success(alarmRecordService.getAlarmRecord(id));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部告警记录列表")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:query')")
    public CommonResult<List<AlarmRecordRespVO>> getAllAlarmRecordList(@Valid AlarmRecordPageReqVO pageReqVO) {
    List<AlarmRecordDO> result = alarmRecordService.getAllAlarmRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, AlarmRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警记录分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:query')")
    public CommonResult<PageResult<AlarmRecordRespVO>> getAlarmRecordPage(@Valid AlarmRecordPageReqVO pageReqVO) {
        PageResult<AlarmRecordDO> pageResult = alarmRecordService.getAlarmRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AlarmRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAlarmRecordExcel(@Valid AlarmRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AlarmRecordDO> list = alarmRecordService.getAlarmRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "告警记录.xls", "数据", AlarmRecordRespVO.class,
                        BeanUtils.toBean(list, AlarmRecordRespVO.class));
    }

}