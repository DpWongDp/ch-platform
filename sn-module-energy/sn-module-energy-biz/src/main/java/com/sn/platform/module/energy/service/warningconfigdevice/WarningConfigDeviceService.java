package com.sn.platform.module.energy.service.warningconfigdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.*;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 用能预警配置设备关联 Service 接口
 *
 * @author 广西文船
 */
public interface WarningConfigDeviceService {

    /**
     * 创建用能预警配置设备关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarningConfigDevice(@Valid WarningConfigDeviceCreateReqVO createReqVO);
    /**
     * 创建用能预警配置设备关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarningDeviceByList(@Valid WarningCreateReqVO createReqVO);


    /**
     * 更新用能预警配置设备关联
     *
     * @param updateReqVO 更新信息
     */
    void updateWarningConfigDevice(@Valid WarningConfigDeviceUpdateReqVO updateReqVO);

    /**
     * 删除用能预警配置设备关联
     *
     * @param id 编号
     */
    void deleteWarningConfigDevice(Long id);

    /**
    * 批量删除用能预警配置设备关联
    * @param ids ids
    */
    void deleteBatchWarningConfigDevice(Set<Long> ids);

    /**
     * 获得用能预警配置设备关联
     *
     * @param id 编号
     * @return 用能预警配置设备关联
     */
    WarningConfigDeviceDO getWarningConfigDevice(Long id);

    /**
     * 获得用能预警配置设备关联列表
     *
     * @param ids 编号
     * @return 用能预警配置设备关联列表
     */
    List<WarningConfigDeviceDO> getWarningConfigDeviceList(Collection<Long> ids);

    /**
     * 获得用能预警配置设备关联分页
     *
     * @param pageReqVO 分页查询
     * @return 用能预警配置设备关联分页
     */
    PageResult<WarningConfigDeviceDO> getWarningConfigDevicePage(WarningConfigDevicePageReqVO pageReqVO);

    /**
     * 获得用能预警配置设备关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 用能预警配置设备关联列表
     */
    List<WarningConfigDeviceDO> getWarningConfigDeviceList(WarningConfigDeviceExportReqVO exportReqVO);


    /**
    * 获得所有用能预警配置设备关联列表
    *
    * @return 用能预警配置设备关联列表
    */
    List<WarningConfigDeviceDO> getAllWarningConfigDeviceList();

    List<WarningConfigDeviceDO> getWarningDeviceList( Long warnConfigId);

}
