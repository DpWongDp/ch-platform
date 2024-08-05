package com.sn.platform.module.assets.dal.mysql.product;

import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryBindDo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 产品信息 Mapper
 *
 * @author lidongming
 */
@Mapper
public interface ProductCategoryBindMapper extends BaseMapperX<ProductCategoryBindDo> {

    default ProductCategoryBindDo selectProductCategoryBind(Long categoryId){
        return selectOne(ProductCategoryBindDo::getCategoryId,categoryId);
    }
}
