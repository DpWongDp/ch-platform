package com.sn.platform.module.building.controller.admin.storebill;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.storebill.vo.*;
import com.sn.platform.module.building.dal.dataobject.storebill.StoreBillDO;
import com.sn.platform.module.building.service.storebill.StoreBillService;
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

@Tag(name = "管理后台 - 资产入库出库管理")
@RestController
@RequestMapping("/building/property/store-bill")
@Validated
public class StoreBillController {

    @Resource
    private StoreBillService storeBillService;

    @PostMapping("/create")
    @Operation(summary = "创建资产入库出库管理")
    @PreAuthorize("@ss.hasPermission('property:store-bill:create')")
    public CommonResult<Long> createStoreBill(@Valid @RequestBody StoreBillSaveReqVO createReqVO) {
        return success(storeBillService.createStoreBill(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产入库出库管理")
    @PreAuthorize("@ss.hasPermission('property:store-bill:update')")
    public CommonResult<Boolean> updateStoreBill(@Valid @RequestBody StoreBillSaveReqVO updateReqVO) {
        storeBillService.updateStoreBill(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产入库出库管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:store-bill:delete')")
    public CommonResult<Boolean> deleteStoreBill(@RequestParam("id") Long id) {
        storeBillService.deleteStoreBill(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产入库出库管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:store-bill:query')")
    public CommonResult<StoreBillRespVO> getStoreBill(@RequestParam("id") Long id) {
        StoreBillDO storeBill = storeBillService.getStoreBill(id);
        return success(BeanUtils.toBean(storeBill, StoreBillRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产入库出库管理分页")
    @PreAuthorize("@ss.hasPermission('property:store-bill:query')")
    public CommonResult<PageResult<StoreBillRespVO>> getStoreBillPage(@Valid StoreBillPageReqVO pageReqVO) {
        PageResult<StoreBillDO> pageResult = storeBillService.getStoreBillPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StoreBillRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产入库出库管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:store-bill:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStoreBillExcel(@Valid StoreBillPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StoreBillDO> list = storeBillService.getStoreBillList(pageReqVO);
        if (pageReqVO.getType()==1){
            // 导出 Excel
            ExcelUtils.write(response, "资产入库管理.xls", "数据", StoreBillExcelRespVO.class,
                    BeanUtils.toBean(list, StoreBillExcelRespVO.class));
        }else{
            // 导出 Excel
            ExcelUtils.write(response, "资产出库管理.xls", "数据", StoreBillOutExcelRespVO.class,
                    BeanUtils.toBean(list, StoreBillOutExcelRespVO.class));
        }

    }

}