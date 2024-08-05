package com.sn.platform.module.maintenance.service.templateorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 工单关联设备管理 Service 接口
 *
 * @author 广西文船
 */
public interface TemplateOrderDeviceService {

    /**
     * 创建工单关联设备管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplateOrderDevice(@Valid TemplateOrderDeviceCreateReqVO createReqVO);

    /**
     * 更新工单关联设备管理
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplateOrderDevice(@Valid TemplateOrderDeviceUpdateReqVO updateReqVO);

    /**
     * 删除工单关联设备管理
     *
     * @param id 编号
     */
    void deleteTemplateOrderDevice(Long id);

    /**
    * 批量删除工单关联设备管理
    * @param ids ids
    */
    void deleteBatchTemplateOrderDevice(Set<Long> ids);

    /**
     * 获得工单关联设备管理
     *
     * @param id 编号
     * @return 工单关联设备管理
     */
    TemplateOrderDeviceDO getTemplateOrderDevice(Long id);

    /**
     * 获得工单关联设备管理列表
     *
     * @param ids 编号
     * @return 工单关联设备管理列表
     */
    List<TemplateOrderDeviceDO> getTemplateOrderDeviceList(Collection<Long> ids);

    /**
     * 获得工单关联设备管理分页
     *
     * @param pageReqVO 分页查询
     * @return 工单关联设备管理分页
     */
    PageResult<TemplateOrderDeviceDO> getTemplateOrderDevicePage(TemplateOrderDevicePageReqVO pageReqVO);

    /**
     * 获得工单关联设备管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 工单关联设备管理列表
     */
    List<TemplateOrderDeviceDO> getTemplateOrderDeviceList(TemplateOrderDeviceExportReqVO exportReqVO);
    /**
     * 根据设备id获取题目
     *
     * @param
     * @return 设备关联的题目列表
     */
    List<TemplateOrderDeitemsDO> getDevideItems(Integer id);
}
