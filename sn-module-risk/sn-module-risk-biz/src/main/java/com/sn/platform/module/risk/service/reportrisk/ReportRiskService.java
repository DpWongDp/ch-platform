package com.sn.platform.module.risk.service.reportrisk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskReqVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.UpdateSortReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 评估报告与清单绑定 Service 接口
 *
 * @author 生产安全
 */
public interface ReportRiskService {

    /**
     * 批量绑定评估报告
     * @param reportId 报告id
     * @param list 评估信息
     */
    void bindReportInfo(Long reportId, List<AssessTaskReqVO> list);

    /**
     * 创建评估报告与清单绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createReportRisk(@Valid ReportRiskCreateReqVO createReqVO);

    /**
     * 更新评估报告与清单绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateReportRisk(@Valid ReportRiskUpdateReqVO updateReqVO);

    /**
     * 批量更新排序或备注信息
     * @param vos
     */
    void batchUpdate(@Valid List<UpdateSortReqVO> vos);

    /**
     * 删除评估报告与清单绑定
     *
     * @param id 编号
     */
    void deleteReportRisk(Long id);

    /**
    * 批量删除评估报告与清单绑定
    * @param ids ids
    */
    void deleteBatchReportRisk(Set<Long> ids);

    /**
     * 获得评估报告与清单绑定
     *
     * @param id 编号
     * @return 评估报告与清单绑定
     */
    ReportRiskDO getReportRisk(Long id);

    /**
     * 获得评估报告与清单绑定列表
     *
     * @param ids 编号
     * @return 评估报告与清单绑定列表
     */
    List<ReportRiskDO> getReportRiskList(Collection<Long> ids);

    /**
     * 获得评估报告与清单绑定分页
     *
     * @param pageReqVO 分页查询
     * @return 评估报告与清单绑定分页
     */
    PageResult<ReportRiskDO> getReportRiskPage(ReportRiskPageReqVO pageReqVO);

    /**
     * 根据报告id获取风险清单
     * @param pageReqVO 分页查询
     * @return 分页列表
     */
    PageResult<RiskInfoRespVO> getRiskInfoPage(ReportRiskPageReqVO pageReqVO);

    /**
     * 获得评估报告与清单绑定列表, 用于 Excel 导出
     *
     * @param pageVO 查询条件
     * @return 评估报告与清单绑定列表
     */
    List<RiskInfoRespVO> getReportRiskList(ReportRiskPageReqVO pageVO);


    /**
    * 获得所有评估报告与清单绑定列表
    *
    * @return 评估报告与清单绑定列表
    */
    List<ReportRiskDO> getAllReportRiskList();

}
