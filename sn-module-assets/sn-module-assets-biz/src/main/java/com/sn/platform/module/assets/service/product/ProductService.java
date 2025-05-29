package com.sn.platform.module.assets.service.product;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductCreateReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductPageReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import jakarta.validation.Valid;
import org.apache.commons.math3.stat.descriptive.summary.Product;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 产品信息 Service 接口
 *
 * @author lidongming
 */
public interface ProductService {

    /**
     * 创建产品信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduct(@Valid ProductCreateReqVO createReqVO);

    /**
     * 更新产品信息
     *
     * @param updateReqVO 更新信息
     */
    void updateProduct(@Valid ProductUpdateReqVO updateReqVO);

    /**
     * 删除产品信息
     *
     * @param id 编号
     */
    void deleteProduct(String id);

    /**
    * 批量删除产品信息
    * @param ids ids
    */
    void deleteBatchProduct(Set<String> ids);

    /**
     * 获得产品信息
     *
     * @param id 编号
     * @return 产品信息
     */
    ProductDO getProductById(String id);

    /**
     * 获得产品信息
     *
     * @param code 编号
     * @return 产品信息
     */
    ProductDO getProductByCode(String code);

    /**
     * 获取产品信息
     * @param categoryCode 产品分类code
     * @return 产品信息
     */
    List<ProductDO> getProductByCategoryCode(String categoryCode);

    /**
     * 获得产品信息
     *
     * @param category 编号
     * @return 产品信息
     */
    List<ProductDO> getProduct(String category);

    /**
     * 获得产品信息列表
     *
     * @param ids 编号
     * @return 产品信息列表
     */
    List<ProductDO> getProductList(Collection<Long> ids);

    /**
     * 获得产品信息分页
     *
     * @param pageReqVO 分页查询
     * @return 产品信息分页
     */
    PageResult<ProductDO> getProductPage(ProductPageReqVO pageReqVO);

    /**
     * 获得产品信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 产品信息列表
     */
    List<ProductDO> getProductList(ProductExportReqVO exportReqVO);
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<ProductDO> getBaseMapper();

    ProductCategoryDO getCategoryByProductId(String productId);
}