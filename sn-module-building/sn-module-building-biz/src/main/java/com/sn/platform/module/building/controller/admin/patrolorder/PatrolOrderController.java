package com.sn.platform.module.building.controller.admin.patrolorder;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.building.service.patrolorder.PatrolOrderService;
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

@Tag(name = "管理后台 - 资产巡更工单")
@RestController
@RequestMapping("/building/property/patrol-order")
@Validated
public class PatrolOrderController {

    @Resource
    private PatrolOrderService patrolOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建资产巡更工单")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:create')")
    public CommonResult<Long> createPatrolOrder(@Valid @RequestBody PatrolOrderSaveReqVO createReqVO) {
        return success(patrolOrderService.createPatrolData(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产巡更工单")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:update')")
    public CommonResult<Boolean> updatePatrolOrder(@Valid @RequestBody PatrolOrderSaveReqVO updateReqVO) {
        patrolOrderService.updatePatrolOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产巡更工单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:patrol-order:delete')")
    public CommonResult<Boolean> deletePatrolOrder(@RequestParam("id") Long id) {
        patrolOrderService.deletePatrolOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产巡更工单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PatrolOrderRespVO> getPatrolOrder(@RequestParam("id") Long id) {
        PatrolOrderDO patrolOrder = patrolOrderService.getPatrolOrder(id);
        return success(BeanUtils.toBean(patrolOrder, PatrolOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产巡更工单分页")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PageResult<PatrolOrderRespVO>> getPatrolOrderPage(@Valid PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderDO> pageResult = patrolOrderService.getPatrolOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatrolOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产巡更工单 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPatrolOrderExcel(@Valid PatrolOrderListReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<PatrolOrderReportRespVO> list = patrolOrderService.getPatrolOrderNumList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产巡更工单.xls", "数据", PatrolOrderMyExcelRespVO.class,
                BeanUtils.toBean(list, PatrolOrderMyExcelRespVO.class));
    }
    @GetMapping("/report-page")
    @Operation(summary = "获得巡更报告分页")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PageResult<PatrolOrderReportRespVO>> getPatrolOrderNumPage(@Valid PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderReportRespVO> pageResult = patrolOrderService.getPatrolOrderNumPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/account-page")
    @Operation(summary = "获得巡更记录分页-根据资产编号")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PageResult<PatrolOrderDO>> getPatrolOrderAccountPage(@Valid PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderDO> pageResult = patrolOrderService.getPatrolOrderAccountPage(pageReqVO);
        return success(pageResult);
    }
    @GetMapping("/my-page")
    @Operation(summary = "获得资产巡更工单分页-我的巡更")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PageResult<PatrolOrderRespVO>> getMyPatrolOrderPage(@Valid PatrolOrderPageReqVO pageReqVO) {
        PageResult<PatrolOrderDO> pageResult = patrolOrderService.getMyPatrolOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PatrolOrderRespVO.class));
    }
    @GetMapping("/my-export-excel")
    @Operation(summary = "导出资产-我的巡更 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMyPatrolOrderExcel(@Valid PatrolOrderListReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        List<PatrolOrderReportRespVO> list = patrolOrderService.getMyPatrolOrderList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产我的巡更.xls", "数据", PatrolOrderMyExcelRespVO.class,
                BeanUtils.toBean(list, PatrolOrderMyExcelRespVO.class));
    }
    @GetMapping("/report-export-excel")
    @Operation(summary = "导出资产巡更报告 Excel")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReportPatrolOrderExcel(@Valid PatrolOrderListReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        List<PatrolOrderReportRespVO> list = patrolOrderService.getPatrolOrderNumList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产巡更报告.xls", "数据", PatrolOrderReportExcelRespVO.class,
                BeanUtils.toBean(list, PatrolOrderReportExcelRespVO.class));
    }
    @GetMapping("/get-account-statistics")
    @Operation(summary = "获得巡更记录统计-根据资产编号")
    @PreAuthorize("@ss.hasPermission('property:patrol-order:query')")
    public CommonResult<PatrolOrderStatisticsRespVO> getPatrolOrderAccountStatistics(@RequestParam("id") Long id) {
        PatrolOrderStatisticsRespVO result = patrolOrderService.getPatrolOrderAccountStatistics(id);
        return success(result);
    }
}