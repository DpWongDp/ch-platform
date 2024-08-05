package com.sn.platform.module.knowl.dal.mysql.traincourseware;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewareExportReqVO;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.TrainCoursewarePageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 培训课件 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TrainCoursewareMapper extends BaseMapperX<TrainCoursewareDO> {

    default PageResult<TrainCoursewareDO> selectPage(TrainCoursewarePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TrainCoursewareDO>()
                .likeIfPresent(TrainCoursewareDO::getName, reqVO.getName())
                .eqIfPresent(TrainCoursewareDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(TrainCoursewareDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainCoursewareDO::getId));
    }

    default List<TrainCoursewareDO> selectList(TrainCoursewareExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TrainCoursewareDO>()
                .likeIfPresent(TrainCoursewareDO::getName, reqVO.getName())
                .eqIfPresent(TrainCoursewareDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(TrainCoursewareDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TrainCoursewareDO::getId));
    }

}
