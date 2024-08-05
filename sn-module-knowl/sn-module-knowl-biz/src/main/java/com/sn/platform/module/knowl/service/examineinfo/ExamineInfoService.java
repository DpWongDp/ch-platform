package com.sn.platform.module.knowl.service.examineinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.*;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCountVO;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 培训考试计划 Service 接口
 *
 * @author 广西文船
 */
public interface ExamineInfoService {

    /**
     * 批量更新考核状态
     */
    void batchExamineState();

    /**
     * 创建培训考试计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createExamineInfo(@Valid ExamineInfoCreateReqVO createReqVO);

    /**
     * 更新培训考试计划
     *
     * @param updateReqVO 更新信息
     */
    void updateExamineInfo(@Valid ExamineInfoUpdateReqVO updateReqVO);

    /**
     * 删除培训考试计划
     *
     * @param id 编号
     */
    void deleteExamineInfo(Long id);

    /**
    * 批量删除培训考试计划
    * @param ids ids
    */
    void deleteBatchExamineInfo(Set<Long> ids);

    /**
     * 获得培训考试计划
     *
     * @param id 编号
     * @return 培训考试计划
     */
    ExamineInfoDO getExamineInfo(Long id);

    /**
     * 获得培训考试计划列表
     *
     * @param ids 编号
     * @return 培训考试计划列表
     */
    List<ExamineInfoDO> getExamineInfoList(Collection<Long> ids);

    /**
     * 获得培训考试计划分页
     *
     * @param pageReqVO 分页查询
     * @return 培训考试计划分页
     */
    PageResult<ExamineInfoRespVO> getExamineInfoPage(ExamineInfoPageReqVO pageReqVO);

    /**
     * 获取分页列表统计数
     * @param pageVO 分页参数
     * @return 结果
     */
    TrainInfoCountVO getExamineInfoCount(ExamineInfoPageReqVO pageVO);

    /**
     * 获得培训考试计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训考试计划列表
     */
    List<ExamineInfoDO> getExamineInfoList(ExamineInfoExportReqVO exportReqVO);

    /**
     * 同步所有考核计划到摆渡中间表数据
     */
    void syncExamineToFerry();

    /**
     * 同步所有摆渡中间表数据到考核计划
     */
    void syncFerryToExamine();

    /**
     * 同步所有考核计划用户信息
     */
    void syncExamineUser();
}
