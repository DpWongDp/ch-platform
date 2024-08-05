package com.sn.platform.module.risk.service.assessments;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportPageReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险研判库报告 Service 接口
 *
 * @author 生产安全
 */
public interface AssessmentsReportService {

    /**
     * 创建风险研判库报告
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAssessmentsReport(@Valid AssessmentsReportCreateReqVO createReqVO);

    /**
     * 更新风险研判库报告
     *
     * @param updateReqVO 更新信息
     */
    void updateAssessmentsReport(@Valid AssessmentsReportUpdateReqVO updateReqVO);

    /**
     * 删除风险研判库报告
     *
     * @param id 编号
     */
    void deleteAssessmentsReport(Long id);

    /**
    * 批量删除风险研判库报告
    * @param ids ids
    */
    void deleteBatchAssessmentsReport(Set<Long> ids);

    /**
     * 获得风险研判库报告
     *
     * @param id 编号
     * @return 风险研判库报告
     */
    AssessmentsReportDO getAssessmentsReport(Long id);

    /**
     * 获得风险研判库报告列表
     *
     * @param ids 编号
     * @return 风险研判库报告列表
     */
    List<AssessmentsReportDO> getAssessmentsReportList(Collection<Long> ids);

    /**
     * 获得风险研判库报告分页
     *
     * @param pageReqVO 分页查询
     * @return 风险研判库报告分页
     */
    PageResult<AssessmentsReportDO> getAssessmentsReportPage(AssessmentsReportPageReqVO pageReqVO);

    /**
     * 获得风险研判库报告列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险研判库报告列表
     */
    List<AssessmentsReportDO> getAssessmentsReportList(AssessmentsReportExportReqVO exportReqVO);


    /**
    * 获得所有风险研判库报告列表
    *
    * @return 风险研判库报告列表
    */
    List<AssessmentsReportDO> getAllAssessmentsReportList();

    /**
     * 检查是否存在当月的月度报告
     */
    List<AssessmentsReportDO> checkAndGetMonthReport();

    /**
     * 创建风险研判库报告
     *
     * @param reportDO 创建信息
     * @return 编号
     */
    Long createAssessmentsReport(@Valid AssessmentsReportDO reportDO);
}
