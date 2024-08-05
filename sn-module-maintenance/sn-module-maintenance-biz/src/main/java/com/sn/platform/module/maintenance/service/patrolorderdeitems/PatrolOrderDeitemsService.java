package com.sn.platform.module.maintenance.service.patrolorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检工单关联设备填写管理 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolOrderDeitemsService {

    /**
     * 创建巡检工单关联设备填写管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolOrderDeitems(@Valid PatrolOrderDeitemsCreateReqVO createReqVO);

    /**
     * 更新巡检工单关联设备填写管理
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolOrderDeitems(@Valid PatrolOrderDeitemsUpdateReqVO updateReqVO);

    /**
     * 删除巡检工单关联设备填写管理
     *
     * @param id 编号
     */
    void deletePatrolOrderDeitems(Long id);

    /**
    * 批量删除巡检工单关联设备填写管理
    * @param ids ids
    */
    void deleteBatchPatrolOrderDeitems(Set<Long> ids);

    /**
     * 获得巡检工单关联设备填写管理
     *
     * @param id 编号
     * @return 巡检工单关联设备填写管理
     */
    PatrolOrderDeitemsDO getPatrolOrderDeitems(Long id);

    /**
     * 获得巡检工单关联设备填写管理列表
     *
     * @param ids 编号
     * @return 巡检工单关联设备填写管理列表
     */
    List<PatrolOrderDeitemsDO> getPatrolOrderDeitemsList(Collection<Long> ids);

    /**
     * 获得巡检工单关联设备填写管理分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检工单关联设备填写管理分页
     */
    PageResult<PatrolOrderDeitemsDO> getPatrolOrderDeitemsPage(PatrolOrderDeitemsPageReqVO pageReqVO);

    /**
     * 获得巡检工单关联设备填写管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检工单关联设备填写管理列表
     */
    List<PatrolOrderDeitemsDO> getPatrolOrderDeitemsList(PatrolOrderDeitemsExportReqVO exportReqVO);


    /**
    * 获得所有巡检工单关联设备填写管理列表
    *
    * @return 巡检工单关联设备填写管理列表
    */
    List<PatrolOrderDeitemsDO> getAllPatrolOrderDeitemsList();

}
