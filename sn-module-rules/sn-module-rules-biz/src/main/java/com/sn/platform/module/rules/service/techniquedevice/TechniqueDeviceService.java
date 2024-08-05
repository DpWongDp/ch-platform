package com.sn.platform.module.rules.service.techniquedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDevicePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺设备 Service 接口
 *
 * @author 超级管理员
 */
public interface TechniqueDeviceService {

    /**
     * 创建生产工艺设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createTechniqueDevice(@Valid TechniqueDeviceCreateReqVO createReqVO);

    /**
     * 更新生产工艺设备
     *
     * @param updateReqVO 更新信息
     */
    void updateTechniqueDevice(@Valid TechniqueDeviceUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺设备
     *
     * @param id 编号
     */
    void deleteTechniqueDevice(String id);

    /**
    * 批量删除生产工艺设备
    * @param ids ids
    */
    void deleteBatchTechniqueDevice(Set<String> ids);

    /**
     * 获得生产工艺设备
     *
     * @param id 编号
     * @return 生产工艺设备
     */
    TechniqueDeviceDO getTechniqueDevice(String id);

    /**
     * 获得生产工艺设备列表
     *
     * @param ids 编号
     * @return 生产工艺设备列表
     */
    List<TechniqueDeviceDO> getTechniqueDeviceList(Collection<String> ids);

    /**
     * 获得生产工艺设备分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺设备分页
     */
    PageResult<TechniqueDeviceDO> getTechniqueDevicePage(TechniqueDevicePageReqVO pageReqVO);

    /**
     * 获得生产工艺设备列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺设备列表
     */
    List<TechniqueDeviceDO> getTechniqueDeviceList(TechniqueDeviceExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺设备列表
    *
    * @return 生产工艺设备列表
    */
    List<TechniqueDeviceDO> getAllTechniqueDeviceList();
    
    /**
     * 获取 mapper
     * @return BaseMapper
     */
    BaseMapperX<TechniqueDeviceDO> getBaseMapper();
    
    /**
     * 通过计划编号删除工艺设备信息
     * @param planDetailCode 工艺计划编号
     */
    void deleteByCode(String planDetailCode);

}
