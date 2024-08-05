package com.sn.platform.module.risk.dal.mysql.inspectplanbind;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全检查计划&检查项目关系 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanBindMapper extends BaseMapperX<InspectPlanBindDO>, BaseMapper<InspectPlanBindDO> {

    default PageResult<InspectPlanBindDO> selectPage(InspectPlanBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectPlanBindDO>()
                .eqIfPresent(InspectPlanBindDO::getPlanId, reqVO.getPlanId())
                .likeIfPresent(InspectPlanBindDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(InspectPlanBindDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(InspectPlanBindDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(InspectPlanBindDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .eqIfPresent(InspectPlanBindDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                // .eqIfPresent(InspectPlanBindDO::getStandard, reqVO.getStandard())
                // .eqIfPresent(InspectPlanBindDO::getInspectBasis, reqVO.getInspectBasis())
                // .eqIfPresent(InspectPlanBindDO::getInspectResult, reqVO.getInspectResult())
                // .eqIfPresent(InspectPlanBindDO::getDescription, reqVO.getDescription())
                // .eqIfPresent(InspectPlanBindDO::getBeforeReform, reqVO.getBeforeReform())
                .orderByDesc(InspectPlanBindDO::getId));
    }

    default List<InspectPlanBindDO> selectList(InspectPlanBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectPlanBindDO>()
                .eqIfPresent(InspectPlanBindDO::getPlanId, reqVO.getPlanId())
                .likeIfPresent(InspectPlanBindDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(InspectPlanBindDO::getProjectId, reqVO.getProjectId())
                .likeIfPresent(InspectPlanBindDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(InspectPlanBindDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .eqIfPresent(InspectPlanBindDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                // .eqIfPresent(InspectPlanBindDO::getStandard, reqVO.getStandard())
                // .eqIfPresent(InspectPlanBindDO::getInspectBasis, reqVO.getInspectBasis())
                // .eqIfPresent(InspectPlanBindDO::getInspectResult, reqVO.getInspectResult())
                // .eqIfPresent(InspectPlanBindDO::getDescription, reqVO.getDescription())
                // .eqIfPresent(InspectPlanBindDO::getBeforeReform, reqVO.getBeforeReform())
                .orderByDesc(InspectPlanBindDO::getId));
    }

}
