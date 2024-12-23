package com.sn.platform.module.maintenance.service.patrolstandard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 巡检标准配置 Service 接口
 *
 * @author 广西文船
 */
public interface PatrolStandardService {

    /**
     * 创建巡检标准配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPatrolStandard(@Valid PatrolStandardCreateReqVO createReqVO);

    /**
     * 更新巡检标准配置
     *
     * @param updateReqVO 更新信息
     */
    void updatePatrolStandard(@Valid PatrolStandardUpdateReqVO updateReqVO);

    /**
     * 删除巡检标准配置
     *
     * @param id 编号
     */
    void deletePatrolStandard(Long id);

    /**
    * 批量删除巡检标准配置
    * @param ids ids
    */
    void deleteBatchPatrolStandard(Set<Long> ids);

    /**
     * 获得巡检标准配置
     *
     * @param id 编号
     * @return 巡检标准配置
     */
    PatrolStandardDO getPatrolStandard(Long id);

    /**
     * 获得巡检标准配置列表
     *
     * @param ids 编号
     * @return 巡检标准配置列表
     */
    List<PatrolStandardDO> getPatrolStandardList(Collection<Long> ids);

    /**
     * 获得巡检标准配置分页
     *
     * @param pageReqVO 分页查询
     * @return 巡检标准配置分页
     */
    PageResult<PatrolStandardDO> getPatrolStandardPage(PatrolStandardPageReqVO pageReqVO);

    /**
     * 获得巡检标准配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 巡检标准配置列表
     */
    List<PatrolStandardDO> getPatrolStandardList(PatrolStandardExportReqVO exportReqVO);
    /**
     * 获得巡检标准配置
     *
     * @param id 设备编号
     * @return 巡检标准配置
     */
    PatrolStandardDO getInfoByDeviceId(String id);
}
