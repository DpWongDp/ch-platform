package com.sn.platform.module.risk.dal.mysql.inspectplantask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 检查计划任务 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanTaskMapper extends BaseMapperX<InspectPlanTaskDO> {

    default PageResult<InspectPlanTaskDO> selectPage(InspectPlanTaskPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectPlanTaskDO>()
                .betweenIfPresent(InspectPlanTaskDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectPlanTaskDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(InspectPlanTaskDO::getYearNum, reqVO.getYearNum())
                .eqIfPresent(InspectPlanTaskDO::getMonthNum, reqVO.getMonthNum())
                .eqIfPresent(InspectPlanTaskDO::getDayNum, reqVO.getDayNum())
                .eqIfPresent(InspectPlanTaskDO::getHourNum, reqVO.getHourNum())
                .eqIfPresent(InspectPlanTaskDO::getMinuteNum, reqVO.getMinuteNum())
                .eqIfPresent(InspectPlanTaskDO::getSecondNum, reqVO.getSecondNum())
                .eqIfPresent(InspectPlanTaskDO::getTimeNum, reqVO.getTimeNum())
                .eqIfPresent(InspectPlanTaskDO::getJobId, reqVO.getJobId())
                .eqIfPresent(InspectPlanTaskDO::getRecordId, reqVO.getRecordId())
                .eqIfPresent(InspectPlanTaskDO::getState, reqVO.getState())
                .orderByDesc(InspectPlanTaskDO::getId));
    }

    default List<InspectPlanTaskDO> selectList(InspectPlanTaskExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectPlanTaskDO>()
                .betweenIfPresent(InspectPlanTaskDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectPlanTaskDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(InspectPlanTaskDO::getYearNum, reqVO.getYearNum())
                .eqIfPresent(InspectPlanTaskDO::getMonthNum, reqVO.getMonthNum())
                .eqIfPresent(InspectPlanTaskDO::getDayNum, reqVO.getDayNum())
                .eqIfPresent(InspectPlanTaskDO::getHourNum, reqVO.getHourNum())
                .eqIfPresent(InspectPlanTaskDO::getMinuteNum, reqVO.getMinuteNum())
                .eqIfPresent(InspectPlanTaskDO::getSecondNum, reqVO.getSecondNum())
                .eqIfPresent(InspectPlanTaskDO::getTimeNum, reqVO.getTimeNum())
                .eqIfPresent(InspectPlanTaskDO::getJobId, reqVO.getJobId())
                .eqIfPresent(InspectPlanTaskDO::getRecordId, reqVO.getRecordId())
                .eqIfPresent(InspectPlanTaskDO::getState, reqVO.getState())
                .orderByDesc(InspectPlanTaskDO::getId));
    }

}
