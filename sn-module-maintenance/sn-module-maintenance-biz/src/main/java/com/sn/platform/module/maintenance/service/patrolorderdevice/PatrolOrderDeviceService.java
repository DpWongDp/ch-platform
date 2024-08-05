package com.sn.platform.module.maintenance.service.patrolorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检工单关联设备管理 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolOrderDeviceService {

    /**
     * 创建巡检工单关联设备管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolOrderDevice(@Valid PatrolOrderDeviceCreateReqVO createReqVO);

    /**
     * 更新巡检工单关联设备管理
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolOrderDevice(@Valid PatrolOrderDeviceUpdateReqVO updateReqVO);

    /**
     * 删除巡检工单关联设备管理
     *
     * @param id 编号
     */
    void deletePatrolOrderDevice(Long id);

    /**
    * 批量删除巡检工单关联设备管理
    * @param ids ids
    */
    void deleteBatchPatrolOrderDevice(Set<Long> ids);

    /**
     * 获得巡检工单关联设备管理
     *
     * @param id 编号
     * @return 巡检工单关联设备管理
     */
    PatrolOrderDeviceDO getPatrolOrderDevice(Long id);

    /**
     * 获得巡检工单关联设备管理列表
     *
     * @param ids 编号
     * @return 巡检工单关联设备管理列表
     */
    List<PatrolOrderDeviceDO> getPatrolOrderDeviceList(Collection<Long> ids);

    /**
     * 获得巡检工单关联设备管理分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检工单关联设备管理分页
     */
    PageResult<PatrolOrderDeviceDO> getPatrolOrderDevicePage(PatrolOrderDevicePageReqVO pageReqVO);

    /**
     * 获得巡检工单关联设备管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检工单关联设备管理列表
     */
    List<PatrolOrderDeviceDO> getPatrolOrderDeviceList(PatrolOrderDeviceExportReqVO exportReqVO);


    /**
    * 获得所有巡检工单关联设备管理列表
    *
    * @return 巡检工单关联设备管理列表
    */
    List<PatrolOrderDeviceDO> getAllPatrolOrderDeviceList();

}
