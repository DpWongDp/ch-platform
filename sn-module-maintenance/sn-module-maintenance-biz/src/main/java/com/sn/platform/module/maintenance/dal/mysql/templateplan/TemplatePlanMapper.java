package com.sn.platform.module.maintenance.dal.mysql.templateplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 保养计划 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplatePlanMapper extends BaseMapperX<TemplatePlanDO> {

    default PageResult<TemplatePlanDO> selectPage(TemplatePlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplatePlanDO>()
                .likeIfPresent(TemplatePlanDO::getMaintenanceName, reqVO.getMaintenanceName())
                .likeIfPresent(TemplatePlanDO::getPlanUserName, reqVO.getPlanUserName())
                .eqIfPresent(TemplatePlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(TemplatePlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(TemplatePlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .betweenIfPresent(TemplatePlanDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(TemplatePlanDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(TemplatePlanDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(TemplatePlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TemplatePlanDO::getPlanUserId, reqVO.getPlanUserId())
                .eqIfPresent(TemplatePlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(TemplatePlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplatePlanDO::getId));
    }

    default List<TemplatePlanDO> selectList(TemplatePlanExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplatePlanDO>()
                .likeIfPresent(TemplatePlanDO::getMaintenanceName, reqVO.getMaintenanceName())
                .likeIfPresent(TemplatePlanDO::getPlanUserName, reqVO.getPlanUserName())
                .eqIfPresent(TemplatePlanDO::getCronString, reqVO.getCronString())
                .betweenIfPresent(TemplatePlanDO::getPeriodStartTime, reqVO.getPeriodStartTime())
                .betweenIfPresent(TemplatePlanDO::getPeriodEndTime, reqVO.getPeriodEndTime())
                .betweenIfPresent(TemplatePlanDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(TemplatePlanDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(TemplatePlanDO::getMaintenanceCycle, reqVO.getMaintenanceCycle())
                .eqIfPresent(TemplatePlanDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TemplatePlanDO::getPlanUserId, reqVO.getPlanUserId())
                .eqIfPresent(TemplatePlanDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(TemplatePlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplatePlanDO::getId));
    }

}
