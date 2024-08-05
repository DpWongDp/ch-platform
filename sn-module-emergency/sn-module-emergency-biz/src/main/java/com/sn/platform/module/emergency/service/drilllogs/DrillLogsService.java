package com.sn.platform.module.emergency.service.drilllogs;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespDTO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.*;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 应急演练记录管理 Service 接口
 *
 * @author 广西文船
 */
public interface DrillLogsService {

    /**
     * 创建应急演练记录管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDrillLogs(@Valid DrillLogsCreateReqVO createReqVO);

    /**
     * 更新应急演练记录管理
     *
     * @param updateReqVO 更新信息
     */
    void updateDrillLogs(@Valid DrillLogsUpdateReqVO updateReqVO);

    /**
     * 删除应急演练记录管理
     *
     * @param id 编号
     */
    void deleteDrillLogs(Long id);

    /**
    * 批量删除应急演练记录管理
    * @param ids ids
    */
    void deleteBatchDrillLogs(Set<Long> ids);

    /**
     * 获得应急演练记录管理
     *
     * @param id 编号
     * @return 应急演练记录管理
     */
    DrillLogsRespVO getDrillLogs(Long id);
    /**
     * 获得应急演练记录管理DTO
     *
     * @param id 编号
     * @return 应急演练记录管理
     */
    DrillLogsRespDTO getDrillLogsDTO(Long id);

    /**
     * 获得应急演练记录管理列表
     *
     * @param ids 编号
     * @return 应急演练记录管理列表
     */
    List<DrillLogsDO> getDrillLogsList(Collection<Long> ids);

    /**
     * 获得应急演练记录管理分页
     *
     * @param pageReqVO 分页查询
     * @return 应急演练记录管理分页
     */
    PageResult<DrillLogsRespVO> getDrillLogsPage(DrillLogsPageReqVO pageReqVO);

    /**
     * 获得应急演练记录管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急演练记录管理列表
     */
    List<DrillLogsDO> getDrillLogsList(DrillLogsExportReqVO exportReqVO);

    /**
     * 获得应急演练记录首页统计
     *
     * @param exportReqVO 查询条件
     * @return 应急演练记录首页统计
     */
    DrillLogsCountRespVO getDrillLogsCountInfo(DrillLogsExportReqVO exportReqVO);
    /**
     * 获得按照预案类型统计
     *
     * @param type 查询条件
     * @return 预案类型首页统计
     */
    DrillLogsCountByProposalRespVO getDrillLogsCountByProposalType(String type);
    /**
     * 获得应急演练记录统计
     *
     * @param type 查询条件
     * @return 应急演练记录统计
     */
    DrillLogsCountByTimeRespVO getDrillLogsCountByTime(String type);
    /**
     * 统计近一年应急演练记录
     *
     * @return 一年应急演练记录统计
     */
    List<DrillLogsCountByYearVo> getProposalCountByYear();

    /**
     * xxl-job所关联的业务
     */
    Boolean createDrillLogsByJob();
    /**
     * BIM应急演练统计
     *
     * @param
     * @return 应急预案管理
     */
    EmergencyMiddleInfoRespDTO getEmergencyMiddleInfo();
}
