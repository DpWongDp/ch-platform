package com.sn.platform.module.assets.service.product;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.category.*;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 产品分类信息 Service 接口
 *
 * @author lidongming
 */
public interface ProductCategoryService {

    /**
     * 创建产品分类信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductCategory(@Valid ProductCategoryCreateReqVO createReqVO);

    /**
     * 更新产品分类信息
     *
     * @param updateReqVO 更新信息
     */
    void updateProductCategory(@Valid ProductCategoryUpdateReqVO updateReqVO);

    /**
     * 删除产品分类信息
     *
     * @param id 编号
     */
    void deleteProductCategory(Long id);

    /**
    * 批量删除产品分类信息
    * @param ids ids
    */
    void deleteBatchProductCategory(Set<Long> ids);

    /**
     * 获得产品分类信息
     *
     * @param id 编号
     * @return 产品分类信息
     */
    ProductCategoryDO getProductCategoryById(String id);

    /**
     * 获得产品分类信息
     *
     * @param categoryCode 类别编号
     * @return 产品分类信息
     */
    ProductCategoryDO getProductCategory(String categoryCode);

    /**
     * 获得产品分类信息列表
     *
     * @param ids 编号
     * @return 产品分类信息列表
     */
    List<ProductCategoryDO> getProductCategoryList(Collection<Long> ids);

    /**
     * 获得产品分类信息分页
     *
     * @param pageReqVO 分页查询
     * @return 产品分类信息分页
     */
    PageResult<ProductCategoryDO> getProductCategoryPage(ProductCategoryPageReqVO pageReqVO);

    /**
     * 获得产品分类信息列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 产品分类信息列表
     */
    List<ProductCategoryDO> getProductCategoryList(ProductCategoryExportReqVO exportReqVO);

    /**
     * 查询分类列表
     * @param respVO
     * @return
     */
    List<ProductCategoryDO> getProductCategoryList(ProductCategoryListReqVO respVO);

    /**
     * 查询分类列表
     * @param respVO
     * @return
     */
    List<ProductCategoryTreeDO> getProductCategoryTreeList(ProductCategoryListReqVO respVO);

    /**
     * 查询分类列表
     * @param id 分类id
     * @param type 设备类型
     * @return 分类列表
     */
    List<ProductCategoryTreeDO> getProductCategoryTree(String id, String type);
    /**
     * 根据父id获得产品分类下全部设备列表
     * @param id 分类父id
     * @return 分类列表
     */
    List<DeviceDO> getProductDeviceList(String id);
    /**
     * 根据产品code获得产品分类下全部设备列表
     * @param categoryCode 分类父id
     * @return 分类列表
     */
    List<DeviceDO> getProductDeviceByCategoryCodeList(String categoryCode);
    /**
     * 查询分类列表
     * @param code 分类code
     * @return 分类列表
     */
    List<ProductCategoryDeviceTreeRespVO> getProductTreeOnCode(String code);

    /**
     * 分解产品设备树
     * @param treeList
     * @return
     */
    public List<ProductCategoryDeviceTreeRespVO> flattenList(List<ProductCategoryDeviceTreeRespVO> treeList);

    /**
     * 通过设备id获取产品分类
     * @param deviceId
     * @return
     */
    ProductCategoryDO getProductCategoryByDeviceId(String deviceId);

    /**
     * 获得第一级产品分类信息
     *
     * @return 第一级产品分类信息
     */
    List<ProductCategoryDO> getFirstLevelProductCategory();
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<ProductCategoryDO> getBaseMapper();
}
