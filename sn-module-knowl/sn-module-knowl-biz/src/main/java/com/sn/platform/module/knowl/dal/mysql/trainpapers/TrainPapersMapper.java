package com.sn.platform.module.knowl.dal.mysql.trainpapers;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.trainpapers.TrainPapersDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 培训试卷 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TrainPapersMapper extends BaseMapperX<TrainPapersDO> {

    default PageResult<TrainPapersDO> selectPage(TrainPapersPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrainPapersDO>()
                .likeIfPresent(TrainPapersDO::getName, reqVO.getName())
                .eqIfPresent(TrainPapersDO::getType, reqVO.getType())
                .eqIfPresent(TrainPapersDO::getTotal, reqVO.getTotal())
                .eqIfPresent(TrainPapersDO::getState, reqVO.getState())
                .eqIfPresent(TrainPapersDO::getPassTotal, reqVO.getPassTotal())
                .eqIfPresent(TrainPapersDO::getContent, reqVO.getContent())
                .betweenIfPresent(TrainPapersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainPapersDO::getId));
    }

    default List<TrainPapersDO> selectList(TrainPapersExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TrainPapersDO>()
                .likeIfPresent(TrainPapersDO::getName, reqVO.getName())
                .eqIfPresent(TrainPapersDO::getType, reqVO.getType())
                .eqIfPresent(TrainPapersDO::getTotal, reqVO.getTotal())
                .eqIfPresent(TrainPapersDO::getState, reqVO.getState())
                .eqIfPresent(TrainPapersDO::getPassTotal, reqVO.getPassTotal())
                .eqIfPresent(TrainPapersDO::getContent, reqVO.getContent())
                .betweenIfPresent(TrainPapersDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainPapersDO::getId));
    }

}
