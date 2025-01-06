package com.sn.platform.module.assets.controller.admin.product;

import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.product.vo.category.*;
import com.sn.platform.module.assets.convert.product.ProductCategoryConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
import com.sn.platform.module.assets.service.product.ProductCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 产品分类信息")
@RestController
@RequestMapping("/assets/product-category")
@Validated
public class ProductCategoryController {

    @Resource
    private ProductCategoryService productCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建产品分类信息")
    @PreAuthorize("@ss.hasPermission('assets:product-category:create')")
    public CommonResult<Long> createProductCategory(@Valid @RequestBody ProductCategoryCreateReqVO createReqVO) {
        return success(productCategoryService.createProductCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品分类信息")
    @PreAuthorize("@ss.hasPermission('assets:product-category:update')")
    public CommonResult<Boolean> updateProductCategory(@Valid @RequestBody ProductCategoryUpdateReqVO updateReqVO) {
        productCategoryService.updateProductCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品分类信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:product-category:delete')")
    public CommonResult<Boolean> deleteProductCategory(@RequestParam("id") Long id) {
        productCategoryService.deleteProductCategory(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量产品分类信息")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:product-category:delete')")
    public CommonResult<Boolean> deleteBatchProductCategory(@RequestParam("ids") Set<Long> ids) {
        productCategoryService.deleteBatchProductCategory(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品分类信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<ProductCategoryRespVO> getProductCategory(@RequestParam("id") String id) {
        ProductCategoryDO productCategory = productCategoryService.getProductCategoryById(id);
        return success(ProductCategoryConvert.INSTANCE.convert(productCategory));
    }

    @GetMapping("/list")
    @Operation(summary = "获得产品分类信息列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<ProductCategoryRespVO>> getProductCategoryList(@RequestParam("ids") Collection<Long> ids) {
        List<ProductCategoryDO> list = productCategoryService.getProductCategoryList(ids);
        return success(ProductCategoryConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/tree")
    @Operation(summary = "获得产品分类信息树")
    @Parameters({
            @Parameter(name = "id", description = "分类id", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<ProductCategoryTreeRespVO>> getProductCategoryTree(@RequestParam("id") String id) {
        List<ProductCategoryTreeDO> list = productCategoryService.getProductCategoryTree(id, null);
        return success(ProductCategoryConvert.INSTANCE.buildProductTree(id, list, false));
    }

    @GetMapping("/list-all-simple")
    @Operation(summary = "获取分类精简信息列表", description = "只包含被开启的分类，主要用于前端的下拉选项")
    @PreAuthorize("@ss.hasPermission('assets:space:query')")
    public CommonResult<List<ProductCategorySimpleTreeRespVO>> getSimpleCategoryList() {
        ProductCategoryListReqVO respVO = new ProductCategoryListReqVO();
        respVO.setStatus(CommonStatusEnum.ENABLE.getStatus());
        // 获得分类列表，只要开启状态的
        List<ProductCategoryTreeDO> list = productCategoryService.getProductCategoryTreeList(respVO);
        // 排序后，返回给前端
        list.sort(Comparator.comparing(ProductCategoryTreeDO::getSortIndex));

        return success(ProductCategoryConvert.INSTANCE.
                treeRespVO2SimpleRespVOList(
                        ProductCategoryConvert.INSTANCE.buildProductTree(null, list, false)
                )
        );
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品分类信息分页")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<PageResult<ProductCategoryRespVO>> getProductCategoryPage(@Valid ProductCategoryPageReqVO pageVO) {
        PageResult<ProductCategoryDO> pageResult = productCategoryService.getProductCategoryPage(pageVO);
        return success(ProductCategoryConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品分类信息 Excel")
    @PreAuthorize("@ss.hasPermission('assets:product-category:export')")
    @OperateLog(type = EXPORT)
    public void exportProductCategoryExcel(@Valid ProductCategoryExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProductCategoryDO> list = productCategoryService.getProductCategoryList(exportReqVO);
        // 导出 Excel
        List<ProductCategoryExcelVO> datas = ProductCategoryConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "产品分类信息.xls", "数据", ProductCategoryExcelVO.class, datas);
    }

    @GetMapping("/tree-product")
    @Operation(summary = "获得产品分类设备分类树")
    @Parameters({
            @Parameter(name = "id", description = "分类id", required = true, example = "1024"),
            @Parameter(name = "deviceType", description = "产品类型", example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<ProductCategoryTreeRespVO>> getProductTree(@RequestParam("id") String id, @RequestParam(required = false, name = "deviceType") String deviceType) {
        List<ProductCategoryTreeDO> list = productCategoryService.getProductCategoryTree(id, deviceType);
        return success(ProductCategoryConvert.INSTANCE.buildProductTree(id, list, true));
    }
    @GetMapping("/tree-product-device")
    @Operation(summary = "根据父id获得产品分类下全部设备列表")
    @Parameter(name = "id", description = "分类id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<DeviceDO>> getProductDeviceList(@RequestParam("id") String id) {
        List<DeviceDO> list = productCategoryService.getProductDeviceList(id);
        return success(list);
    }
    @GetMapping("/product-device-categoryCode")
    @Operation(summary = "根据产品分类code获得产品分类下全部设备列表")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<DeviceDO>> getProductDeviceByCategoryCodeList(@RequestParam("categoryCode") String categoryCode) {
        List<DeviceDO> list = productCategoryService.getProductDeviceByCategoryCodeList(categoryCode);
        return success(list);
    }
    @GetMapping("/tree-product-code")
    @Operation(summary = "根据产品分类code获得产品分类设备分类树")
    @Parameter(name = "code", description = "分类code", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:product-category:query')")
    public CommonResult<List<ProductCategoryDeviceTreeRespVO>> getProductTreeOnCode(@RequestParam("code") String code) {
        return success(productCategoryService.getProductTreeOnCode(code));
    }
}
