package com.sn.platform.module.knowl.service.examineuserbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.dto.ExamineUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.*;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 考试用户绑定 Service 接口
 *
 * @author 广西文船
 */
public interface ExamineUserBindService {

    /**
     * 批量更新考核状态
     */
    void batchPapersState();

    /**
     * 批量绑定考核用户信息
     * @param createReqDTO 创建参数
     */
    void batchBindExamineUser(@Valid ExamineUserBindCreateReqDTO createReqDTO);

    /**
     * 创建考试用户绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createExamineUserBind(@Valid ExamineUserBindCreateReqVO createReqVO);

    /**
     * 更新考试用户绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateExamineUserBind(@Valid ExamineUserBindUpdateReqVO updateReqVO);

    /**
     * 删除考试用户绑定
     *
     * @param id 编号
     */
    void deleteExamineUserBind(Long id);

    /**
    * 批量删除考试用户绑定
    * @param ids ids
    */
    void deleteBatchExamineUserBind(Set<Long> ids);

    /**
     * 获得考试用户绑定
     *
     * @param id 编号
     * @return 考试用户绑定
     */
    ExamineUserBindRespVO getExamineUserBind(Long id);

    /**
     * 根据用户绑定id获取试卷信息
     * @param id 编号
     * @return 结果
     */
    List<ExamineUserBindRespVO> getExamineById(Long id);

    /**
     * 获得考试用户绑定列表
     *
     * @param ids 编号
     * @return 考试用户绑定列表
     */
    List<ExamineUserBindDO> getExamineUserBindList(Collection<Long> ids);

    /**
     * 获得考试用户绑定分页
     *
     * @param pageReqVO 分页查询
     * @return 考试用户绑定分页
     */
    PageResult<ExamineUserBindRespVO> getExamineUserBindPage(ExamineUserBindPageReqVO pageReqVO);

    /**
     * 获得考试用户绑定列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 考试用户绑定列表
     */
    List<ExamineUserBindDO> getExamineUserBindList(ExamineUserBindExportReqVO exportReqVO);

    /**
     * 报表-获取考核考试数
     * @param userId 用户id
     * @return 统计结果
     */
    ExamineInfoCountVO getExamineInfoCount(Long userId);

    /**
     * 报表-统计考核考试类型
     * @param userId 用户id
     * @param countType 统计类型, 0 累计 1 本年
     * @return 统计结果
     */
    ExamineTypeCountVO getExamineTypeCount(Long userId, Integer countType);

    /**
     * 报表-统计考核及格率
     * @param userId 用户id
     * @param countType 统计类型, 0 累计 1 本年
     * @return 统计结果
     */
    ExaminePassRateCountVO getPassRateCount(Long userId, Integer countType);

    /**
     * 推送考核用户绑定信息到摆渡中间表
     * @param id id
     * @param userId 用户id
     * @return 结果
     */
    Boolean pushToFerry(Long id, Long userId);

    /**
     * 获取用户考试试卷和结果信息
     * @return 试卷+结果信息
     */
    ExamineUserBindResultVO getUserExamineResult(Long examineUserBindId);
}
