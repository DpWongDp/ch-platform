package com.sn.platform.module.risk.dal.mysql.gradedcontrol;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlExportReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.gradedcontrol.GradedControlDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险分级管控 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface GradedControlMapper extends BaseMapperX<GradedControlDO> {

    default PageResult<GradedControlDO> selectPage(GradedControlPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GradedControlDO>()
                .eqIfPresent(GradedControlDO::getRiskLevel, reqVO.getRiskLevel())
                .eqIfPresent(GradedControlDO::getRangeId, reqVO.getRangeId())
                .eqIfPresent(GradedControlDO::getRangeVersion, reqVO.getRangeVersion())
                .likeIfPresent(GradedControlDO::getRangeName, reqVO.getRangeName())
                .eqIfPresent(GradedControlDO::getRangeType, reqVO.getRangeType())
                .eqIfPresent(GradedControlDO::getObjectId, reqVO.getObjectId())
                .eqIfPresent(GradedControlDO::getObjectVersion, reqVO.getObjectVersion())
                .likeIfPresent(GradedControlDO::getObjectName, reqVO.getObjectName())
                .eqIfPresent(GradedControlDO::getRawData, reqVO.getRawData())
                .betweenIfPresent(GradedControlDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GradedControlDO::getId));
    }

    default List<GradedControlDO> selectList(GradedControlExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<GradedControlDO>()
                .eqIfPresent(GradedControlDO::getRiskLevel, reqVO.getRiskLevel())
                .eqIfPresent(GradedControlDO::getRangeId, reqVO.getRangeId())
                .eqIfPresent(GradedControlDO::getRangeVersion, reqVO.getRangeVersion())
                .likeIfPresent(GradedControlDO::getRangeName, reqVO.getRangeName())
                .eqIfPresent(GradedControlDO::getRangeType, reqVO.getRangeType())
                .eqIfPresent(GradedControlDO::getObjectId, reqVO.getObjectId())
                .eqIfPresent(GradedControlDO::getObjectVersion, reqVO.getObjectVersion())
                .likeIfPresent(GradedControlDO::getObjectName, reqVO.getObjectName())
                .eqIfPresent(GradedControlDO::getRawData, reqVO.getRawData())
                .betweenIfPresent(GradedControlDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GradedControlDO::getId));
    }

}
