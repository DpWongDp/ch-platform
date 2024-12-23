package com.sn.platform.module.energy.service.productdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.product.dto.ProductRepDTO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.*;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备用能配置和设备关联 Service 接口
 *
 * @author 生产安全
 */
public interface ProductDeviceRelationService {

    /**
     * 创建设备用能配置和设备关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createProductDeviceRelation(@Valid ProductDeviceCreateReqVO createReqVO);

    /**
     * 更新设备用能配置和设备关联
     *
     * @param updateReqVO 更新信息
     */
    void updateProductDeviceRelation(@Valid ProductDeviceRelationUpdateReqVO updateReqVO);

    /**
     * 删除设备用能配置和设备关联
     *
     * @param id 编号
     */
    void deleteProductDeviceRelation(Long id);

    /**
    * 批量删除设备用能配置和设备关联
    * @param ids ids
    */
    void deleteBatchProductDeviceRelation(Set<Long> ids);

    /**
     * 获得设备用能配置和设备关联
     *
     * @param id 编号
     * @return 设备用能配置和设备关联
     */
    ProductDeviceRelationDO getProductDeviceRelation(Long id);

    /**
     * 获得设备用能配置和设备关联列表
     *
     * @param ids 编号
     * @return 设备用能配置和设备关联列表
     */
    List<ProductDeviceRelationDO> getProductDeviceRelationList(Collection<Long> ids);

    /**
     * 获得设备用能配置和设备关联分页
     *
     * @param pageReqVO 分页查询
     * @return 设备用能配置和设备关联分页
     */
    PageResult<ProductDeviceRespVO> getProductDeviceRelationPage(ProductDeviceRelationPageReqVO pageReqVO);

    /**
     * 获得设备用能配置和设备关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备用能配置和设备关联列表
     */
    List<ProductDeviceRelationDO> getProductDeviceRelationList(ProductDeviceRelationExportReqVO exportReqVO);


    /**
    * 获得所有设备用能配置和设备关联列表
    *
    * @return 设备用能配置和设备关联列表
    */
    List<ProductDeviceRelationDO> getAllProductDeviceRelationList();
    
    /**
     * get baseMapper
     */
    BaseMapperX<ProductDeviceRelationDO> getBaseMapper();


    /**
     * 根据产品分类id获取电表产品信息
     * @param productCategoryId 分类id
     * @return 产品信息
     */
    List<ProductRepDTO> getProductByCategoryId(String productCategoryId);

}
