package com.sn.platform.module.risk.dal.mysql.inspectrecord;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface InspectRecordMapper extends BaseMapperX<InspectRecordDO> {

    default PageResult<InspectRecordDO> selectPage(InspectRecordPageReqVO reqVO) {
        LambdaQueryWrapperX<InspectRecordDO> queryWrapper = new LambdaQueryWrapperX<InspectRecordDO>()
                .likeIfPresent(InspectRecordDO::getInspectName, reqVO.getInspectName())
                .eqIfPresent(InspectRecordDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(InspectRecordDO::getCheckTypeId, reqVO.getCheckTypeId())
                .likeIfPresent(InspectRecordDO::getCheckTypeName, reqVO.getCheckTypeName())
                .likeIfPresent(InspectRecordDO::getInitiatorName, reqVO.getInitiatorName())
                .eqIfPresent(InspectRecordDO::getInitiatorDeptId, reqVO.getInitiatorDeptId())
                .likeIfPresent(InspectRecordDO::getInitiatorDeptName, reqVO.getInitiatorDeptName())
                .likeIfPresent(InspectRecordDO::getLeaderName, reqVO.getLeaderName())
                .likeIfPresent(InspectRecordDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectRecordDO::getAssemblingPlace, reqVO.getAssemblingPlace())
                .eqIfPresent(InspectRecordDO::getInspectState, reqVO.getInspectState())
                .eqIfPresent(InspectRecordDO::getResult, reqVO.getResult())
                .likeIfPresent(InspectRecordDO::getAcceptorName, reqVO.getAcceptorName())
                .eqIfPresent(InspectRecordDO::getAssessmentId, reqVO.getAssessmentId())
                .likeIfPresent(InspectRecordDO::getAssessmentName, reqVO.getAssessmentName())
                .eqIfPresent(InspectRecordDO::getAssessmentPic, reqVO.getAssessmentPic())
                .betweenIfPresent(InspectRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectRecordDO::getReformResult, reqVO.getReformResult())
                .eqIfPresent(InspectRecordDO::getAcceptorResult, reqVO.getAcceptorResult())
                .eqIfPresent(InspectRecordDO::getReviewReformResult, reqVO.getReviewReformResult())
                .likeIfPresent(InspectRecordDO::getReviewAcceptorName, reqVO.getReviewAcceptorName())
                .eqIfPresent(InspectRecordDO::getReviewAcceptorResult, reqVO.getReviewAcceptorResult())
                .betweenIfPresent(InspectRecordDO::getInspectDate, reqVO.getInspectDate())
                .eqIfPresent(InspectRecordDO::getState, reqVO.getState())
                .eqIfPresent(InspectRecordDO::getInspectDeptId, reqVO.getInspectDeptId())
                .eqIfPresent(InspectRecordDO::getInspectDeptName, reqVO.getInspectDeptName())
                .eqIfPresent(InspectRecordDO::getId, reqVO.getId())
                .eqIfPresent(InspectRecordDO::getAcceptorId, reqVO.getAcceptorId())
                .eqIfPresent(InspectRecordDO::getReviewAcceptorId, reqVO.getReviewAcceptorId());
        if (reqVO.getShowAll()){
            //true:发起人;组长;检查人员只要有一个匹配就行 应用于【我的检查记录】
            queryWrapper
                    .eq(ObjectUtil.isNotEmpty(reqVO.getInitiatorId()), InspectRecordDO::getInitiatorId, reqVO.getInitiatorId())
                    .or()
                    .eq(ObjectUtil.isNotEmpty(reqVO.getLeaderId()), InspectRecordDO::getLeaderId, reqVO.getLeaderId())
                    .or()
                    .inSql(StrUtil.isNotBlank(reqVO.getInspectorId()), InspectRecordDO::getInspectorId, reqVO.getInspectorId())
                    .or()
                    .eq(ObjectUtil.isNotEmpty(reqVO.getCreator()), InspectRecordDO::getCreator, reqVO.getCreator());
        }else{
            //false：根据传入参数进行校验查询(发起人;组长;检查人员)，允许多匹配  应用于【检查记录查询】及【安全检查记录】
            queryWrapper
                    .eqIfPresent(InspectRecordDO::getInitiatorId,reqVO.getInitiatorId())
                    .eqIfPresent(InspectRecordDO::getLeaderId,reqVO.getLeaderId())
                    .eqIfPresent(InspectRecordDO::getInspectorId,reqVO.getInspectorId());
        }
        queryWrapper.orderByDesc(InspectRecordDO::getId);
        return selectPage(reqVO,queryWrapper);
    }

    default List<InspectRecordDO> selectList(InspectRecordExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectRecordDO>()
                .likeIfPresent(InspectRecordDO::getInspectName, reqVO.getInspectName())
                .eqIfPresent(InspectRecordDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(InspectRecordDO::getCheckTypeId, reqVO.getCheckTypeId())
                .likeIfPresent(InspectRecordDO::getCheckTypeName, reqVO.getCheckTypeName())
                .likeIfPresent(InspectRecordDO::getInitiatorName, reqVO.getInitiatorName())
                .eqIfPresent(InspectRecordDO::getInitiatorDeptId, reqVO.getInitiatorDeptId())
                .likeIfPresent(InspectRecordDO::getInitiatorDeptName, reqVO.getInitiatorDeptName())
                .likeIfPresent(InspectRecordDO::getLeaderName, reqVO.getLeaderName())
                .likeIfPresent(InspectRecordDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectRecordDO::getAssemblingPlace, reqVO.getAssemblingPlace())
                .eqIfPresent(InspectRecordDO::getInspectState, reqVO.getInspectState())
                .eqIfPresent(InspectRecordDO::getResult, reqVO.getResult())
                .likeIfPresent(InspectRecordDO::getAcceptorName, reqVO.getAcceptorName())
                .eqIfPresent(InspectRecordDO::getAssessmentId, reqVO.getAssessmentId())
                .likeIfPresent(InspectRecordDO::getAssessmentName, reqVO.getAssessmentName())
                .eqIfPresent(InspectRecordDO::getAssessmentPic, reqVO.getAssessmentPic())
                .betweenIfPresent(InspectRecordDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectRecordDO::getReformResult, reqVO.getReformResult())
                .eqIfPresent(InspectRecordDO::getAcceptorResult, reqVO.getAcceptorResult())
                .eqIfPresent(InspectRecordDO::getReviewReformResult, reqVO.getReviewReformResult())
                .likeIfPresent(InspectRecordDO::getReviewAcceptorName, reqVO.getReviewAcceptorName())
                .eqIfPresent(InspectRecordDO::getReviewAcceptorResult, reqVO.getReviewAcceptorResult())
                .betweenIfPresent(InspectRecordDO::getInspectDate, reqVO.getInspectDate())
                .eqIfPresent(InspectRecordDO::getInspectDeptId, reqVO.getInspectDeptId())
                .eqIfPresent(InspectRecordDO::getInspectDeptName, reqVO.getInspectDeptName())
                .eqIfPresent(InspectRecordDO::getState, reqVO.getState())
                // 发起人/组长/检查人员/创建人
                .and(Optional.ofNullable(reqVO.getShowAll()).orElse(false), wrapper -> wrapper
                        .eq(ObjectUtil.isNotEmpty(reqVO.getInitiatorId()), InspectRecordDO::getInitiatorId, reqVO.getInitiatorId())
                        .or()
                        .eq(ObjectUtil.isNotEmpty(reqVO.getLeaderId()), InspectRecordDO::getLeaderId, reqVO.getLeaderId())
                        .or()
                        .inSql(ObjectUtil.isNotEmpty(reqVO.getInspectorId()), InspectRecordDO::getInspectorId, reqVO.getInspectorId())
                        .or()
                        .eq(ObjectUtil.isNotEmpty(reqVO.getCreator()), InspectRecordDO::getCreator, reqVO.getCreator())
                )
                .orderByDesc(InspectRecordDO::getId));
    }

}