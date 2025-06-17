package com.sn.platform.module.assets.api.product;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


/**
 * @author lg
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 产品")
public interface ProductApi {

    String PREFIX = ApiConstants.PREFIX + "/product";

    @GetMapping(PREFIX + "/getProductByCode")
    @Operation(summary = "根据产品code获得产品信息")
    @Parameter(name = "productCode", description = "产品code", example = "1024")
    CommonResult<ProductRespDTO> getProductByCode(@RequestParam("productCode") String productCode);

    @GetMapping(PREFIX + "/getProductByCategoryCode")
    @Operation(summary = "根据产品分类code获得产品信息")
    @Parameter(name = "categoryCode", description = "产品分类code", example = "1024")
    CommonResult<List<ProductRespDTO>> getProductByCategoryCode(@RequestParam("categoryCode") String categoryCode);

    @GetMapping(PREFIX + "/getAllProductInfo")
    @Operation(summary = "获取所有产品信息")
    CommonResult<List<ProductRespDTO>> getAllProductInfo();

    @GetMapping(PREFIX + "/getProductInfoListByCodeList")
    @Operation(summary = "根据产品code集合获得产品信息")
    @Parameter(name = "productCodeList", description = "产品codeList")
    CommonResult<List<ProductRespDTO>> getProductInfoListByCodeList(@RequestParam("productCodeList") List<String> productCodeList);

    @GetMapping(PREFIX + "/get-category-by-id")
    @Operation(summary = "根据产品id获取分类信息", description = "根据产品id获取分类信息")
    CommonResult<ProductCategoryRespDTO> getCategoryById(@RequestParam(value = "productId") String productId );

}
