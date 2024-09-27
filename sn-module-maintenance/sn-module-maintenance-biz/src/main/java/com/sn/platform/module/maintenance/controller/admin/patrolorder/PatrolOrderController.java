package com.sn.platform.module.maintenance.controller.admin.patrolorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.convert.patrolorder.PatrolOrderConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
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

@Tag(name = "管理后台 - 巡检工单记录管理")
@RestController
@RequestMapping("/maintenance/patrol-order")
@Validated
public class PatrolOrderController {

    @Resource
    private PatrolOrderService patrolOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建巡检工单记录管理")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:create')")
    public CommonResult<Long> createPatrolOrder(@Valid @RequestBody PatrolOrderCreateReqVO createReqVO) {
        return success(patrolOrderService.createPatrolOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新巡检工单记录管理")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:update')")
    public CommonResult<Boolean> updatePatrolOrder(@Valid @RequestBody PatrolOrderUpdateReqVO updateReqVO) {
        patrolOrderService.updatePatrolOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除巡检工单记录管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:delete')")
    public CommonResult<Boolean> deletePatrolOrder(@RequestParam("id") Long id) {
        patrolOrderService.deletePatrolOrder(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量巡检工单记录管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:delete')")
    public CommonResult<Boolean> deleteBatchPatrolOrder(@RequestParam("ids") Set<Long> ids) {
        patrolOrderService.deleteBatchPatrolOrder(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得巡检工单记录管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:query')")
    public CommonResult<PatrolOrderRespVO> getPatrolOrder(@RequestParam("id") Long id) {
        PatrolOrderRespVO patrolOrder = patrolOrderService.getPatrolOrder(id);
        return success(patrolOrder);
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有巡检工单记录管理")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:query')")
    public CommonResult<List<PatrolOrderRespVO>> getAllPatrolOrder() {
        List<PatrolOrderDO> list = patrolOrderService.getAllPatrolOrderList();
        return success(PatrolOrderConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得巡检工单记录管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:query')")
    public CommonResult<List<PatrolOrderRespVO>> getPatrolOrderList(@RequestParam("ids") Collection<Long> ids) {
        List<PatrolOrderDO> list = patrolOrderService.getPatrolOrderList(ids);
        return success(PatrolOrderConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得巡检工单记录管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:query')")
    public CommonResult<PageResult<PatrolOrderRespVO>> getPatrolOrderPage(@Valid PatrolOrderPageReqVO pageVO) {
        PageResult<PatrolOrderRespVO> pageResult = patrolOrderService.getPatrolOrderPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出巡检工单记录管理 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:export')")
    @OperateLog(type = EXPORT)
    public void exportPatrolOrderExcel(@Valid PatrolOrderDevicePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<PatrolOrderDO> list = patrolOrderService.selectLeftList(pageReqVO);
        // 导出 Excel
        List<PatrolOrderExcelVO> datas = PatrolOrderConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "巡检工单记录管理.xls", "数据", PatrolOrderExcelVO.class, datas);
    }
    @GetMapping("/get-patrol-devide-items")
    @Operation(summary = "获得工单关联设备中的项目列表")
    @PreAuthorize("@ss.hasPermission('maintenance:patrol-order:query')")
    public CommonResult<List<PatrolOrderDeitemsDO>> getDevideItems(@Valid Long id) {
        List<PatrolOrderDeitemsDO> templateItemsDOList = patrolOrderService.getDevideItems(id);
        return success(templateItemsDOList);
    }
}
