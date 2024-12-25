package com.sn.platform.module.building.service.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolplandevice.vo.PatrolPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import jakarta.validation.Valid;

/**
 * 资产计划设备 Service 接口
 *
 * @author 顺德农商行
 */
public interface PatrolPlanDeviceService {

    /**
     * 创建资产计划设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolPlanDevice(@Valid PatrolPlanDeviceSaveReqVO createReqVO);

    /**
     * 更新资产计划设备
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolPlanDevice(@Valid PatrolPlanDeviceSaveReqVO updateReqVO);

    /**
     * 删除资产计划设备
     *
     * @param id 编号
     */
    void deletePatrolPlanDevice(Long id);

    /**
     * 获得资产计划设备
     *
     * @param id 编号
     * @return 资产计划设备
     */
    PatrolPlanDeviceDO getPatrolPlanDevice(Long id);

    /**
     * 获得资产计划设备分页
     *
     * @param pageReqVO 分页查询
     * @return 资产计划设备分页
     */
    PageResult<PatrolPlanDeviceDO> getPatrolPlanDevicePage(PatrolPlanDevicePageReqVO pageReqVO);

}