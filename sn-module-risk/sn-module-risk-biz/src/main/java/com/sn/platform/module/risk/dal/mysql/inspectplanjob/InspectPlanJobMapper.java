package com.sn.platform.module.risk.dal.mysql.inspectplanjob;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 检查计划定时任务 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanJobMapper extends BaseMapperX<InspectPlanJobDO> {

    default PageResult<InspectPlanJobDO> selectPage(InspectPlanJobPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectPlanJobDO>()
                .eqIfPresent(InspectPlanJobDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(InspectPlanJobDO::getConf, reqVO.getConf())
                .betweenIfPresent(InspectPlanJobDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectPlanJobDO::getState, reqVO.getState())
                .orderByDesc(InspectPlanJobDO::getId));
    }

    default List<InspectPlanJobDO> selectList(InspectPlanJobExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectPlanJobDO>()
                .eqIfPresent(InspectPlanJobDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(InspectPlanJobDO::getConf, reqVO.getConf())
                .betweenIfPresent(InspectPlanJobDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectPlanJobDO::getState, reqVO.getState())
                .orderByDesc(InspectPlanJobDO::getId));
    }

}
