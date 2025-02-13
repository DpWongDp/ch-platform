package com.sn.platform.module.building.controller.admin.purchase;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchasePageReqVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseRespVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.purchase.PurchaseDO;
import com.sn.platform.module.building.service.purchase.PurchaseService;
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

@Tag(name = "管理后台 - 采购功能")
@RestController
@RequestMapping("/building/purchase")
@Validated
public class PurchaseController {

    @Resource
    private PurchaseService purchaseService;

    @PostMapping("/create")
    @Operation(summary = "创建采购单")
    @PreAuthorize("@ss.hasPermission('building:purchase:create')")
    public CommonResult<Long> createPurchase(@RequestBody PurchaseSaveReqVO createReqVO) {
        return success(purchaseService.createPurchase(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新采购单")
    @PreAuthorize("@ss.hasPermission('building:purchase:update')")
    public CommonResult<Boolean> updatePurchase(@Valid @RequestBody PurchaseSaveReqVO updateReqVO) {
        purchaseService.updatePurchase(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采购单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:purchase:delete')")
    public CommonResult<Boolean> deletePurchase(@RequestParam("id") Long id) {
        purchaseService.deletePurchase(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采购单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:purchase:query')")
    public CommonResult<PurchaseRespVO> getPurchase(@RequestParam("id") Long id) {
        return success(purchaseService.getPurchase(id));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部采购单列表")
    @PreAuthorize("@ss.hasPermission('building:purchase:query')")
    public CommonResult<List<PurchaseRespVO>> getAllPurchaseList(@Valid PurchasePageReqVO pageReqVO) {
        return success(purchaseService.getAllPurchaseList(pageReqVO));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采购单分页")
    @PreAuthorize("@ss.hasPermission('building:purchase:query')")
    public CommonResult<PageResult<PurchaseRespVO>> getPurchasePage(@Valid PurchasePageReqVO pageReqVO) {
        PageResult<PurchaseDO> pageResult = purchaseService.getPurchasePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PurchaseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出采购单 Excel")
    @PreAuthorize("@ss.hasPermission('building:purchase:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchaseExcel(@Valid PurchasePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PurchaseDO> list = purchaseService.getPurchasePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "采购.xls", "数据", PurchaseRespVO.class,
                        BeanUtils.toBean(list, PurchaseRespVO.class));
    }

    @PostMapping("/approve")
    @Operation(summary = "采购单审批")
    @PreAuthorize("@ss.hasPermission('building:purchase:update')")
    public CommonResult<Boolean> approve(@RequestBody PurchaseSaveReqVO reqVO) {
        purchaseService.approve(reqVO);
        return success(true);
    }

}