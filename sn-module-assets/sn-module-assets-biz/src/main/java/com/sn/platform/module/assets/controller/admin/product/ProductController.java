package com.sn.platform.module.assets.controller.admin.product;


import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.module.assets.controller.admin.product.vo.product.*;
import com.sn.platform.module.assets.convert.product.ProductConvert;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.service.product.ProductService;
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
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 产品信息")
@RestController
@RequestMapping("/assets/product")
@Validated
public class ProductController {

    @Resource
    private ProductService productService;

    @PostMapping("/create")
    @Operation(summary = "创建产品信息")
    @PreAuthorize("@ss.hasPermission('assets:product:create')")
    public CommonResult<Long> createProduct(@Valid @RequestBody ProductCreateReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品信息")
    @PreAuthorize("@ss.hasPermission('assets:product:update')")
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody ProductUpdateReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-metrics-props")
    @Operation(summary = "更新产品物模型属性")
    @PreAuthorize("@ss.hasPermission('assets:product:update')")
    public CommonResult<Boolean> updateProductModelProps(@Valid String metrics) {
        //todo:更新物模型
        return success(true);
    }

    @PutMapping("/update-model-functions")
    @Operation(summary = "更新产品物模型功能")
    @PreAuthorize("@ss.hasPermission('assets:product:update')")
    public CommonResult<Boolean> updateProductModelFunctions(@Valid String metrics) {
        //todo:更新物模型
        return success(true);
    }

    @PutMapping("/update-model-event")
    @Operation(summary = "更新产品物模型事件")
    @PreAuthorize("@ss.hasPermission('assets:product:update')")
    public CommonResult<Boolean> updateProductModelEvent(@Valid String metrics) {
        //todo:更新物模型
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:product:delete')")
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") String id) {
        productService.deleteProduct(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量产品信息")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:product:delete')")
    public CommonResult<Boolean> deleteBatchProduct(@RequestParam("ids") Set<String> ids) {
        productService.deleteBatchProduct(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('assets:product:query')")
    public CommonResult<ProductRespVO> getProduct(@RequestParam("id") String id) {
        ProductDO product = productService.getProductById(id);
        return success(ProductConvert.INSTANCE.convert(product));
    }

    @GetMapping("/get-list")
    @Operation(summary = "获得产品信息列表")
    public CommonResult<List<ProductRespVO>> getProductList(ProductExportReqVO vo) {
        List<ProductDO> list = productService.getProductList(vo);
        return success(ProductConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品信息分页")
    @PreAuthorize("@ss.hasPermission('assets:product:query')")
    @MultiTenant
    public CommonResult<PageResult<ProductRespVO>> getProductPage(@Valid ProductPageReqVO pageVO) {
        PageResult<ProductDO> pageResult = productService.getProductPage(pageVO);
        return success(ProductConvert.INSTANCE.convertPage(pageResult));
    }
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取分类精简信息列表", description = "只包含被开启的分类，主要用于前端的下拉选项")
    @PreAuthorize("@ss.hasPermission('assets:product:query')")
    public CommonResult<List<ProductRespVO>> getSimpleCategoryList(@Valid ProductExportReqVO respVO ) {
        // 获得分类列表，只要开启状态的
        List<ProductDO> list = productService.getProductList(respVO);
        List<ProductDO> dataList=list.stream().peek(e->{e.setMetadata(null);}).collect(Collectors.toList());
        // 排序后，返回给前端
        return success(ProductConvert.INSTANCE.convertList(dataList));
    }
    @GetMapping("/export-excel")
    @Operation(summary = "导出产品信息 Excel")
    @PreAuthorize("@ss.hasPermission('assets:product:export')")
    @OperateLog(type = EXPORT)
    public void exportProductExcel(@Valid ProductExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<ProductDO> list = productService.getProductList(exportReqVO);
        // 导出 Excel
        List<ProductExcelVO> datas = ProductConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "产品信息.xls", "数据", ProductExcelVO.class, datas);
    }

    @GetMapping("/get-category-by-id")
    @Operation(summary = "根据产品id获取分类信息", description = "根据产品id获取分类信息")
    @PreAuthorize("@ss.hasPermission('assets:product:query')")
    public CommonResult<ProductCategoryDO> getCategoryById(@RequestParam(value = "productId") String productId ) {
        ProductCategoryDO productCategory = productService.getCategoryByProductId(productId);
        return success(productCategory);
    }
}
