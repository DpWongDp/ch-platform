package com.sn.platform.module.knowl.dal.mysql.traininfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCountVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

/**
 * 培训计划 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TrainInfoMapper extends BaseMapperX<TrainInfoDO> {

    /**
     * 获取分页列表统计数
     * @param pageVO 分页参数
     * @return 结果
     */
    TrainInfoCountVO getTrainInfoCount(@Param("vo") TrainInfoPageReqVO pageVO);

    /**
     * 获取培训统计数
     * @param trainState 培训状态 1 已完成 2 未完成
     * @param times 时间
     * @return 统计结果
     */
    Long getTrainCount(@Param("trainState") Integer trainState,@Param("times") LocalDateTime[] times);

    default PageResult<TrainInfoDO> selectPage(TrainInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrainInfoDO>()
                .likeIfPresent(TrainInfoDO::getName, reqVO.getName())
                .eqIfPresent(TrainInfoDO::getType, reqVO.getType())
                .eqIfPresent(TrainInfoDO::getLevel, reqVO.getLevel())
                .eqIfPresent(TrainInfoDO::getDeptId, reqVO.getDeptId())
                .betweenIfPresent(TrainInfoDO::getLearnTime, reqVO.getLearnTime())
                .eqIfPresent(TrainInfoDO::getIntroduce, reqVO.getIntroduce())
                .eqIfPresent(TrainInfoDO::getTrainForm, reqVO.getTrainForm())
                .eqIfPresent(TrainInfoDO::getTrainAddr, reqVO.getTrainAddr())
                .eqIfPresent(TrainInfoDO::getExamine, reqVO.getExamine())
                .eqIfPresent(TrainInfoDO::getExamineInfoId, reqVO.getExamineInfoId())
                .eqIfPresent(TrainInfoDO::getPublishState, reqVO.getPublishState())
                .eqIfPresent(TrainInfoDO::getTrainState, reqVO.getTrainState())
                .orderByDesc(TrainInfoDO::getId));
    }
}
