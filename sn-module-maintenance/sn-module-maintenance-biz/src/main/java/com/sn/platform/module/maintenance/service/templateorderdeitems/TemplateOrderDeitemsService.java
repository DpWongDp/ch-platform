package com.sn.platform.module.maintenance.service.templateorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 工单关联设备填写管理 Service 接口
 *
 * @author 广西文船
 */
public interface TemplateOrderDeitemsService {

    /**
     * 创建工单关联设备填写管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplateOrderDeitems(@Valid TemplateOrderDeitemsCreateReqVO createReqVO);

    /**
     * 更新工单关联设备填写管理
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplateOrderDeitems(@Valid TemplateOrderDeitemsUpdateReqVO updateReqVO);

    /**
     * 删除工单关联设备填写管理
     *
     * @param id 编号
     */
    void deleteTemplateOrderDeitems(Long id);

    /**
    * 批量删除工单关联设备填写管理
    * @param ids ids
    */
    void deleteBatchTemplateOrderDeitems(Set<Long> ids);

    /**
     * 获得工单关联设备填写管理
     *
     * @param id 编号
     * @return 工单关联设备填写管理
     */
    TemplateOrderDeitemsDO getTemplateOrderDeitems(Long id);

    /**
     * 获得工单关联设备填写管理列表
     *
     * @param ids 编号
     * @return 工单关联设备填写管理列表
     */
    List<TemplateOrderDeitemsDO> getTemplateOrderDeitemsList(Collection<Long> ids);

    /**
     * 获得工单关联设备填写管理分页
     *
     * @param pageReqVO 分页查询
     * @return 工单关联设备填写管理分页
     */
    PageResult<TemplateOrderDeitemsDO> getTemplateOrderDeitemsPage(TemplateOrderDeitemsPageReqVO pageReqVO);

    /**
     * 获得工单关联设备填写管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 工单关联设备填写管理列表
     */
    List<TemplateOrderDeitemsDO> getTemplateOrderDeitemsList(TemplateOrderDeitemsExportReqVO exportReqVO);

}
