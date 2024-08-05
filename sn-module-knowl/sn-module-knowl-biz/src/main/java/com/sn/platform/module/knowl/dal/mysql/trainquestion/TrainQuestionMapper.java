package com.sn.platform.module.knowl.dal.mysql.trainquestion;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionExportReqVO;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.TrainQuestionPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainquestion.TrainQuestionDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 培训题库 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TrainQuestionMapper extends BaseMapperX<TrainQuestionDO> {

    default PageResult<TrainQuestionDO> selectPage(TrainQuestionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrainQuestionDO>()
                .likeIfPresent(TrainQuestionDO::getName, reqVO.getName())
                .eqIfPresent(TrainQuestionDO::getType, reqVO.getType())
                .eqIfPresent(TrainQuestionDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(TrainQuestionDO::getParses, reqVO.getParses())
                .eqIfPresent(TrainQuestionDO::getContent, reqVO.getContent())
                .eqIfPresent(TrainQuestionDO::getCorrectAnswer, reqVO.getCorrectAnswer())
                .betweenIfPresent(TrainQuestionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainQuestionDO::getId));
    }

    default List<TrainQuestionDO> selectList(TrainQuestionExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TrainQuestionDO>()
                .likeIfPresent(TrainQuestionDO::getName, reqVO.getName())
                .eqIfPresent(TrainQuestionDO::getType, reqVO.getType())
                .eqIfPresent(TrainQuestionDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(TrainQuestionDO::getParses, reqVO.getParses())
                .eqIfPresent(TrainQuestionDO::getContent, reqVO.getContent())
                .eqIfPresent(TrainQuestionDO::getCorrectAnswer, reqVO.getCorrectAnswer())
                .betweenIfPresent(TrainQuestionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainQuestionDO::getId));
    }

}
