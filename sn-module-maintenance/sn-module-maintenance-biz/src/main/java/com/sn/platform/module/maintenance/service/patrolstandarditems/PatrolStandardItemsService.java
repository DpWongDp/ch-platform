package com.sn.platform.module.maintenance.service.patrolstandarditems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 维保标准关联项目表(保养,巡检) Service 接口
 *
 * @author 广西文船
 */
public interface PatrolStandardItemsService {

    /**
     * 创建维保标准关联项目表(保养,巡检)
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolStandardItems(@Valid PatrolStandardItemsCreateReqVO createReqVO);

    /**
     * 更新维保标准关联项目表(保养,巡检)
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolStandardItems(@Valid PatrolStandardItemsUpdateReqVO updateReqVO);

    /**
     * 删除维保标准关联项目表(保养,巡检)
     *
     * @param id 编号
     */
    void deletePatrolStandardItems(Long id);

    /**
    * 批量删除维保标准关联项目表(保养,巡检)
    * @param ids ids
    */
    void deleteBatchPatrolStandardItems(Set<Long> ids);

    /**
     * 获得维保标准关联项目表(保养,巡检)
     *
     * @param id 编号
     * @return 维保标准关联项目表(保养,巡检)
     */
    PatrolStandardItemsDO getPatrolStandardItems(Long id);

    /**
     * 获得维保标准关联项目表(保养,巡检)列表
     *
     * @param ids 编号
     * @return 维保标准关联项目表(保养,巡检)列表
     */
    List<PatrolStandardItemsDO> getPatrolStandardItemsList(Collection<Long> ids);

    /**
     * 获得维保标准关联项目表(保养,巡检)分页
     *
     * @param pageReqVO 分页查询
     * @return 维保标准关联项目表(保养,巡检)分页
     */
    PageResult<PatrolStandardItemsDO> getPatrolStandardItemsPage(PatrolStandardItemsPageReqVO pageReqVO);

    /**
     * 获得维保标准关联项目表(保养,巡检)列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 维保标准关联项目表(保养,巡检)列表
     */
    List<PatrolStandardItemsDO> getPatrolStandardItemsList(PatrolStandardItemsExportReqVO exportReqVO);

}
