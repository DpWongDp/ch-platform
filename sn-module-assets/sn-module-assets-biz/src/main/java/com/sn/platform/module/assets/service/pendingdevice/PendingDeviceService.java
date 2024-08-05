package com.sn.platform.module.assets.service.pendingdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDevicePageReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 运行时长待定设备 Service 接口
 *
 * @author 超级管理员
 */
public interface PendingDeviceService {

    /**
     * 创建运行时长待定设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPendingDevice(@Valid PendingDeviceCreateReqVO createReqVO);

    /**
     * 更新运行时长待定设备
     *
     * @param updateReqVO 更新信息
     */
    void updatePendingDevice(@Valid PendingDeviceUpdateReqVO updateReqVO);

    /**
     * 删除运行时长待定设备
     *
     * @param id 编号
     */
    void deletePendingDevice(Long id);

    /**
    * 批量删除运行时长待定设备
    * @param ids ids
    */
    void deleteBatchPendingDevice(Set<Long> ids);

    /**
     * 获得运行时长待定设备
     *
     * @param id 编号
     * @return 运行时长待定设备
     */
    PendingDeviceDO getPendingDevice(Long id);

    /**
     * 根据设备编号获取数据
     * @param deviceCode 设备Code
     * @return 设备信息
     */
    PendingDeviceDO getPendingDeviceByCode(String deviceCode);

    /**
     * 获得运行时长待定设备列表
     *
     * @param ids 编号
     * @return 运行时长待定设备列表
     */
    List<PendingDeviceDO> getPendingDeviceList(Collection<Long> ids);

    /**
     * 获得运行时长待定设备分页
     *
     * @param pageReqVO 分页查询
     * @return 运行时长待定设备分页
     */
    PageResult<PendingDeviceDO> getPendingDevicePage(PendingDevicePageReqVO pageReqVO);

    /**
     * 获得运行时长待定设备列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 运行时长待定设备列表
     */
    List<PendingDeviceDO> getPendingDeviceList(PendingDeviceExportReqVO exportReqVO);


    /**
    * 获得所有运行时长待定设备列表
    *
    * @return 运行时长待定设备列表
    */
    List<PendingDeviceDO> getAllPendingDeviceList();

}
