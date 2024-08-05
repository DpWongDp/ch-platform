package com.sn.platform.module.security.dal.mysql.faceinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoExportReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoPageReqVO;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 人脸信息 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface FaceInfoMapper extends BaseMapperX<FaceInfoDO> {

    default PageResult<FaceInfoDO> selectPage(FaceInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FaceInfoDO>()
                .likeIfPresent(FaceInfoDO::getName, reqVO.getName())
                .eqIfPresent(FaceInfoDO::getTaskType, reqVO.getTaskType())
                .eqIfPresent(FaceInfoDO::getPersonnelId, reqVO.getPersonnelId())
                .eqIfPresent(FaceInfoDO::getSimilarity, reqVO.getSimilarity())
                .eqIfPresent(FaceInfoDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(FaceInfoDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(FaceInfoDO::getListId, reqVO.getListId())
                .betweenIfPresent(FaceInfoDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FaceInfoDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(FaceInfoDO::getGroupType, reqVO.getGroupType())
                .betweenIfPresent(FaceInfoDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(FaceInfoDO::getEndTime, reqVO.getEndTime())
                .orderByDesc(FaceInfoDO::getId));
    }

    default List<FaceInfoDO> selectList(FaceInfoExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FaceInfoDO>()
                .likeIfPresent(FaceInfoDO::getName, reqVO.getName())
                .eqIfPresent(FaceInfoDO::getTaskType, reqVO.getTaskType())
                .eqIfPresent(FaceInfoDO::getPersonnelId, reqVO.getPersonnelId())
                .eqIfPresent(FaceInfoDO::getSimilarity, reqVO.getSimilarity())
                .eqIfPresent(FaceInfoDO::getAlarmLevel, reqVO.getAlarmLevel())
                .eqIfPresent(FaceInfoDO::getAlarmType, reqVO.getAlarmType())
                .eqIfPresent(FaceInfoDO::getListId, reqVO.getListId())
                .betweenIfPresent(FaceInfoDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(FaceInfoDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(FaceInfoDO::getGroupType, reqVO.getGroupType())
                .betweenIfPresent(FaceInfoDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(FaceInfoDO::getEndTime, reqVO.getEndTime())
                .orderByDesc(FaceInfoDO::getId));
    }
    int deleteByPrimaryKey(String id);

    int insert(FaceInfoDO record);

    int insertSelective(FaceInfoDO record);

    FaceInfoDO selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FaceInfoDO record);

    int updateByPrimaryKey(FaceInfoDO record);

    /**
     * 通过 faceListId 删除人脸布控信息
     * @param faceListId
     */
    boolean deleteByListId(String listId);
}
