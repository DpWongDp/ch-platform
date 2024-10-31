package com.sn.platform.module.security.controller.admin.alarmorder;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderRespVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import com.sn.platform.module.security.service.alarmorder.AlarmOrderService;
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

@Tag(name = "管理后台 - 告警工单")
@RestController
@RequestMapping("/security/alarm-order")
@Validated
public class AlarmOrderController {

    @Resource
    private AlarmOrderService alarmOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建告警工单")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:create')")
    public CommonResult<String> createAlarmOrder(@Valid @RequestBody AlarmOrderSaveReqVO createReqVO) {
        return success(alarmOrderService.createAlarmOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警工单")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:update')")
    public CommonResult<Boolean> updateAlarmOrder(@Valid @RequestBody AlarmOrderSaveReqVO updateReqVO) {
        alarmOrderService.updateAlarmOrder(updateReqVO);
        return success(true);
    }

    @PutMapping("/approve")
    @Operation(summary = "提交审批告警工单")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:update')")
    public CommonResult<Boolean> approve(@Valid @RequestBody AlarmOrderHandleReqVO reqVO){
        alarmOrderService.approve(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警工单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-order:delete')")
    public CommonResult<Boolean> deleteAlarmOrder(@RequestParam("id") String id) {
        alarmOrderService.deleteAlarmOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警工单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:query')")
    public CommonResult<AlarmOrderRespVO> getAlarmOrder(@RequestParam("id") String id) {
        AlarmOrderDO alarmOrder = alarmOrderService.getAlarmOrder(id);
        return success(BeanUtils.toBean(alarmOrder, AlarmOrderRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部告警工单列表")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:query')")
    public CommonResult<List<AlarmOrderRespVO>> getAllAlarmOrderList(@Valid AlarmOrderPageReqVO pageReqVO) {
    List<AlarmOrderDO> result = alarmOrderService.getAllAlarmOrderList(pageReqVO);
        return success(BeanUtils.toBean(result, AlarmOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警工单分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:query')")
    public CommonResult<PageResult<AlarmOrderRespVO>> getAlarmOrderPage(@Valid AlarmOrderPageReqVO pageReqVO) {
        PageResult<AlarmOrderDO> pageResult = alarmOrderService.getAlarmOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AlarmOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警工单 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAlarmOrderExcel(@Valid AlarmOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AlarmOrderDO> list = alarmOrderService.getAlarmOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "告警工单.xls", "数据", AlarmOrderRespVO.class,
                        BeanUtils.toBean(list, AlarmOrderRespVO.class));
    }

}