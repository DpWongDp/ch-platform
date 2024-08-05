package com.sn.platform.module.emergency.service.teamuser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserPageReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserUpdateReqVO;
import com.sn.platform.module.emergency.convert.teamuser.TeamUserConvert;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import com.sn.platform.module.emergency.dal.mysql.teamuser.TeamUserMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.TEAM_USER_NOT_EXISTS;

/**
 * 应急队伍关联人员 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TeamUserServiceImpl implements TeamUserService {

    @Resource
    private TeamUserMapper teamUserMapper;

    @Override
    public Long createTeamUser(TeamUserCreateReqVO createReqVO) {
        // 插入
        TeamUserDO teamUser = TeamUserConvert.INSTANCE.convert(createReqVO);
        teamUserMapper.insert(teamUser);
        // 返回
        return teamUser.getId();
    }

    @Override
    public void updateTeamUser(TeamUserUpdateReqVO updateReqVO) {
        // 校验存在
        validateTeamUserExists(updateReqVO.getId());
        // 更新
        TeamUserDO updateObj = TeamUserConvert.INSTANCE.convert(updateReqVO);
        teamUserMapper.updateById(updateObj);
    }

    @Override
    public void deleteTeamUser(Long id) {
        // 校验存在
        validateTeamUserExists(id);
        // 删除
        teamUserMapper.deleteById(id);
    }

    private void validateTeamUserExists(Long id) {
        if (teamUserMapper.selectById(id) == null) {
            throw exception(TEAM_USER_NOT_EXISTS);
        }
    }

    @Override
    public TeamUserDO getTeamUser(Long id) {
        return teamUserMapper.selectById(id);
    }

    @Override
    public List<TeamUserDO> getTeamUserList(Collection<Long> ids) {
        return teamUserMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TeamUserDO> getTeamUserPage(TeamUserPageReqVO pageReqVO) {
        return teamUserMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TeamUserDO> getTeamUserList(TeamUserExportReqVO exportReqVO) {
        return teamUserMapper.selectList(exportReqVO);
    }

}
