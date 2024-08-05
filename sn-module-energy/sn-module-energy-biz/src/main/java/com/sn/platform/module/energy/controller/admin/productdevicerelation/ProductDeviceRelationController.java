package com.sn.platform.module.energy.controller.admin.productdevicerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.productdevicerelation.ProductDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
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

@Tag(name = "管理后台 - 设备用能配置和设备关联")
@RestController
@RequestMapping("/energy/product-device-relation")
@Validated
public class ProductDeviceRelationController {

    @Resource
    private ProductDeviceRelationService productDeviceRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建设备用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:create')")
    public CommonResult<Boolean> createProductDeviceRelation(@Valid @RequestBody ProductDeviceCreateReqVO createReqVO) {
        return success(productDeviceRelationService.createProductDeviceRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:update')")
    public CommonResult<Boolean> updateProductDeviceRelation(@Valid @RequestBody ProductDeviceRelationUpdateReqVO updateReqVO) {
        productDeviceRelationService.updateProductDeviceRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备用能配置和设备关联")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:delete')")
    public CommonResult<Boolean> deleteProductDeviceRelation(@RequestParam("id") Long id) {
        productDeviceRelationService.deleteProductDeviceRelation(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备用能配置和设备关联")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:delete')")
    public CommonResult<Boolean> deleteBatchProductDeviceRelation(@RequestParam("ids") Set<Long> ids) {
        productDeviceRelationService.deleteBatchProductDeviceRelation(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备用能配置和设备关联")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:query')")
    public CommonResult<ProductDeviceRelationRespVO> getProductDeviceRelation(@RequestParam("id") Long id) {
        ProductDeviceRelationDO productDeviceRelation = productDeviceRelationService.getProductDeviceRelation(id);
        return success(ProductDeviceRelationConvert.INSTANCE.convert(productDeviceRelation));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有设备用能配置和设备关联")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:query')")
    public CommonResult<List<ProductDeviceRelationRespVO>> getAllProductDeviceRelation(@Valid ProductDeviceRelationExportReqVO exportReqVO) {
        List<ProductDeviceRelationDO> list = productDeviceRelationService.getProductDeviceRelationList(exportReqVO);
        return success(ProductDeviceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备用能配置和设备关联列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:query')")
    public CommonResult<List<ProductDeviceRelationRespVO>> getProductDeviceRelationList(@RequestParam("ids") Collection<Long> ids) {
        List<ProductDeviceRelationDO> list = productDeviceRelationService.getProductDeviceRelationList(ids);
        return success(ProductDeviceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备用能配置和设备关联分页")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:query')")
    public CommonResult<PageResult<ProductDeviceRespVO>> getProductDeviceRelationPage(@Valid  ProductDeviceRelationPageReqVO pageVO) {
        PageResult<ProductDeviceRespVO> pageResult = productDeviceRelationService.getProductDeviceRelationPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备用能配置和设备关联 Excel")
    @PreAuthorize("@ss.hasPermission('energy:product-device-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportProductDeviceRelationExcel(@Valid ProductDeviceRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProductDeviceRelationDO> list = productDeviceRelationService.getProductDeviceRelationList(exportReqVO);
        // 导出 Excel
        List<ProductDeviceRelationExcelVO> datas = ProductDeviceRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "设备用能配置和设备关联.xls", "数据", ProductDeviceRelationExcelVO.class, datas);
    }

}
