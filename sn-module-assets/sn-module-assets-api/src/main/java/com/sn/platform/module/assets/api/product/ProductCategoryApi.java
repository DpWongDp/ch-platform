package com.sn.platform.module.assets.api.product;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryAndDeviceReqDTO;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRepDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author lidongming
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 产品分类")
public interface ProductCategoryApi {
    
    String PREFIX = ApiConstants.PREFIX + "/product/category";
    
    @GetMapping(PREFIX + "/tree")
    @Operation(summary = "获得产品分类树")
    @Parameter(name = "id", description = "分类id", example = "1024")
    CommonResult<List<ProductCategoryRespDTO>> getTree(@RequestParam("id") String id);
    
    @PostMapping(PREFIX + "/tree-List-page")
    @Operation(summary = "获取产品设备树的List")
    CommonResult<PageResult<ProductDeviceRespDTO>> getTreeListPage(@RequestBody ProductDeviceRepDTO productDeviceRepDTO);
    
    @PostMapping(PREFIX + "/getProductCategory")
    @Operation(summary = "获取产品分类")
    CommonResult<ProductCategoryRespDTO> getProductCategory(@RequestParam("id") String id);
    
    @PostMapping(PREFIX + "/getProductCategoryByCode")
    @Operation(summary = "通过产品code获取产品分类")
    CommonResult<ProductCategoryRespDTO> getProductCategoryByCode(@RequestParam("code") String code);
    
    @PostMapping(PREFIX + "/getProductCategoryByDeviceId")
    @Operation(summary = "获取产品分类")
    CommonResult<ProductCategoryRespDTO> getProductCategoryByDeviceId(@RequestParam("id") String id);
    
    @PostMapping(PREFIX + "/_query/son")
    @Operation(summary = "获取当前产品分类一级子类")
    CommonResult<List<ProductDeviceRespDTO>> getSonProductCategory(
            @Valid @RequestBody ProductCategoryAndDeviceReqDTO reqDTO);

    @GetMapping(PREFIX + "/list-first-level")
    @Operation(summary = "获取第一级产品分类信息")
    CommonResult<List<ProductCategoryRespDTO>> getFirstLevelList();

    @PostMapping(PREFIX + "/getProductCategoryById")
    @Operation(summary = "根据id获取产品分类")
    CommonResult<ProductCategoryRespDTO> getProductCategoryById(@RequestParam("id") String id);

}
