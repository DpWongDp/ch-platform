package com.sn.platform.module.knowl.service.trainquestion;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.*;
import com.sn.platform.module.knowl.dal.dataobject.trainquestion.TrainQuestionDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 培训题库 Service 接口
 *
 * @author 广西文船
 */
public interface TrainQuestionService {

    /**
     * 随机获取指定类型题目
     * @param type 题目类型
     * @param number 数量
     * @return 最终题目列表
     */
    List<TrainQuestionRespVO> randomQuestion(Integer type, Integer number);

    /**
     * 创建培训题库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainQuestion(@Valid TrainQuestionCreateReqVO createReqVO);

    /**
     * 更新培训题库
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainQuestion(@Valid TrainQuestionUpdateReqVO updateReqVO);

    /**
     * 删除培训题库
     *
     * @param id 编号
     */
    void deleteTrainQuestion(Long id);

    /**
    * 批量删除培训题库
    * @param ids ids
    */
    void deleteBatchTrainQuestion(Set<Long> ids);

    /**
     * 获得培训题库
     *
     * @param id 编号
     * @return 培训题库
     */
    TrainQuestionDO getTrainQuestion(Long id);

    /**
     * 获得培训题库列表
     *
     * @param ids 编号
     * @return 培训题库列表
     */
    List<TrainQuestionDO> getTrainQuestionList(Collection<Long> ids);

    /**
     * 获得培训题库分页
     *
     * @param pageReqVO 分页查询
     * @return 培训题库分页
     */
    PageResult<TrainQuestionDO> getTrainQuestionPage(TrainQuestionPageReqVO pageReqVO);

    /**
     * 获得培训题库列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训题库列表
     */
    List<TrainQuestionDO> getTrainQuestionList(TrainQuestionExportReqVO exportReqVO);

    /**
     * <h2>导入题库表信息</h2>
     * @param list 题库表信息
     * @return 结果 String
     */
    String importQuestionList(List<TrainQuestionImportExeclVO> list);

    /**
     * 推送所有题库到摆渡系统
     */
    void syncQuestionToFerry();

    /**
     * 同步所有摆渡系统到题库
     */
    void syncFerryToQuestion();

}
