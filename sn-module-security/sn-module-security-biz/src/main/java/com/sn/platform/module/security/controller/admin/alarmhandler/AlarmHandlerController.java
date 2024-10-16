package com.sn.platform.module.security.controller.admin.alarmhandler;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerRespVO;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmhandler.AlarmHandlerDO;
import com.sn.platform.module.security.service.alarmhandler.AlarmHandlerService;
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

@Tag(name = "管理后台 - 告警处理人")
@RestController
@RequestMapping("/security/alarm-handler")
@Validated
public class AlarmHandlerController {

    @Resource
    private AlarmHandlerService alarmHandlerService;

    @PostMapping("/create")
    @Operation(summary = "创建告警处理人")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:create')")
    public CommonResult<String> createAlarmHandler(@Valid @RequestBody AlarmHandlerSaveReqVO createReqVO) {
        return success(alarmHandlerService.createAlarmHandler(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警处理人")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:update')")
    public CommonResult<Boolean> updateAlarmHandler(@Valid @RequestBody AlarmHandlerSaveReqVO updateReqVO) {
        alarmHandlerService.updateAlarmHandler(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警处理人")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:delete')")
    public CommonResult<Boolean> deleteAlarmHandler(@RequestParam("id") String id) {
        alarmHandlerService.deleteAlarmHandler(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警处理人")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:query')")
    public CommonResult<AlarmHandlerRespVO> getAlarmHandler(@RequestParam("id") String id) {
        AlarmHandlerDO alarmHandler = alarmHandlerService.getAlarmHandler(id);
        return success(BeanUtils.toBean(alarmHandler, AlarmHandlerRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部告警处理人列表")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:query')")
    public CommonResult<List<AlarmHandlerRespVO>> getAllAlarmHandlerList(@Valid AlarmHandlerPageReqVO pageReqVO) {
    List<AlarmHandlerDO> result = alarmHandlerService.getAllAlarmHandlerList(pageReqVO);
        return success(BeanUtils.toBean(result, AlarmHandlerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警处理人分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:query')")
    public CommonResult<PageResult<AlarmHandlerRespVO>> getAlarmHandlerPage(@Valid AlarmHandlerPageReqVO pageReqVO) {
        PageResult<AlarmHandlerDO> pageResult = alarmHandlerService.getAlarmHandlerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AlarmHandlerRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警处理人 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-handler:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAlarmHandlerExcel(@Valid AlarmHandlerPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AlarmHandlerDO> list = alarmHandlerService.getAlarmHandlerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "告警处理人.xls", "数据", AlarmHandlerRespVO.class,
                        BeanUtils.toBean(list, AlarmHandlerRespVO.class));
    }

}