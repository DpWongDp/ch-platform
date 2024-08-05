package com.sn.platform.module.maintenance.service.templateplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 保养计划关联设备 Service 接口
 *
 * @author 广西文船
 */
public interface TemplatePlanDeviceService {

    /**
     * 创建保养计划关联设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplatePlanDevice(@Valid TemplatePlanDeviceCreateReqVO createReqVO);

    /**
     * 更新保养计划关联设备
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplatePlanDevice(@Valid TemplatePlanDeviceUpdateReqVO updateReqVO);

    /**
     * 删除保养计划关联设备
     *
     * @param id 编号
     */
    void deleteTemplatePlanDevice(Long id);

    /**
    * 批量删除保养计划关联设备
    * @param ids ids
    */
    void deleteBatchTemplatePlanDevice(Set<Long> ids);

    /**
     * 获得保养计划关联设备
     *
     * @param id 编号
     * @return 保养计划关联设备
     */
    TemplatePlanDeviceDO getTemplatePlanDevice(Long id);

    /**
     * 获得保养计划关联设备列表
     *
     * @param ids 编号
     * @return 保养计划关联设备列表
     */
    List<TemplatePlanDeviceDO> getTemplatePlanDeviceList(Collection<Long> ids);

    /**
     * 获得保养计划关联设备分页
     *
     * @param pageReqVO 分页查询
     * @return 保养计划关联设备分页
     */
    PageResult<TemplatePlanDeviceDO> getTemplatePlanDevicePage(TemplatePlanDevicePageReqVO pageReqVO);

    /**
     * 获得保养计划关联设备列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养计划关联设备列表
     */
    List<TemplatePlanDeviceDO> getTemplatePlanDeviceList(TemplatePlanDeviceExportReqVO exportReqVO);

}
