package com.sn.platform.module.emergency.service.team;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamExportReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamPageReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 应急队伍 Service 接口
 *
 * @author 广西文船
 */
public interface TeamService {

    /**
     * 创建应急队伍
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTeam(@Valid TeamCreateReqVO createReqVO);

    /**
     * 更新应急队伍
     *
     * @param updateReqVO 更新信息
     */
    void updateTeam(@Valid TeamUpdateReqVO updateReqVO);

    /**
     * 删除应急队伍
     *
     * @param id 编号
     */
    void deleteTeam(Long id);
    /**
     * 批量删除应急队伍
     *
     * @param id 编号
     */
    void deleteTeamByBatchIds(String id);

    /**
     * 获得应急队伍
     *
     * @param id 编号
     * @return 应急队伍
     */
    TeamDO getTeam(Long id);

    /**
     * 获得应急队伍列表
     *
     * @param ids 编号
     * @return 应急队伍列表
     */
    List<TeamDO> getTeamList(Collection<Long> ids);

    /**
     * 获得应急队伍分页
     *
     * @param pageReqVO 分页查询
     * @return 应急队伍分页
     */
    PageResult<TeamDO> getTeamPage(TeamPageReqVO pageReqVO);

    /**
     * 获得应急队伍列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急队伍列表
     */
    List<TeamDO> getTeamList(TeamExportReqVO exportReqVO);

}
