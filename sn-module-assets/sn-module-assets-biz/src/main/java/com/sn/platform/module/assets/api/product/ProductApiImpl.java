package com.sn.platform.module.assets.api.product;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.convert.product.ProductConvert;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.service.product.ProductService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author lg
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ProductApiImpl implements  ProductApi{

    @Resource
    private ProductService productService;

    @Override
    public CommonResult<ProductRespDTO> getProductByCode(String productCode) {
        return CommonResult.success(ProductConvert.INSTANCE.convertProductRespDTO(productService.getProductByCode(productCode)));
    }

    @Override
    public CommonResult<List<ProductRespDTO>> getProductByCategoryCode(String categoryCode) {
        return CommonResult.success(ProductConvert.INSTANCE.convertList03(productService.getProductByCategoryCode(categoryCode)));
    }

    @Override
    public CommonResult<List<ProductRespDTO>> getAllProductInfo() {
        return CommonResult.success(ProductConvert.INSTANCE.convertList03(productService.getBaseMapper().selectList()));
    }

    @Override
    public CommonResult<List<ProductRespDTO>> getProductInfoListByCodeList(List<String> productCodeList) {
        return CommonResult.success(ProductConvert.INSTANCE.convertList03(
                productService.getBaseMapper()
                        .selectList(
                                ProductDO::getProductCode,productCodeList
                        )
        ));
    }

    @Override
    public CommonResult<ProductCategoryRespDTO> getCategoryById(String productId) {
        ProductCategoryDO productCategory = productService.getCategoryByProductId(productId);
        ProductCategoryRespDTO productCategoryRespDTO = new ProductCategoryRespDTO();
        BeanUtil.copyProperties(productCategory, productCategoryRespDTO);
        return success(productCategoryRespDTO);
    }
}
