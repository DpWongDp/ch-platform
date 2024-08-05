package com.sn.platform.module.knowl.service.traininfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.*;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 培训计划 Service 接口
 *
 * @author 广西文船
 */
public interface TrainInfoService {

    /**
     * 创建培训计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainInfo(@Valid TrainInfoCreateReqVO createReqVO);

    /**
     * 更新培训计划
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainInfo(@Valid TrainInfoUpdateReqVO updateReqVO);

    /**
     * 删除培训计划
     *
     * @param id 编号
     */
    void deleteTrainInfo(Long id);

    /**
    * 批量删除培训计划
    * @param ids ids
    */
    void deleteBatchTrainInfo(Set<Long> ids);

    /**
     * 获得培训计划
     *
     * @param id 编号
     * @return 培训计划
     */
    TrainInfoRespVO getTrainInfo(Long id);

    /**
     * 获得培训计划列表
     *
     * @param ids 编号
     * @return 培训计划列表
     */
    List<TrainInfoDO> getTrainInfoList(Collection<Long> ids);

    /**
     * 获得培训计划分页
     *
     * @param pageReqVO 分页查询
     * @return 培训计划分页
     */
    PageResult<TrainInfoRespVO> getTrainInfoPage(TrainInfoPageReqVO pageReqVO);

    /**
     * 获得培训计划统计数
     * @param pageVO 入参
     * @return 返回结果
     */
    TrainInfoCountVO getTrainInfoCount(TrainInfoPageReqVO pageVO);

    /**
     * 获得培训计划列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训计划列表
     */
    List<TrainInfoExcelVO> getTrainInfoList(TrainInfoExportReqVO exportReqVO);

    /**
     * 批量更新培训状态
     */
    void batchTrainState();

    /**
     * 同步所有培训计划到摆渡中间表数据
     */
    void syncTrainToFerry();

    /**
     * 同步所有摆渡中间表数据到培训计划
     */
    void syncFerryToTrain();

    /**
     * 同步培训用户信息
     */
    void syncTrainUser();

    /**
     * 下发培训课件和考核试卷
     * @param userId 当前需要下发人的Id
     * @return 下发结果
     */
    Boolean issueExamineAndTrain(Long userId);

}
