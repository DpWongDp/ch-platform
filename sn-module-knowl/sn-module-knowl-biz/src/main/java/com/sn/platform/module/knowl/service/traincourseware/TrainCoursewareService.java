package com.sn.platform.module.knowl.service.traincourseware;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareExportReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewarePageReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 培训课件 Service 接口
 *
 * @author 广西文船
 */
public interface TrainCoursewareService {

    /**
     * 创建培训课件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainCourseware(@Valid TrainCoursewareCreateReqVO createReqVO);

    /**
     * 更新培训课件
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainCourseware(@Valid TrainCoursewareUpdateReqVO updateReqVO);

    /**
     * 删除培训课件
     *
     * @param id 编号
     */
    void deleteTrainCourseware(Long id);

    /**
    * 批量删除培训课件
    * @param ids ids
    */
    void deleteBatchTrainCourseware(Set<Long> ids);

    /**
     * 获得培训课件
     *
     * @param id 编号
     * @return 培训课件
     */
    TrainCoursewareDO getTrainCourseware(Long id);

    /**
     * 获得培训课件列表
     *
     * @param ids 编号
     * @return 培训课件列表
     */
    List<TrainCoursewareDO> getTrainCoursewareList(Collection<Long> ids);

    /**
     * 获得培训课件分页
     *
     * @param pageReqVO 分页查询
     * @return 培训课件分页
     */
    PageResult<TrainCoursewareDO> getTrainCoursewarePage(TrainCoursewarePageReqVO pageReqVO);

    /**
     * 获得培训课件列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训课件列表
     */
    List<TrainCoursewareDO> getTrainCoursewareList(TrainCoursewareExportReqVO exportReqVO);

    /**
     * 同步所有培训课件到摆渡中间表数据
     */
    void syncCoursewareToFerry();

    /**
     * 同步所有摆渡中间表数据到考核计划
     */
    void syncFerryToCourseware();

}
