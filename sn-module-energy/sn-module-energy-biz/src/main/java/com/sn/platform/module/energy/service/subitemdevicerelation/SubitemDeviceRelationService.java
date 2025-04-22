package com.sn.platform.module.energy.service.subitemdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.*;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 分项用能配置 Service 接口
 *
 * @author 超级管理员
 */
public interface SubitemDeviceRelationService {

    /**
     * 创建分项用能配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSubitemDeviceRelation(@Valid SubitemDeviceRelationCreateReqVO createReqVO);

    /**
     * 更新分项用能配置
     *
     * @param updateReqVO 更新信息
     */
    void updateSubitemDeviceRelation(@Valid SubitemDeviceRelationUpdateReqVO updateReqVO);

    /**
     * 删除分项用能配置
     *
     * @param id 编号
     */
    void deleteSubitemDeviceRelation(Long id);

    /**
    * 批量删除分项用能配置
    * @param ids ids
    */
    void deleteBatchSubitemDeviceRelation(Set<Long> ids);

    /**
     * 获得分项用能配置
     *
     * @param id 编号
     * @return 分项用能配置
     */
    SubitemDeviceRelationDO getSubitemDeviceRelation(Long id);

    /**
     * 获得分项用能配置列表
     *
     * @param ids 编号
     * @return 分项用能配置列表
     */
    List<SubitemDeviceRelationDO> getSubitemDeviceRelationList(Collection<Long> ids);

    /**
     * 获得分项用能配置分页
     *
     * @param pageReqVO 分页查询
     * @return 分项用能配置分页
     */
    PageResult<SubitemDeviceRelationDO> getSubitemDeviceRelationPage(SubitemDeviceRelationPageReqVO pageReqVO);

    /**
     * 获得分项用能配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 分项用能配置列表
     */
    List<SubitemDeviceRelationDO> getSubitemDeviceRelationList(SubitemDeviceRelationExportReqVO exportReqVO);


    /**
    * 获得所有分项用能配置列表
    *
    * @return 分项用能配置列表
    */
    List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationList(SubitemDeviceRelationExportReqVO reqVO);
    
    /**
     * baseMapper
     */
    BaseMapperX<SubitemDeviceRelationDO> getBaseMapper();
    
    /**
     * 获得所有分项用能配置列表
     *
     * @return 分项用能配置列表
     */
    List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationListBySubitemId(Long subitemId, Integer type);
    
    /**
     * 获得所有分项用能配置列表
     *
     * @return 分项用能配置列表
     */
    List<SubitemDeviceRelationDO> getAllSubitemDeviceRelationListBySubitemIds(Set<Long> subitemIds, Integer type);
    
    /**
     * 获取分项用能配置分页列表(带设备数量)
     * @param pageVO 分页参数
     * @return 用能配置信息
     */
    PageResult<SubitemDeviceRelationWithDeviceRespVO> getSubitemDeviceRelationWithDevicePage(SubitemDeviceRelationPageReqVO pageVO);
    
    /**
     * 批量创建分项用能配置
     *
     * @param batchReqVO 创建信息
     * @return 编号
     */
    Boolean createBatchSubitemDeviceRelation(SubitemDeviceRelationCreateBatchReqVO batchReqVO);

    /**
     * 获取第一级分项下边的所有设备关联关系
     * @return 第一级分项下边的所有设备关联关系
     */
    List<SubitemDeviceRelationDO> selectAllRelatedDevices(Long subItemId);

}
