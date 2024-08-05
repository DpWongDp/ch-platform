package com.sn.platform.module.knowl.service.trainpapers;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersPageReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Set;

/**
 * 培训试卷 Service 接口
 *
 * @author 广西文船
 */
public interface TrainPapersService {

    /**
     * 创建培训试卷
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTrainPapers(@Valid TrainPapersCreateReqVO createReqVO);

    /**
     * 更新培训试卷
     *
     * @param updateReqVO 更新信息
     */
    void updateTrainPapers(@Valid TrainPapersUpdateReqVO updateReqVO);

    /**
     * 删除培训试卷
     *
     * @param id 编号
     */
    void deleteTrainPapers(Long id);

    /**
    * 批量删除培训试卷
    * @param ids ids
    */
    void deleteBatchTrainPapers(Set<Long> ids);

    /**
     * 获得培训试卷
     *
     * @param id 编号
     * @return 培训试卷
     */
    TrainPapersDO getTrainPapers(Long id);

    /**
     * 获得培训试卷列表
     *
     * @param reqVO 查询参数
     * @return 培训试卷列表
     */
    List<TrainPapersDO> getTrainPapersList(TrainPapersPageReqVO reqVO);

    /**
     * 获得培训试卷分页
     *
     * @param pageReqVO 分页查询
     * @return 培训试卷分页
     */
    PageResult<TrainPapersDO> getTrainPapersPage(TrainPapersPageReqVO pageReqVO);

    /**
     * 获得培训试卷列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 培训试卷列表
     */
    List<TrainPapersDO> getTrainPapersList(TrainPapersExportReqVO exportReqVO);

    /**
     * 同步所有试卷到摆渡中间表
     */
    void syncPapersToFerry();

    /**
     * 同步所有摆渡中间表数据到试卷
     */
    void syncFerryToPapers();
}
