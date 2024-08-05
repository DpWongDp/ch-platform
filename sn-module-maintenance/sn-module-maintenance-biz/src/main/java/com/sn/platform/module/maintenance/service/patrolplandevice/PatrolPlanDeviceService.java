package com.sn.platform.module.maintenance.service.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检关联设备 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolPlanDeviceService {

    /**
     * 创建巡检关联设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolPlanDevice(@Valid PatrolPlanDeviceCreateReqVO createReqVO);

    /**
     * 更新巡检关联设备
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolPlanDevice(@Valid PatrolPlanDeviceUpdateReqVO updateReqVO);

    /**
     * 删除巡检关联设备
     *
     * @param id 编号
     */
    void deletePatrolPlanDevice(Long id);

    /**
    * 批量删除巡检关联设备
    * @param ids ids
    */
    void deleteBatchPatrolPlanDevice(Set<Long> ids);

    /**
     * 获得巡检关联设备
     *
     * @param id 编号
     * @return 巡检关联设备
     */
    PatrolPlanDeviceDO getPatrolPlanDevice(Long id);

    /**
     * 获得巡检关联设备列表
     *
     * @param ids 编号
     * @return 巡检关联设备列表
     */
    List<PatrolPlanDeviceDO> getPatrolPlanDeviceList(Collection<Long> ids);

    /**
     * 获得巡检关联设备分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检关联设备分页
     */
    PageResult<PatrolPlanDeviceDO> getPatrolPlanDevicePage(PatrolPlanDevicePageReqVO pageReqVO);

    /**
     * 获得巡检关联设备列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检关联设备列表
     */
    List<PatrolPlanDeviceDO> getPatrolPlanDeviceList(PatrolPlanDeviceExportReqVO exportReqVO);

}
