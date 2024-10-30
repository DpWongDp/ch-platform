package com.sn.platform.module.security.controller.admin.appointmentfollow;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowPageReqVO;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowRespVO;
import com.sn.platform.module.security.controller.admin.appointmentfollow.vo.VisitorAppointmentFollowSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.appointmentfollow.VisitorAppointmentFollowDO;
import com.sn.platform.module.security.service.appointmentfollow.VisitorAppointmentFollowService;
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
@RequestMapping("/security/visitor-appointment-follow")
@Validated
public class VisitorAppointmentFollowController {

    @Resource
    private VisitorAppointmentFollowService visitorAppointmentFollowService;

    @PostMapping("/create")
    @Operation(summary = "创建预约随访人员")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<String> createAppointmentFollow(@Valid @RequestBody VisitorAppointmentFollowSaveReqVO createReqVO) {
        return success(visitorAppointmentFollowService.createAppointmentFollow(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新预约随访人员")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> updateAppointmentFollow(@Valid @RequestBody VisitorAppointmentFollowSaveReqVO updateReqVO) {
        visitorAppointmentFollowService.updateAppointmentFollow(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除预约随访人员")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> deleteAppointmentFollow(@RequestParam("id") String id) {
        visitorAppointmentFollowService.deleteAppointmentFollow(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得预约随访人员")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<VisitorAppointmentFollowRespVO> getAppointmentFollow(@RequestParam("id") String id) {
        VisitorAppointmentFollowDO appointmentFollow = visitorAppointmentFollowService.getAppointmentFollow(id);
        return success(BeanUtils.toBean(appointmentFollow, VisitorAppointmentFollowRespVO.class));
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部预约随访人员列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<VisitorAppointmentFollowRespVO>> getAllAppointmentFollowList(@Valid VisitorAppointmentFollowPageReqVO pageReqVO) {
    List<VisitorAppointmentFollowDO> result = visitorAppointmentFollowService.getAllAppointmentFollowList(pageReqVO);
        return success(BeanUtils.toBean(result, VisitorAppointmentFollowRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得预约随访人员分页")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<PageResult<VisitorAppointmentFollowRespVO>> getAppointmentFollowPage(@Valid VisitorAppointmentFollowPageReqVO pageReqVO) {
        PageResult<VisitorAppointmentFollowDO> pageResult = visitorAppointmentFollowService.getAppointmentFollowPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VisitorAppointmentFollowRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出预约随访人员 Excel")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAppointmentFollowExcel(@Valid VisitorAppointmentFollowPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VisitorAppointmentFollowDO> list = visitorAppointmentFollowService.getAppointmentFollowPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "预约随访人员.xls", "数据", VisitorAppointmentFollowRespVO.class,
                        BeanUtils.toBean(list, VisitorAppointmentFollowRespVO.class));
    }

}