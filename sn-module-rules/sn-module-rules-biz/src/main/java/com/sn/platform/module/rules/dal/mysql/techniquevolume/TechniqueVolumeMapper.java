package com.sn.platform.module.rules.dal.mysql.techniquevolume;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺物量 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueVolumeMapper extends BaseMapperX<TechniqueVolumeDO> {

    default PageResult<TechniqueVolumeDO> selectPage(TechniqueVolumePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TechniqueVolumeDO>()
                .eqIfPresent(TechniqueVolumeDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueVolumeDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueVolumeDO::getVolume, reqVO.getVolume())
                .eqIfPresent(TechniqueVolumeDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(TechniqueVolumeDO::getVolumeType, reqVO.getVolumeType())
                .eqIfPresent(TechniqueVolumeDO::getFeedbackVolumeTypeValue, reqVO.getFeedbackVolumeTypeValue())
                .eqIfPresent(TechniqueVolumeDO::getLeftVolumeTypeValue, reqVO.getLeftVolumeTypeValue())
                .eqIfPresent(TechniqueVolumeDO::getPlanVolumeTypeValue, reqVO.getPlanVolumeTypeValue())
                .orderByDesc(TechniqueVolumeDO::getId));
    }

    default List<TechniqueVolumeDO> selectList(TechniqueVolumeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TechniqueVolumeDO>()
                .eqIfPresent(TechniqueVolumeDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueVolumeDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueVolumeDO::getVolume, reqVO.getVolume())
                .eqIfPresent(TechniqueVolumeDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(TechniqueVolumeDO::getVolumeType, reqVO.getVolumeType())
                .eqIfPresent(TechniqueVolumeDO::getFeedbackVolumeTypeValue, reqVO.getFeedbackVolumeTypeValue())
                .eqIfPresent(TechniqueVolumeDO::getLeftVolumeTypeValue, reqVO.getLeftVolumeTypeValue())
                .eqIfPresent(TechniqueVolumeDO::getPlanVolumeTypeValue, reqVO.getPlanVolumeTypeValue())
                .orderByDesc(TechniqueVolumeDO::getId));
    }

}
