package com.sn.platform.module.maintenance.controller.admin.repairorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.*;
import com.sn.platform.module.maintenance.convert.repairorder.RepairOrderConvert;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 -报修管理 -报修工单管理")
@RestController
@RequestMapping("/maintenance/repair-order")
@Validated
public class RepairOrderController {

    @Resource
    private RepairOrderService repairOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建报修工单管理")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:create')")
    public CommonResult<Boolean> createRepairOrder(@Valid @RequestBody RepairOrderCreateReqVO createReqVO) {
        return success(repairOrderService.createRepairOrderFlowPath(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新报修工单管理")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:update')")
    public CommonResult<Boolean> updateRepairOrder(@Valid @RequestBody RepairOrderUpdateReqVO updateReqVO) {
        repairOrderService.updateRepairOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除报修工单管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:delete')")
    public CommonResult<Boolean> deleteRepairOrder(@RequestParam("id") Long id) {
        repairOrderService.deleteRepairOrder(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量报修工单管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:delete')")
    public CommonResult<Boolean> deleteBatchRepairOrder(@RequestParam("ids") Set<Long> ids) {
        repairOrderService.deleteBatchRepairOrder(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得报修工单管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:query')")
    public CommonResult<RepairOrderRespVO> getRepairOrder(@RequestParam("id") Long id) {
        RepairOrderRespVO repairOrder = repairOrderService.getRepairOrder(id);
        return success(repairOrder);
    }

    @GetMapping("/list")
    @Operation(summary = "获得报修工单管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:query')")
    public CommonResult<List<RepairOrderRespVO>> getRepairOrderList(@RequestParam("ids") Collection<Long> ids) {
        List<RepairOrderDO> list = repairOrderService.getRepairOrderList(ids);
        return success(RepairOrderConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得报修工单管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:query')")
    @TenantIgnore
    public CommonResult<PageResult<RepairOrderRespVO>> getRepairOrderPage(@Valid RepairOrderPageReqVO pageVO) {
        PageResult<RepairOrderDO> pageResult = repairOrderService.getRepairOrderPage(pageVO);
        return success(RepairOrderConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出报修工单管理 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:repair-order:export')")
    @OperateLog(type = EXPORT)
    public void exportRepairOrderExcel(@Valid RepairOrderExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RepairOrderDO> list = repairOrderService.getRepairOrderList(exportReqVO);
        // 导出 Excel
        List<RepairOrderExcelVO> datas = RepairOrderConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "保修工单管理.xls", "数据", RepairOrderExcelVO.class, datas);
    }
}
