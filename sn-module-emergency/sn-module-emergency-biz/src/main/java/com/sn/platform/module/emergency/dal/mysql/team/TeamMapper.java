package com.sn.platform.module.emergency.dal.mysql.team;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamExportReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急队伍 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TeamMapper extends BaseMapperX<TeamDO> {

    default PageResult<TeamDO> selectPage(TeamPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TeamDO>()
                .eqIfPresent(TeamDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(TeamDO::getMajorPeopleTel, reqVO.getMajorPeopleTel())
                .eqIfPresent(TeamDO::getDeputyPeopleId, reqVO.getDeputyPeopleId())
                .eqIfPresent(TeamDO::getDeputyPeopleTel, reqVO.getDeputyPeopleTel())
                .eqIfPresent(TeamDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(TeamDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TeamDO::getTeamType, reqVO.getTeamType())
                .likeIfPresent(TeamDO::getTeamName, reqVO.getTeamName())
                .orderByDesc(TeamDO::getId));
    }

    default List<TeamDO> selectList(TeamExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TeamDO>()
                .eqIfPresent(TeamDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(TeamDO::getMajorPeopleTel, reqVO.getMajorPeopleTel())
                .eqIfPresent(TeamDO::getDeputyPeopleId, reqVO.getDeputyPeopleId())
                .eqIfPresent(TeamDO::getDeputyPeopleTel, reqVO.getDeputyPeopleTel())
                .eqIfPresent(TeamDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(TeamDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TeamDO::getTeamType, reqVO.getTeamType())
                .likeIfPresent(TeamDO::getTeamName, reqVO.getTeamName())
                .orderByDesc(TeamDO::getId));
    }

}
