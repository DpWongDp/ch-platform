package com.sn.platform.module.emergency.dal.mysql.teamuser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急队伍关联人员 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TeamUserMapper extends BaseMapperX<TeamUserDO> {

    default PageResult<TeamUserDO> selectPage(TeamUserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TeamUserDO>()
                .eqIfPresent(TeamUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TeamUserDO::getUserTel, reqVO.getUserTel())
                .betweenIfPresent(TeamUserDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TeamUserDO::getEmergencyTeamId, reqVO.getEmergencyTeamId())
                .orderByDesc(TeamUserDO::getId));
    }

    default List<TeamUserDO> selectList(TeamUserExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TeamUserDO>()
                .eqIfPresent(TeamUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(TeamUserDO::getUserTel, reqVO.getUserTel())
                .betweenIfPresent(TeamUserDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(TeamUserDO::getEmergencyTeamId, reqVO.getEmergencyTeamId())
                .orderByDesc(TeamUserDO::getId));
    }

}
