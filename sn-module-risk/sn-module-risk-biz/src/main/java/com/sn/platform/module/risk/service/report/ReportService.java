package com.sn.platform.module.risk.service.report;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.report.vo.*;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险评估报告 Service 接口
 *
 * @author 广西文船
 */
public interface ReportService {

    /**
     * 创建风险评估报告(发起流程)
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createReport(@Valid ReportCreateReqVO createReqVO);

    /**
     * 更新风险评估报告
     *
     * @param updateReqVO 更新信息
     */
    void updateReport(@Valid ReportUpdateReqVO updateReqVO);

    /**
     * 发布风险评估报告
     * @param id id
     */
    void pushReport(Long id);

    /**
     * 删除风险评估报告
     *
     * @param id 编号
     */
    void deleteReport(Long id);

    /**
    * 批量删除风险评估报告
    * @param ids ids
    */
    void deleteBatchReport(Set<Long> ids);

    /**
     * 获得风险评估报告
     *
     * @param id 编号
     * @return 风险评估报告
     */
    ReportDO getReport(Long id);

    /**
     * 获得风险评估报告列表
     *
     * @param ids 编号
     * @return 风险评估报告列表
     */
    List<ReportDO> getReportList(Collection<Long> ids);

    /**
     * 获得风险评估报告分页
     *
     * @param pageReqVO 分页查询
     * @return 风险评估报告分页
     */
    PageResult<ReportDO> getReportPage(ReportPageReqVO pageReqVO);

    /**
     * 获得风险评估报告列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险评估报告列表
     */
    List<ReportDO> getReportList(ReportExportReqVO exportReqVO);

    /**
     * 处理风险评估报告(通过流程)
     * @param reqVO 请求参数
     */
    void approveTask(ReportHandleReqVO reqVO);
}
