package com.sn.platform.module.risk.dal.mysql.assessments;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportExportReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险研判库报告 Mapper
 *
 * @author 生产安全
 */
@Mapper
public interface AssessmentsReportMapper extends BaseMapperX<AssessmentsReportDO> {

    default PageResult<AssessmentsReportDO> selectPage(AssessmentsReportPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AssessmentsReportDO>()
                .likeIfPresent(AssessmentsReportDO::getName, reqVO.getName())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityCount, reqVO.getVulnerabilityCount())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityState, reqVO.getVulnerabilityState())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityType, reqVO.getVulnerabilityType())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityTrend, reqVO.getVulnerabilityTrend())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityFrequent, reqVO.getVulnerabilityFrequent())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityTop, reqVO.getVulnerabilityTop())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityReformTop, reqVO.getVulnerabilityReformTop())
                .eqIfPresent(AssessmentsReportDO::getRiskInfoCount, reqVO.getRiskInfoCount())
                .eqIfPresent(AssessmentsReportDO::getRiskLevelCount, reqVO.getRiskLevelCount())
                .eqIfPresent(AssessmentsReportDO::getRiskFactorCount, reqVO.getRiskFactorCount())
                .eqIfPresent(AssessmentsReportDO::getRiskAccidentTypeCount, reqVO.getRiskAccidentTypeCount())
                .eqIfPresent(AssessmentsReportDO::getRiskOperationStationCount, reqVO.getRiskOperationStationCount())
                .betweenIfPresent(AssessmentsReportDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(AssessmentsReportDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(AssessmentsReportDO::getId));
    }

    default List<AssessmentsReportDO> selectList(AssessmentsReportExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AssessmentsReportDO>()
                .likeIfPresent(AssessmentsReportDO::getName, reqVO.getName())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityCount, reqVO.getVulnerabilityCount())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityState, reqVO.getVulnerabilityState())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityType, reqVO.getVulnerabilityType())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityTrend, reqVO.getVulnerabilityTrend())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityFrequent, reqVO.getVulnerabilityFrequent())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityTop, reqVO.getVulnerabilityTop())
                .eqIfPresent(AssessmentsReportDO::getVulnerabilityReformTop, reqVO.getVulnerabilityReformTop())
                .eqIfPresent(AssessmentsReportDO::getRiskInfoCount, reqVO.getRiskInfoCount())
                .eqIfPresent(AssessmentsReportDO::getRiskLevelCount, reqVO.getRiskLevelCount())
                .eqIfPresent(AssessmentsReportDO::getRiskFactorCount, reqVO.getRiskFactorCount())
                .eqIfPresent(AssessmentsReportDO::getRiskAccidentTypeCount, reqVO.getRiskAccidentTypeCount())
                .eqIfPresent(AssessmentsReportDO::getRiskOperationStationCount, reqVO.getRiskOperationStationCount())
                .betweenIfPresent(AssessmentsReportDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(AssessmentsReportDO::getUpdateTime, reqVO.getUpdateTime())
                .orderByDesc(AssessmentsReportDO::getId));
    }

}
