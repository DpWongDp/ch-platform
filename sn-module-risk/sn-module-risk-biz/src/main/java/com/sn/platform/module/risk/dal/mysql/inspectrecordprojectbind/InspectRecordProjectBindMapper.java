package com.sn.platform.module.risk.dal.mysql.inspectrecordprojectbind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全检查记录关系 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InspectRecordProjectBindMapper extends BaseMapperX<InspectRecordProjectBindDO> {
    
    default PageResult<InspectRecordProjectBindDO> selectPage(InspectRecordProjectBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectRecordProjectBindDO>()
                .eqIfPresent(InspectRecordProjectBindDO::getPlanId, reqVO.getPlanId())
                .likeIfPresent(InspectRecordProjectBindDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(InspectRecordProjectBindDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(InspectRecordProjectBindDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectRecordId, reqVO.getInspectRecordId())
                .likeIfPresent(InspectRecordProjectBindDO::getInspectRecordName, reqVO.getInspectRecordName())
                .eqIfPresent(InspectRecordProjectBindDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .eqIfPresent(InspectRecordProjectBindDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(InspectRecordProjectBindDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(InspectRecordProjectBindDO::getStandard, reqVO.getStandard())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectBasis, reqVO.getInspectBasis())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectResult, reqVO.getInspectResult())
                .eqIfPresent(InspectRecordProjectBindDO::getDescription, reqVO.getDescription())
                .eqIfPresent(InspectRecordProjectBindDO::getBeforeReform, reqVO.getBeforeReform())
                .eqIfPresent(InspectRecordProjectBindDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(InspectRecordProjectBindDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(InspectRecordProjectBindDO::getReformId, reqVO.getReformId())
                .likeIfPresent(InspectRecordProjectBindDO::getReformName, reqVO.getReformName())
                .orderByDesc(InspectRecordProjectBindDO::getId));
    }
    
    default List<InspectRecordProjectBindDO> selectList(InspectRecordProjectBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectRecordProjectBindDO>()
                .eqIfPresent(InspectRecordProjectBindDO::getPlanId, reqVO.getPlanId())
                .likeIfPresent(InspectRecordProjectBindDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(InspectRecordProjectBindDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(InspectRecordProjectBindDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectRecordId, reqVO.getInspectRecordId())
                .likeIfPresent(InspectRecordProjectBindDO::getInspectRecordName, reqVO.getInspectRecordName())
                .eqIfPresent(InspectRecordProjectBindDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .eqIfPresent(InspectRecordProjectBindDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(InspectRecordProjectBindDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(InspectRecordProjectBindDO::getStandard, reqVO.getStandard())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectBasis, reqVO.getInspectBasis())
                .eqIfPresent(InspectRecordProjectBindDO::getInspectResult, reqVO.getInspectResult())
                .eqIfPresent(InspectRecordProjectBindDO::getDescription, reqVO.getDescription())
                .eqIfPresent(InspectRecordProjectBindDO::getBeforeReform, reqVO.getBeforeReform())
                .eqIfPresent(InspectRecordProjectBindDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(InspectRecordProjectBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InspectRecordProjectBindDO::getId));
    }
    
}
