package com.sn.platform.module.visitor.controller.admin.appointmentfollow;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowPageReqVO;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowRespVO;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointmentfollow.AppointmentFollowDO;
import com.sn.platform.module.visitor.service.appointmentfollow.AppointmentFollowService;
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

@Tag(name = "管理后台 - 预约随访人员")
@RestController
@RequestMapping("/visitor/appointment-follow")
@Validated
public class AppointmentFollowController {

    @Resource
    private AppointmentFollowService appointmentFollowService;

    @PostMapping("/create")
    @Operation(summary = "创建预约随访人员")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<String> createAppointmentFollow(@Valid @RequestBody AppointmentFollowSaveReqVO createReqVO) {
        return success(appointmentFollowService.createAppointmentFollow(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新预约随访人员")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> updateAppointmentFollow(@Valid @RequestBody AppointmentFollowSaveReqVO updateReqVO) {
        appointmentFollowService.updateAppointmentFollow(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除预约随访人员")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> deleteAppointmentFollow(@RequestParam("id") String id) {
        appointmentFollowService.deleteAppointmentFollow(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得预约随访人员")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<AppointmentFollowRespVO> getAppointmentFollow(@RequestParam("id") String id) {
        AppointmentFollowDO appointmentFollow = appointmentFollowService.getAppointmentFollow(id);
        return success(BeanUtils.toBean(appointmentFollow, AppointmentFollowRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部预约随访人员列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<AppointmentFollowRespVO>> getAllAppointmentFollowList(@Valid AppointmentFollowPageReqVO pageReqVO) {
    List<AppointmentFollowDO> result = appointmentFollowService.getAllAppointmentFollowList(pageReqVO);
        return success(BeanUtils.toBean(result, AppointmentFollowRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得预约随访人员分页")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<PageResult<AppointmentFollowRespVO>> getAppointmentFollowPage(@Valid AppointmentFollowPageReqVO pageReqVO) {
        PageResult<AppointmentFollowDO> pageResult = appointmentFollowService.getAppointmentFollowPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AppointmentFollowRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出预约随访人员 Excel")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAppointmentFollowExcel(@Valid AppointmentFollowPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AppointmentFollowDO> list = appointmentFollowService.getAppointmentFollowPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "预约随访人员.xls", "数据", AppointmentFollowRespVO.class,
                        BeanUtils.toBean(list, AppointmentFollowRespVO.class));
    }

}