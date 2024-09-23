package com.sn.platform.module.risk.dal.mysql.inspectplan;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全检查计划 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanMapper extends BaseMapperX<InspectPlanDO> {
    
    default PageResult<InspectPlanDO> selectPage(InspectPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectPlanDO>()
                .likeIfPresent(InspectPlanDO::getName, reqVO.getName())
                .eqIfPresent(InspectPlanDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(InspectPlanDO::getCheckTypeId, reqVO.getCheckTypeId())
                .likeIfPresent(InspectPlanDO::getCheckTypeName, reqVO.getCheckTypeName())
                .likeIfPresent(InspectPlanDO::getInitiatorName, reqVO.getInitiatorName())
                .eqIfPresent(InspectPlanDO::getInitiatorDeptId, reqVO.getInitiatorDeptId())
                .likeIfPresent(InspectPlanDO::getInitiatorDeptName, reqVO.getInitiatorDeptName())
                .eqIfPresent(InspectPlanDO::getLeaderId, reqVO.getLeaderId())
                .likeIfPresent(InspectPlanDO::getLeaderName, reqVO.getLeaderName())
                .eqIfPresent(InspectPlanDO::getInspectorId, reqVO.getInspectorId())
                .likeIfPresent(InspectPlanDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectPlanDO::getPeriodType,reqVO.getPeriodType())
                .eqIfPresent(InspectPlanDO::getCorn, reqVO.getCorn())
                .eqIfPresent(InspectPlanDO::getInspectDeptId, reqVO.getInspectDeptId())
                .likeIfPresent(InspectPlanDO::getInspectDeptName, reqVO.getInspectDeptName())
                .eqIfPresent(InspectPlanDO::getAssemblingPlace, reqVO.getAssemblingPlace())
                .eqIfPresent(InspectPlanDO::getEnabled, reqVO.getEnabled())
                .eqIfPresent(InspectPlanDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(InspectPlanDO::getCreateTime, reqVO.getCreateTime())
                // 发起人 和 创建人都可以查看
                .and(
                        ObjectUtil.isNotEmpty(reqVO.getCreator()) || ObjectUtil.isNotEmpty(reqVO.getInitiatorId()),
                        wrapper -> wrapper
                                .eq(ObjectUtil.isNotEmpty(reqVO.getInitiatorId()), InspectPlanDO::getInitiatorId, reqVO.getInitiatorId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getCreator()), InspectPlanDO::getCreator, reqVO.getCreator())
                )
                .orderByDesc(InspectPlanDO::getId));
    }
    
    default List<InspectPlanDO> selectList(InspectPlanExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectPlanDO>()
                .likeIfPresent(InspectPlanDO::getName, reqVO.getName())
                .eqIfPresent(InspectPlanDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(InspectPlanDO::getCheckTypeId, reqVO.getCheckTypeId())
                .likeIfPresent(InspectPlanDO::getCheckTypeName, reqVO.getCheckTypeName())
                .likeIfPresent(InspectPlanDO::getInitiatorName, reqVO.getInitiatorName())
                .eqIfPresent(InspectPlanDO::getInitiatorDeptId, reqVO.getInitiatorDeptId())
                .likeIfPresent(InspectPlanDO::getInitiatorDeptName, reqVO.getInitiatorDeptName())
                .eqIfPresent(InspectPlanDO::getLeaderId, reqVO.getLeaderId())
                .likeIfPresent(InspectPlanDO::getLeaderName, reqVO.getLeaderName())
                .eqIfPresent(InspectPlanDO::getInspectorId, reqVO.getInspectorId())
                .likeIfPresent(InspectPlanDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectPlanDO::getCorn, reqVO.getCorn())
                .eqIfPresent(InspectPlanDO::getInspectDeptId, reqVO.getInspectDeptId())
                .likeIfPresent(InspectPlanDO::getInspectDeptName, reqVO.getInspectDeptName())
                .eqIfPresent(InspectPlanDO::getAssemblingPlace, reqVO.getAssemblingPlace())
                .eqIfPresent(InspectPlanDO::getEnabled, reqVO.getEnabled())
                .eqIfPresent(InspectPlanDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(InspectPlanDO::getCreateTime, reqVO.getCreateTime())
                // 发起人 和 创建人都可以查看
                .and(
                        ObjectUtil.isNotEmpty(reqVO.getCreator()) || ObjectUtil.isNotEmpty(reqVO.getInitiatorId()),
                        wrapper -> wrapper
                                .eq(ObjectUtil.isNotEmpty(reqVO.getInitiatorId()), InspectPlanDO::getInitiatorId, reqVO.getInitiatorId())
                                .or()
                                .eq(ObjectUtil.isNotEmpty(reqVO.getCreator()), InspectPlanDO::getCreator, reqVO.getCreator())
                )
                .orderByDesc(InspectPlanDO::getId));
    }
    
}
