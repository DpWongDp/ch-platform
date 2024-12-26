package com.sn.platform.module.building.controller.admin.checkorder;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderPageReqVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderRespVO;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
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

@Tag(name = "管理后台 - 资产盘点工单")
@RestController
@RequestMapping("/building/property/check-order")
@Validated
public class CheckOrderController {

    @Resource
    private CheckOrderService checkOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建资产盘点工单")
    @PreAuthorize("@ss.hasPermission('property:check-order:create')")
    public CommonResult<Long> createCheckOrder(@Valid @RequestBody CheckOrderSaveReqVO createReqVO) {
        return success(checkOrderService.createCheckOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产盘点工单")
    @PreAuthorize("@ss.hasPermission('property:check-order:update')")
    public CommonResult<Boolean> updateCheckOrder(@Valid @RequestBody CheckOrderSaveReqVO updateReqVO) {
        checkOrderService.updateCheckOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产盘点工单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:check-order:delete')")
    public CommonResult<Boolean> deleteCheckOrder(@RequestParam("id") Long id) {
        checkOrderService.deleteCheckOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产盘点工单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:check-order:query')")
    public CommonResult<CheckOrderRespVO> getCheckOrder(@RequestParam("id") Long id) {
        CheckOrderDO checkOrder = checkOrderService.getCheckOrder(id);
        return success(BeanUtils.toBean(checkOrder, CheckOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产盘点工单分页")
    @PreAuthorize("@ss.hasPermission('property:check-order:query')")
    public CommonResult<PageResult<CheckOrderRespVO>> getCheckOrderPage(@Valid CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderService.getCheckOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产盘点工单 Excel")
    @PreAuthorize("@ss.hasPermission('property:check-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCheckOrderExcel(@Valid CheckOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CheckOrderDO> list = checkOrderService.getCheckOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产盘点工单.xls", "数据", CheckOrderRespVO.class,
                        BeanUtils.toBean(list, CheckOrderRespVO.class));
    }
    @GetMapping("/test")
    @Operation(summary = "test资产盘点计划-生成工单")
    public CommonResult<Boolean> updatePatrolPlanTest() {
        checkOrderService.createCheckData(null);
        return success(true);
    }
    @GetMapping("/my-page")
    @Operation(summary = "获得资产盘点工单分页-我的工单")
    @PreAuthorize("@ss.hasPermission('property:check-order:query')")
    public CommonResult<PageResult<CheckOrderRespVO>> getMyCheckOrderPage(@Valid CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderService.getMyCheckOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckOrderRespVO.class));
    }
    @GetMapping("/account-page")
    @Operation(summary = "获得盘点记录分页-根据资产编号")
    @PreAuthorize("@ss.hasPermission('property:check-order:query')")
    public CommonResult<PageResult<CheckOrderRespVO>> getPatrolOrderAccountPage(@Valid CheckOrderPageReqVO pageReqVO) {
        PageResult<CheckOrderDO> pageResult = checkOrderService.getPatrolOrderAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CheckOrderRespVO.class));
    }
}