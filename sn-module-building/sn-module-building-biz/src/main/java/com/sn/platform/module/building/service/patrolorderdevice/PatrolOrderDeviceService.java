package com.sn.platform.module.building.service.patrolorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import jakarta.validation.Valid;

/**
 * 资产计划设备 Service 接口
 *
 * @author 顺德农商行
 */
public interface PatrolOrderDeviceService {

    /**
     * 创建资产计划设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolOrderDevice(@Valid PatrolOrderDeviceSaveReqVO createReqVO);

    /**
     * 更新资产计划设备
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolOrderDevice(@Valid PatrolOrderDeviceSaveReqVO updateReqVO);

    /**
     * 删除资产计划设备
     *
     * @param id 编号
     */
    void deletePatrolOrderDevice(Long id);

    /**
     * 获得资产计划设备
     *
     * @param id 编号
     * @return 资产计划设备
     */
    PatrolOrderDeviceDO getPatrolOrderDevice(Long id);

    /**
     * 获得资产计划设备分页
     *
     * @param pageReqVO 分页查询
     * @return 资产计划设备分页
     */
    PageResult<PatrolOrderDeviceDO> getPatrolOrderDevicePage(PatrolOrderDevicePageReqVO pageReqVO);

}