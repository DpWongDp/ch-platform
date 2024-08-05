package com.sn.platform.module.knowl.service.trainuserbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.dto.TrainUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.*;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 培训用户绑定 Service 接口
 *
 * @author 广西文船
 */
public interface TrainUserBindService {

    /**
     * 批量绑定培训用户信息
     * @param reqDTO 创建参数
     */
    void batchBindExamineUser(TrainUserBindCreateReqDTO reqDTO);

    /**
     * 创建培训用户绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainUserBind(@Valid TrainUserBindCreateReqVO createReqVO);

    /**
     * 更新培训用户绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainUserBind(@Valid TrainUserBindUpdateReqVO updateReqVO);

    /**
     * 删除培训用户绑定
     *
     * @param id 编号
     */
    void deleteTrainUserBind(Long id);

    /**
    * 批量删除培训用户绑定
    * @param ids ids
    */
    void deleteBatchTrainUserBind(Set<Long> ids);

    /**
     * 获得培训用户绑定
     *
     * @param id 编号
     * @return 培训用户绑定
     */
    TrainUserBindRespVO getTrainUserBind(Long id);

    /**
     * 根据培训计划Id获得培训用户绑定
     * @param id 培训计划Id
     * @return 培训用户绑定
     */
    List<TrainUserBindRespVO> getTrainUserByTrainInfoId(Long id);

    /**
     * 当前用户获取培训数据
     */
    TrainInfoRespVO getTrainLoginUser(Long trainInfoId, Long userId);

    /**
     * 获得培训用户绑定列表
     *
     * @param ids 编号
     * @return 培训用户绑定列表
     */
    List<TrainUserBindDO> getTrainUserBindList(Collection<Long> ids);

    /**
     * 获得培训用户绑定分页
     *
     * @param pageReqVO 分页查询
     * @return 培训用户绑定分页
     */
    PageResult<TrainUserBindRespVO> getTrainUserBindPage(TrainUserBindPageReqVO pageReqVO);

    /**
     * 获得培训用户绑定列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训用户绑定列表
     */
    List<TrainUserBindDO> getTrainUserBindList(TrainUserBindExportReqVO exportReqVO);

    /**
     * 导出培训课件信息（带签名）
     * @param exportReqVO 查询条件
     * @param response 响应体
     */
    void exportTrainCourseware(TrainUserBindExportReqVO exportReqVO, HttpServletResponse response);

    /**
     * 报表-获取培训课程数
     * @param userId 用户id
     * @return 统计结果
     */
    TrainCourseCountVO getCourseCount(Long userId);

    /**
     * 报表-获取培训类型课程数
     * @param userId 用户id
     * @return 统计结果
     */
    TrainTypeCountVO getTrainTypeCount(Long userId, Integer countType);

    /**
     * 报表-获取培训课完成情况数
     * @param userId 用户id
     * @param countType 统计类型, 0 累计 1 本年
     * @return 统计结果
     */
    TrainFinishedCountVO getTrainFinishedCount(Long userId, Integer countType);

    /**
     * 推送培训用户绑定信息到摆渡中间表
     * @param id id
     * @param userId 用户id
     * @return 结果
     */
    Boolean pushToFerry(Long id, Long userId);

    /**
     * 批量更新培训用户完成完成情况
     */
    void batchTrainFinished();
}
