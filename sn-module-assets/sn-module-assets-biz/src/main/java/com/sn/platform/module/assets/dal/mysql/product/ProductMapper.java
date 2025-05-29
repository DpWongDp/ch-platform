package com.sn.platform.module.assets.dal.mysql.product;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.List;

/**
 * 产品信息 Mapper
 *
 * @author lidongming
 */
@Mapper
public interface ProductMapper extends BaseMapperX<ProductDO> {

    default PageResult<ProductDO> selectPage(ProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductDO>()
                .eqIfPresent(ProductDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(ProductDO::getMetadata, reqVO.getMetadata())
                .eqIfPresent(ProductDO::getClassifiedId, reqVO.getClassifiedId())
                .likeIfPresent(ProductDO::getClassifiedName, reqVO.getClassifiedName())
                .eqIfPresent(ProductDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(ProductDO::getState, reqVO.getState())
                .betweenIfPresent(ProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductDO::getId));
    }

    default List<ProductDO> selectList(ProductExportReqVO reqVO) {
        List<String> classifiedIds = null;
        if(StrUtil.isNotBlank(reqVO.getClassifiedId())){
            classifiedIds = Arrays.asList(reqVO.getClassifiedId().split(","));
        }
        return selectList(new LambdaQueryWrapperX<ProductDO>()
                .eqIfPresent(ProductDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(ProductDO::getMetadata, reqVO.getMetadata())
                .inIfPresent(ProductDO::getClassifiedId, classifiedIds)
                .likeIfPresent(ProductDO::getClassifiedName, reqVO.getClassifiedName())
                .eqIfPresent(ProductDO::getPhotoUrl, reqVO.getPhotoUrl())
                .eqIfPresent(ProductDO::getState, reqVO.getState())
                .inIfPresent(ProductDO::getProductCode, reqVO.getProductCodes())
                .betweenIfPresent(ProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductDO::getId));
    }

    List<Long> selectListByProductCategoryId(@Param("productCategoryId") Long productCategoryId);

    List<String> selectIdListByCategoryCode(@Param("categoryCode") String categoryCode);

    ProductCategoryDO getCategoryById(@Param(value = "productId") String productId);

}
