package com.sn.platform.module.security.controller.admin.appointment;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.appointment.vo.*;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.service.appointment.VisitorAppointmentService;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 访客预约")
@RestController
@RequestMapping("/security/visitor-appointment")
@Validated
public class VisitorAppointmentController {

    private final VisitorAppointmentService visitorAppointmentService;
    private final VisitorVisitRecordService visitorVisitRecordService;

    public VisitorAppointmentController(VisitorAppointmentService visitorAppointmentService, VisitorVisitRecordService visitorVisitRecordService){

        this.visitorAppointmentService = visitorAppointmentService;
        this.visitorVisitRecordService = visitorVisitRecordService;
    }

    @PostMapping("/create")
    @Operation(summary = "创建访客预约")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:create')")
    public CommonResult<String> createAppointment(@Valid @RequestBody AppointmentSaveReqVO createReqVO) {
        return success(visitorAppointmentService.createAppointment(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新访客预约")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:update')")
    public CommonResult<Boolean> updateAppointment(@Valid @RequestBody AppointmentSaveReqVO updateReqVO) {
        visitorAppointmentService.updateAppointment(updateReqVO);
        return success(true);
    }

    @PutMapping("/approve")
    @Operation(summary = "审批预约记录")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:update')")
    public CommonResult<Boolean> approve(@Valid @RequestBody VisitorAppointmentHandleReqVO reqVO){
        visitorAppointmentService.approve(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除访客预约")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:appointment:delete')")
    public CommonResult<Boolean> deleteAppointment(@RequestParam("id") String id) {
        visitorAppointmentService.deleteAppointment(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得访客预约")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<VisitorAppointmentRespVO> getAppointment(@RequestParam("id") String id) {
        VisitorAppointmentDO appointment = visitorAppointmentService.getAppointment(id);
        return success(BeanUtils.toBean(appointment, VisitorAppointmentRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部访客预约列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<VisitorAppointmentRespVO>> getAllAppointmentList(@Valid VisitorAppointmentPageReqVO pageReqVO) {
    List<VisitorAppointmentDO> result = visitorAppointmentService.getAllAppointmentList(pageReqVO);
        return success(BeanUtils.toBean(result, VisitorAppointmentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得访客预约分页")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<PageResult<VisitorAppointmentRespVO>> getAppointmentPage(@Valid VisitorAppointmentPageReqVO pageReqVO) {
        PageResult<VisitorAppointmentDO> pageResult = visitorAppointmentService.getAppointmentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VisitorAppointmentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出访客预约 Excel")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAppointmentExcel(@Valid VisitorAppointmentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VisitorAppointmentDO> list = visitorAppointmentService.getAppointmentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "访客预约.xls", "数据", VisitorAppointmentRespVO.class,
                        BeanUtils.toBean(list, VisitorAppointmentRespVO.class));
    }

    @GetMapping("/count/visitor-condition")
    @Operation(summary = "统计-预约情况")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<VisitorConditionRespVO> getVisitorCondition(){
        return success(visitorAppointmentService.getVisitorCondition());
    }

    @GetMapping("/count/visit-record")
    @Operation(summary = "统计-今日到访列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<VisitRecordRespVO>> getTodayVisitRecord(){
        return success(visitorVisitRecordService.getTodayVisitRecord());
    }
}