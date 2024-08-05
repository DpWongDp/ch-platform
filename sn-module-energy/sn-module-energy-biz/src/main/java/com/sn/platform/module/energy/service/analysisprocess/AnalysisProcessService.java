package com.sn.platform.module.energy.service.analysisprocess;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import jakarta.validation.Valid;

import java.text.ParseException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 产品、工艺能耗统计 Service 接口
 *
 * @author ZHH
 */
public interface AnalysisProcessService {

    /**
     * 创建产品、工艺能耗统计
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAnalysisProcess(@Valid AnalysisProcessCreateReqVO createReqVO);

    /**
     * 更新产品、工艺能耗统计
     *
     * @param updateReqVO 更新信息
     */
    void updateAnalysisProcess(@Valid AnalysisProcessUpdateReqVO updateReqVO);

    /**
     * 删除产品、工艺能耗统计
     *
     * @param id 编号
     */
    void deleteAnalysisProcess(Long id);

    /**
    * 批量删除产品、工艺能耗统计
    * @param ids ids
    */
    void deleteBatchAnalysisProcess(Set<Long> ids);

    /**
     * 获得产品、工艺能耗统计
     *
     * @param id 编号
     * @return 产品、工艺能耗统计
     */
    AnalysisProcessDO getAnalysisProcess(Long id);

    /**
     * 获得产品、工艺能耗统计列表
     *
     * @param ids 编号
     * @return 产品、工艺能耗统计列表
     */
    List<AnalysisProcessDO> getAnalysisProcessList(Collection<Long> ids);

    /**
     * 获得产品、工艺能耗统计分页
     *
     * @param pageReqVO 分页查询
     * @return 产品、工艺能耗统计分页
     */
    PageResult<AnalysisProcessGroupPageVO> getAnalysisProcessPage(AnalysisProcessPageReqVO pageReqVO) throws ParseException;

    /**
     * 获得产品、工艺能耗统计列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 产品、工艺能耗统计列表
     */
    List<AnalysisProcessGroupPageVO> getAnalysisProcessList(AnalysisProcessExportReqVO exportReqVO) throws ParseException;


    /**
    * 获得所有产品、工艺能耗统计列表
    *
    * @return 产品、工艺能耗统计列表
    */
    List<AnalysisProcessGroupPageVO> getAllAnalysisProcessList();

    /**
    * 根据时间与物量类型 查询工艺能耗统计-单位电、水、气图 统计
    * @param productStatisticsReqVO 查询参数
    * @return {@link AnalysisProductEnergyStatisticsRespVO}
    * @author ZHH
    */
    List<AnalysisProductEnergyStatisticsRespVO> productEnergyStatistics(AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException;


    /**
     * 根据时间与产品工艺 查询产品能耗统计-单位电、水、气图 统计
     * @param productStatisticsReqVO 查询参数
     * @return {@link AnalysisProductEnergyStatisticsRespVO}
     * @author ZHH
     */
    List<AnalysisProductEnergyStatisticsRespVO> workmanshipEnergyStatistics(AnalysisWorkmanShipEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException;


    /**
     * 根据时间与物量类型 查询工艺能耗统计-单位电、水、气图 统计
     * @param productStatisticsReqVO 查询参数
     * @return {@link AnalysisFxProductEnergyRespVO}
     * @author ZHH
     */
    List<AnalysisFxProductEnergyRespVO> fxProductEnergyStatistics(AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException;


    /**
     * 根据时间与产品工艺 查询产品能耗统计-单位电、水、气图 统计
     * @param productStatisticsReqVO 查询参数
     * @return {@link AnalysisFxProductEnergyRespVO}
     * @author ZHH
     */
    List<AnalysisFxProductEnergyRespVO> fxWorkmanshipEnergyStatistics(AnalysisWorkmanShipEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException;
}
