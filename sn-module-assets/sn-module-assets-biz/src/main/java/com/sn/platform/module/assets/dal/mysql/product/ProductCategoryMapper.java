package com.sn.platform.module.assets.dal.mysql.product;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryListReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryPageReqVO;
import com.sn.platform.module.assets.convert.product.ProductCategoryConvert;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
import com.sn.platform.module.assets.enums.product.ProductStatusEnum;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * 产品分类信息 Mapper
 *
 * @author lidongming
 */
@Mapper
public interface ProductCategoryMapper extends BaseMapperX<ProductCategoryDO> {
    
    default PageResult<ProductCategoryDO> selectPage(ProductCategoryPageReqVO reqVO) {
        List<String> categoryCodes = null;
        if(StrUtil.isNotBlank(reqVO.getCategoryCode())){
            categoryCodes = Arrays.asList(reqVO.getCategoryCode().split(","));
        }
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductCategoryDO>()
                .inIfPresent(ProductCategoryDO::getCategoryCode,categoryCodes)
                .likeIfPresent(ProductCategoryDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(ProductCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ProductCategoryDO::getSortIndex, reqVO.getSortIndex())
                .betweenIfPresent(ProductCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductCategoryDO::getId));
    }
    
    default List<ProductCategoryDO> selectList(ProductCategoryExportReqVO reqVO) {
        List<String> categoryCodes = null;
        if(StrUtil.isNotBlank(reqVO.getCategoryCode())){
            categoryCodes = Arrays.asList(reqVO.getCategoryCode().split(","));
        }
        return selectList(new LambdaQueryWrapperX<ProductCategoryDO>()
                .inIfPresent(ProductCategoryDO::getCategoryCode, categoryCodes)
                .likeIfPresent(ProductCategoryDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(ProductCategoryDO::getParentId, reqVO.getParentId())
                .eqIfPresent(ProductCategoryDO::getSortIndex, reqVO.getSortIndex())
                .betweenIfPresent(ProductCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductCategoryDO::getId));
    }
    
    default List<ProductCategoryDO> selectList(ProductCategoryListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProductCategoryDO>()
                .likeIfPresent(ProductCategoryDO::getCategoryName, reqVO.getName())
                .eqIfPresent(ProductCategoryDO::getStatus, reqVO.getStatus()));
    }
    
    default List<ProductCategoryDO> selectListByParentId(Collection<Long> parentIds) {
        return selectList(ProductCategoryDO::getParentId, parentIds);
    }
    
    default ProductCategoryDO selectByCategoryCode(String categoryCode) {
        return selectOne(ProductCategoryDO::getCategoryCode, categoryCode);
    }
    
    default List<ProductCategoryTreeDO> selectTreeListByParentId(Collection<String> parentIds) {
        return ProductCategoryConvert.INSTANCE.convertList05(selectList(new LambdaQueryWrapperX<ProductCategoryDO>().inIfPresent(ProductCategoryDO::getParentId, parentIds)
                .eqIfPresent(ProductCategoryDO::getStatus, ProductStatusEnum.ON.getStatus())));
    }
    
    List<ProductCategoryDO> selectAllChildCategoryCodeByParentId(@Param("parentId") Long parentId);
    
    /**
     * 通过设备ID获取产品分类
     *
     * @param deviceId 设备ID
     * @return {@link ProductCategoryDO} 产品分类信息
     */
    ProductCategoryDO getProductCategoryByDeviceId(@Param("deviceId") String deviceId);

    List<ProductCategoryDO> getFirstLevelCategoryList();
}
