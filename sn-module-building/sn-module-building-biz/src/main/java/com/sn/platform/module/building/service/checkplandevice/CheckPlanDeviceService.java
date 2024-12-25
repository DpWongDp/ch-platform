package com.sn.platform.module.building.service.checkplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.checkplandevice.vo.CheckPlanDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkplandevice.CheckPlanDeviceDO;
import jakarta.validation.Valid;

/**
 * 盘点计划设备 Service 接口
 *
 * @author 顺德农商行
 */
public interface CheckPlanDeviceService {

    /**
     * 创建盘点计划设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckPlanDevice(@Valid CheckPlanDeviceSaveReqVO createReqVO);

    /**
     * 更新盘点计划设备
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckPlanDevice(@Valid CheckPlanDeviceSaveReqVO updateReqVO);

    /**
     * 删除盘点计划设备
     *
     * @param id 编号
     */
    void deleteCheckPlanDevice(Long id);

    /**
     * 获得盘点计划设备
     *
     * @param id 编号
     * @return 盘点计划设备
     */
    CheckPlanDeviceDO getCheckPlanDevice(Long id);

    /**
     * 获得盘点计划设备分页
     *
     * @param pageReqVO 分页查询
     * @return 盘点计划设备分页
     */
    PageResult<CheckPlanDeviceDO> getCheckPlanDevicePage(CheckPlanDevicePageReqVO pageReqVO);

}