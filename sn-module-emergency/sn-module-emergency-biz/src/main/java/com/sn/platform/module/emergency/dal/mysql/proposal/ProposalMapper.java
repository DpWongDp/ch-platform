package com.sn.platform.module.emergency.dal.mysql.proposal;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalExportReqVO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急预案管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ProposalMapper extends BaseMapperX<ProposalDO> {

    default PageResult<ProposalDO> selectPage(ProposalPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProposalDO>()
                .eqIfPresent(ProposalDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(ProposalDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(ProposalDO::getMajorPeopleTel, reqVO.getMajorPeopleTel())
                .eqIfPresent(ProposalDO::getMeasures, reqVO.getMeasures())
                .betweenIfPresent(ProposalDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProposalDO::getEmergencyProposalCode, reqVO.getEmergencyProposalCode())
                .likeIfPresent(ProposalDO::getEmergencyProposalName, reqVO.getEmergencyProposalName())
                .eqIfPresent(ProposalDO::getEmergencyProposalType, reqVO.getEmergencyProposalType())
                .eqIfPresent(ProposalDO::getAccidentType,reqVO.getAccidentType())
                .eqIfPresent(ProposalDO::getStatus, reqVO.getStatus())
                .orderByDesc(ProposalDO::getId));
    }

    default List<ProposalDO> selectList(ProposalExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProposalDO>()
                .eqIfPresent(ProposalDO::getId, reqVO.getId())
                .orderByDesc(ProposalDO::getId));
    }
}
