package com.sn.platform.module.emergency.service.team;

import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamExportReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamPageReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamUpdateReqVO;
import com.sn.platform.module.emergency.convert.team.TeamConvert;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import com.sn.platform.module.emergency.dal.mysql.team.TeamMapper;
import com.sn.platform.module.emergency.dal.mysql.teamuser.TeamUserMapper;
import com.sn.platform.module.emergency.utils.RpcUtils;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.TEAM_NOT_EXISTS;

/**
 * 应急队伍 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TeamServiceImpl implements TeamService {

    @Resource
    private TeamMapper teamMapper;
    @Resource
    private TeamUserMapper teamUserMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private FileApi fileApi;
    @Resource
    private RpcUtils rpcUtils;

    @Override
    public Long createTeam(TeamCreateReqVO createReqVO) {
        // 插入
        TeamDO team = TeamConvert.INSTANCE.convert(createReqVO);
        teamMapper.insert(team);
        //查询最新一条记录
        LambdaQueryWrapper<TeamDO> lqw=Wrappers.lambdaQuery();
        lqw.orderByDesc(true, TeamDO::getId);
        lqw.last("limit 1");
        TeamDO teamDO=teamMapper.selectOne(lqw);
        List<TeamUserDO> teamUserDOList= createReqVO.getTeamPropleList();
         teamUserDOList.stream().forEach(e->{
             e.setEmergencyTeamId(teamDO.getId());
         });
        teamUserMapper.saveOrUpdateBatch(teamUserDOList);
        // 返回
        return team.getId();
    }

    @Override
    public void updateTeam(TeamUpdateReqVO updateReqVO) {
        // 校验存在
        validateTeamExists(updateReqVO.getId());
        // 更新
        TeamDO updateObj = TeamConvert.INSTANCE.convert(updateReqVO);
          LambdaQueryWrapper<TeamUserDO> lqw=Wrappers.lambdaQuery();
          lqw.eq(true,TeamUserDO::getEmergencyTeamId,updateReqVO.getId());
          teamUserMapper.delete(lqw);
        List<TeamUserDO> teamUserDOList= updateReqVO.getTeamPropleList();
        if (teamUserDOList!=null){
            teamUserDOList.stream().forEach(e->{
                e.setEmergencyTeamId(updateReqVO.getId());
            });
            teamUserMapper.saveOrUpdateBatch(teamUserDOList);
        }

        teamMapper.updateById(updateObj);
    }

    @Override
    public void deleteTeam(Long id) {
        // 校验存在
        validateTeamExists(id);
        // 删除
        teamMapper.deleteById(id);
        //删除关联队员
        LambdaQueryWrapper<TeamUserDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,TeamUserDO::getEmergencyTeamId,id);
        teamUserMapper.delete(lqw);
    }

    @Override
    public void deleteTeamByBatchIds(String ids) {
        try {
            if (StringUtils.isNotEmpty(ids)) {
                String[] idArray = ids.split(",");
                for (String id : idArray) {
                    this.deleteTeam(Long.valueOf(id));
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void validateTeamExists(Long id) {
        if (teamMapper.selectById(id) == null) {
            throw exception(TEAM_NOT_EXISTS);
        }
    }

    @Override
    public TeamDO getTeam(Long id) {
       TeamDO teamDO=teamMapper.selectById(id);
       if (teamDO!=null){
           LambdaQueryWrapper<TeamUserDO> lqw=Wrappers.lambdaQuery();
           lqw.eq(true,TeamUserDO::getEmergencyTeamId,id);
           List<TeamUserDO> list=teamUserMapper.selectList(lqw);
           if (list.size()>0){
               list.stream().forEach(e->{
                   AdminUserRespDTO adminUserRespDTO=adminUserApi.getUser(Long.valueOf(e.getUserId())).getData();
                   e.setUserName(adminUserRespDTO!=null?adminUserRespDTO.getNickname():null);
               });
               teamDO.setTeamPropleList(list);
           }
           teamDO.setFileResultList(fileApi.getFileData(teamDO.getFileUrl()).getData());
       }

        return teamDO;
    }

    @Override
    public List<TeamDO> getTeamList(Collection<Long> ids) {
        return teamMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TeamDO> getTeamPage(TeamPageReqVO pageReqVO) {
        PageResult<TeamDO> list=teamMapper.selectPage(pageReqVO);
        list.setList(rpcUtils.teamRefactorList(list.getList()));
        return list;
    }

    @Override
    public List<TeamDO> getTeamList(TeamExportReqVO exportReqVO) {
        return teamMapper.selectList(exportReqVO);
    }

}
