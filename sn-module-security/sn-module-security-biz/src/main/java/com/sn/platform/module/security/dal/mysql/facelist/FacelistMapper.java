package com.sn.platform.module.security.dal.mysql.facelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistExportReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistPageReqVO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 人脸列 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface FacelistMapper extends BaseMapperX<FacelistDO> {

    default PageResult<FacelistDO> selectPage(FacelistPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FacelistDO>()
                .likeIfPresent(FacelistDO::getName, reqVO.getName())
                .eqIfPresent(FacelistDO::getTaskType, reqVO.getTaskType())
                .eqIfPresent(FacelistDO::getGroupType, reqVO.getGroupType())
                .eqIfPresent(FacelistDO::getSimilarity, reqVO.getSimilarity())
                .eqIfPresent(FacelistDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(FacelistDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(FacelistDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(FacelistDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FacelistDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(FacelistDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(FacelistDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(FacelistDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(FacelistDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(FacelistDO::getIndexCode, reqVO.getIndexCode())
                .eqIfPresent(FacelistDO::getJobNo, reqVO.getJobNo())
                .eqIfPresent(FacelistDO::getDeployDeviceRelations, reqVO.getDeployDeviceRelations())
                .orderByDesc(FacelistDO::getId));
    }

    default List<FacelistDO> selectList(FacelistExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FacelistDO>()
                .likeIfPresent(FacelistDO::getName, reqVO.getName())
                .eqIfPresent(FacelistDO::getTaskType, reqVO.getTaskType())
                .eqIfPresent(FacelistDO::getGroupType, reqVO.getGroupType())
                .eqIfPresent(FacelistDO::getSimilarity, reqVO.getSimilarity())
                .eqIfPresent(FacelistDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(FacelistDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(FacelistDO::getCreator, reqVO.getCreateBy())
                .betweenIfPresent(FacelistDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FacelistDO::getUpdater, reqVO.getUpdateBy())
                .eqIfPresent(FacelistDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(FacelistDO::getGroupId, reqVO.getGroupId())
                .betweenIfPresent(FacelistDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(FacelistDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(FacelistDO::getIndexCode, reqVO.getIndexCode())
                .eqIfPresent(FacelistDO::getJobNo, reqVO.getJobNo())
                .eqIfPresent(FacelistDO::getDeployDeviceRelations, reqVO.getDeployDeviceRelations())
                .orderByDesc(FacelistDO::getId));
    }
}
