package com.sn.platform.module.building.controller.admin.meetingorder;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderRespVO;
import com.sn.platform.module.building.controller.admin.meetingorder.vo.MeetingOrderSaveReqVO;
import com.sn.platform.module.building.service.meetingorder.MeetingOrderService;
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

@Tag(name = "管理后台 - 会议室预约")
@RestController
@RequestMapping("/building/meeting-order")
@Validated
public class MeetingOrderController {

    @Resource
    private MeetingOrderService orderService;

    @PostMapping("/create")
    @Operation(summary = "创建会议室预约")
    @PreAuthorize("@ss.hasPermission('meeting:order:create')")
    public CommonResult<Long> createOrder(@Valid @RequestBody MeetingOrderSaveReqVO createReqVO) {
        return success(orderService.createOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新会议室预约")
    @PreAuthorize("@ss.hasPermission('meeting:order:update')")
    public CommonResult<Boolean> updateOrder(@Valid @RequestBody MeetingOrderSaveReqVO updateReqVO) {
        orderService.updateOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除会议室预约")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('meeting:order:delete')")
    public CommonResult<Boolean> deleteOrder(@RequestParam("id") Long id) {
        orderService.deleteOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得会议室预约")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('meeting:order:query')")
    public CommonResult<MeetingOrderRespVO> getOrder(@RequestParam("id") Long id) {
        MeetingOrderRespVO order = orderService.getOrder(id);
        return success(order);
    }

    @GetMapping("/page")
    @Operation(summary = "获得会议室预约分页")
    @PreAuthorize("@ss.hasPermission('meeting:order:query')")
    public CommonResult<PageResult<MeetingOrderRespVO>> getOrderPage(@Valid MeetingOrderPageReqVO pageReqVO) {
        PageResult<MeetingOrderRespVO> pageResult = orderService.getOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MeetingOrderRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得会议室预约列表")
    @PreAuthorize("@ss.hasPermission('meeting:order:query')")
    public CommonResult<List<MeetingOrderRespVO>> getOrderList(@Valid MeetingOrderPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MeetingOrderRespVO> pageResult = orderService.getOrderPage(pageReqVO).getList();
        return success(BeanUtils.toBean(pageResult, MeetingOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出会议室预约 Excel")
    @PreAuthorize("@ss.hasPermission('meeting:order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOrderExcel(@Valid MeetingOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MeetingOrderRespVO> list = orderService.getOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "会议室预约.xls", "数据", MeetingOrderRespVO.class,
                        BeanUtils.toBean(list, MeetingOrderRespVO.class));
    }

}