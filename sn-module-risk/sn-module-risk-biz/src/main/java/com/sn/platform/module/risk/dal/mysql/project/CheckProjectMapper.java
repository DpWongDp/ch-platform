package com.sn.platform.module.risk.dal.mysql.project;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectExportReqVO;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险-检查项目 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface CheckProjectMapper extends BaseMapperX<CheckProjectDO> {
    default PageResult<CheckProjectDO> selectPage(CheckProjectPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckProjectDO>()
                .likeIfPresent(CheckProjectDO::getName, reqVO.getName())
                .eqIfPresent(CheckProjectDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(CheckProjectDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(CheckProjectDO::getStandard, reqVO.getStandard())
                .eqIfPresent(CheckProjectDO::getInspectBasis, reqVO.getInspectBasis())
                .eqIfPresent(CheckProjectDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .eqIfPresent(CheckProjectDO::getJudgingReference, reqVO.getJudgingReference())
                .eqIfPresent(CheckProjectDO::getCheckbox1, reqVO.getCheckbox1())
                .eqIfPresent(CheckProjectDO::getCheckbox2, reqVO.getCheckbox2())
                .eqIfPresent(CheckProjectDO::getCheckbox3, reqVO.getCheckbox3())
                .betweenIfPresent(CheckProjectDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckProjectDO::getId));
    }

    default List<CheckProjectDO> selectList(CheckProjectExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CheckProjectDO>()
                                  .likeIfPresent(CheckProjectDO::getName, reqVO.getName())
                                  .eqIfPresent(CheckProjectDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                                  .likeIfPresent(CheckProjectDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                                  .eqIfPresent(CheckProjectDO::getStandard, reqVO.getStandard())
                                  .eqIfPresent(CheckProjectDO::getInspectBasis, reqVO.getInspectBasis())
                                  .eqIfPresent(CheckProjectDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                                  .eqIfPresent(CheckProjectDO::getJudgingReference, reqVO.getJudgingReference())
                                  .eqIfPresent(CheckProjectDO::getCheckbox1, reqVO.getCheckbox1())
                                  .eqIfPresent(CheckProjectDO::getCheckbox2, reqVO.getCheckbox2())
                                  .eqIfPresent(CheckProjectDO::getCheckbox3, reqVO.getCheckbox3())
                                  .betweenIfPresent(CheckProjectDO::getCreateTime, reqVO.getCreateTime())
                                  .orderByDesc(CheckProjectDO::getId));
    }

    default List<CheckProjectDO> selectList(CheckProjectPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CheckProjectDO>()
                .likeIfPresent(CheckProjectDO::getName, reqVO.getName())
                .eqIfPresent(CheckProjectDO::getVulnerabilityTypeId, reqVO.getVulnerabilityTypeId())
                .likeIfPresent(CheckProjectDO::getVulnerabilityTypeName, reqVO.getVulnerabilityTypeName())
                .eqIfPresent(CheckProjectDO::getStandard, reqVO.getStandard())
                .eqIfPresent(CheckProjectDO::getInspectBasis, reqVO.getInspectBasis())
                .eqIfPresent(CheckProjectDO::getVulnerabilityLevel, reqVO.getVulnerabilityLevel())
                .eqIfPresent(CheckProjectDO::getJudgingReference, reqVO.getJudgingReference())
                .eqIfPresent(CheckProjectDO::getCheckbox1, reqVO.getCheckbox1())
                .eqIfPresent(CheckProjectDO::getCheckbox2, reqVO.getCheckbox2())
                .eqIfPresent(CheckProjectDO::getCheckbox3, reqVO.getCheckbox3())
                .betweenIfPresent(CheckProjectDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckProjectDO::getId));
    }
}
