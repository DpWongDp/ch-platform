package com.sn.platform.module.energy.service.devicelevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.*;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 仪表层级配置管理 Service 接口
 *
 * @author 广西文船
 */
public interface DeviceLevelService {

    /**
     * 创建仪表层级配置管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceLevel(@Valid DeviceLevelCreateReqVO createReqVO);

    /**
     * 更新仪表层级配置管理
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceLevel(@Valid DeviceLevelUpdateReqVO updateReqVO);

    /**
     * 删除仪表层级配置管理
     *
     * @param id 编号
     */
    void deleteDeviceLevel(Long id);

    /**
    * 批量删除仪表层级配置管理
    * @param ids ids
    */
    void deleteBatchDeviceLevel(Set<Long> ids);

    /**
     * 获得仪表层级配置管理
     *
     * @param id 编号
     * @return 仪表层级配置管理
     */
    DeviceLevelDO getDeviceLevel(Long id);

    /**
     * 获得仪表层级配置管理列表
     *
     * @param ids 编号
     * @return 仪表层级配置管理列表
     */
    List<DeviceLevelDO> getDeviceLevelList(Collection<Long> ids);

    /**
     * 获得仪表层级配置管理分页
     *
     * @param pageReqVO 分页查询
     * @return 仪表层级配置管理分页
     */
    PageResult<DeviceLevelDO> getDeviceLevelPage(DeviceLevelPageReqVO pageReqVO);

    /**
     * 获得仪表层级配置管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 仪表层级配置管理列表
     */
    List<DeviceLevelDO> getDeviceLevelList(DeviceLevelExportReqVO exportReqVO);


    /**
    * 获得所有仪表层级配置管理列表
    *
    * @return 仪表层级配置管理列表
    */
    List<DeviceLevelDO> getAllDeviceLevelList();

    /**
     * <h2>获取设备层级列表(树结构)</h2>
     * @param type 设备类型: 1电，2水,3气
     * @return {@link DeviceLevelTreeRepVO} 设备层级结构(树结构)
     */
    List<DeviceLevelTreeRepVO> deviceLevelListByTree(Integer type);
    /**
     * 创建仪表层级配置管理List
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createDeviceLevelList(@Valid List<DeviceLevelCreateReqVO> createReqVO);
    /**
     * 查询水电表设备List
     *
     * @param
     * @return 编号
     */
    PageResult<DeviceRespDTO> getDevicePage(@Valid DevicePageReqVO pageVO);
    /**
     * 通过区域和设备类型获取关联设备
     */
    List<DeviceRespDTO>  getListBySpaceId(DevicePageReqVO pageVO);
    
    BaseMapperX<DeviceLevelDO> getBaseMapper();

    /**
     * 获得仪表层级配置管理列表, 并过滤掉已经存在绑定关系的设备
     * @param parentId 父级ID
     * @param type 类型（0水表，1电表）
     * @param spaceId 区域ID
     * @return 仪表层级配置管理列表
     */
    List<DeviceLevelDO> getAllDeviceLevelFilterLocationRelation(Long parentId, Integer type, String spaceId);

    /**
     * 获得仪表层级配置管理列表, 并过滤掉已经存在绑定关系的设备-分项用能
     * @param parentId 父级ID
     * @param type 类型（0水表，1电表）
     * @param subitemId 分项ID
     * @return 仪表层级配置管理列表
     */
    List<DeviceLevelDO> getAllDeviceLevelFilterSubitemRelation(Long parentId, Integer type, Long subitemId);
}
