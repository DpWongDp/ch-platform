package com.sn.platform.module.energy.service.locationdevicerelation;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.*;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 区域用能配置和设备关联 Service 接口
 *
 * @author 广西文船
 */
public interface LocationDeviceRelationService extends IService<LocationDeviceRelationDO> {

    /**
     * 创建区域用能配置和设备关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createLocationDeviceRelation(@Valid LocationDeviceCreateReqVO createReqVO);

    /**
     * 更新区域用能配置和设备关联
     *
     * @param updateReqVO 更新信息
     */
    void updateLocationDeviceRelation(@Valid LocationDeviceRelationUpdateReqVO updateReqVO);

    /**
     * 删除区域用能配置和设备关联
     *
     * @param id 编号
     */
    void deleteLocationDeviceRelation(Long id);

    /**
    * 批量删除区域用能配置和设备关联
    * @param ids ids
    */
    void deleteBatchLocationDeviceRelation(Set<Long> ids);

    /**
     * 获得区域用能配置和设备关联
     *
     * @param id 编号
     * @return 区域用能配置和设备关联
     */
    LocationDeviceRelationDO getLocationDeviceRelation(Long id);

    /**
     * 获得区域用能配置和设备关联列表
     *
     * @param ids 编号
     * @return 区域用能配置和设备关联列表
     */
    List<LocationDeviceRelationDO> getLocationDeviceRelationList(Collection<Long> ids);

    /**
     * 获得区域用能配置和设备关联分页
     *
     * @param pageReqVO 分页查询
     * @return 区域用能配置和设备关联分页
     */
    PageResult<LocationRelationRespVO> getLocationDeviceRelationPage(LocationDeviceRelationPageReqVO pageReqVO);

    /**
     * 获得区域用能配置和设备关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 区域用能配置和设备关联列表
     */
    List<LocationDeviceRelationDO> getLocationDeviceRelationList(LocationDeviceRelationExportReqVO exportReqVO);


    /**
    * 获得所有区域用能配置和设备关联列表
    *
    * @return 区域用能配置和设备关联列表
    */
    List<LocationDeviceRelationDO> getAllLocationDeviceRelationList( Long id,Integer type);
    
    /**
     * 获得所有区域用能配置和设备关联列表
     *
     * @param ids 列表集
     * @return 区域用能配置和设备关联列表
     */
    List<LocationDeviceRelationDO> getAllLocationDeviceRelationList(Collection<Long> ids, Integer type);
    
    /**
     * 获得所有区域用能配置和设备关联列表
     *
     * @return 区域用能配置和设备关联列表
     */
    List<LocationDeviceRelationDO> getAllEnergyLocationDeviceRelationList(String id, Integer type);
    
    /**
     * 获得所有区域用能配置和设备关联列表
     *
     * @return 区域用能配置和设备关联列表
     */
    List<LocationDeviceRelationDO> getAllEnergyLocationDeviceRelationList(Collection<String> ids, Integer type);
}
