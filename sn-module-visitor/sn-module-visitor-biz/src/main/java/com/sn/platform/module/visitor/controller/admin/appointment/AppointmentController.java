package com.sn.platform.module.visitor.controller.admin.appointment;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentHandleReqVO;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentPageReqVO;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentRespVO;
import com.sn.platform.module.visitor.controller.admin.appointment.vo.AppointmentSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointment.AppointmentDO;
import com.sn.platform.module.visitor.service.appointment.AppointmentService;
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

@Tag(name = "管理后台 - 访客预约")
@RestController
@RequestMapping("/visitor/appointment")
@Validated
public class AppointmentController {

    @Resource
    private AppointmentService appointmentService;

    @PostMapping("/create")
    @Operation(summary = "创建访客预约")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:create')")
    public CommonResult<String> createAppointment(@Valid @RequestBody AppointmentSaveReqVO createReqVO) {
        return success(appointmentService.createAppointment(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新访客预约")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:update')")
    public CommonResult<Boolean> updateAppointment(@Valid @RequestBody AppointmentSaveReqVO updateReqVO) {
        appointmentService.updateAppointment(updateReqVO);
        return success(true);
    }

    @PutMapping("/approve")
    @Operation(summary = "审批预约记录")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:update')")
    public CommonResult<Boolean> approve(@Valid @RequestBody AppointmentHandleReqVO reqVO){
        appointmentService.approve(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除访客预约")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:appointment:delete')")
    public CommonResult<Boolean> deleteAppointment(@RequestParam("id") String id) {
        appointmentService.deleteAppointment(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得访客预约")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<AppointmentRespVO> getAppointment(@RequestParam("id") String id) {
        AppointmentDO appointment = appointmentService.getAppointment(id);
        return success(BeanUtils.toBean(appointment, AppointmentRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部访客预约列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<AppointmentRespVO>> getAllAppointmentList(@Valid AppointmentPageReqVO pageReqVO) {
    List<AppointmentDO> result = appointmentService.getAllAppointmentList(pageReqVO);
        return success(BeanUtils.toBean(result, AppointmentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得访客预约分页")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<PageResult<AppointmentRespVO>> getAppointmentPage(@Valid AppointmentPageReqVO pageReqVO) {
        PageResult<AppointmentDO> pageResult = appointmentService.getAppointmentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AppointmentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出访客预约 Excel")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAppointmentExcel(@Valid AppointmentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AppointmentDO> list = appointmentService.getAppointmentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "访客预约.xls", "数据", AppointmentRespVO.class,
                        BeanUtils.toBean(list, AppointmentRespVO.class));
    }

}