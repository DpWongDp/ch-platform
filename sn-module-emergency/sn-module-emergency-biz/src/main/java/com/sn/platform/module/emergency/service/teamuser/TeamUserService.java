package com.sn.platform.module.emergency.service.teamuser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserPageReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 应急队伍关联人员 Service 接口
 *
 * @author 广西文船
 */
public interface TeamUserService {

    /**
     * 创建应急队伍关联人员
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTeamUser(@Valid TeamUserCreateReqVO createReqVO);

    /**
     * 更新应急队伍关联人员
     *
     * @param updateReqVO 更新信息
     */
    void updateTeamUser(@Valid TeamUserUpdateReqVO updateReqVO);

    /**
     * 删除应急队伍关联人员
     *
     * @param id 编号
     */
    void deleteTeamUser(Long id);

    /**
     * 获得应急队伍关联人员
     *
     * @param id 编号
     * @return 应急队伍关联人员
     */
    TeamUserDO getTeamUser(Long id);

    /**
     * 获得应急队伍关联人员列表
     *
     * @param ids 编号
     * @return 应急队伍关联人员列表
     */
    List<TeamUserDO> getTeamUserList(Collection<Long> ids);

    /**
     * 获得应急队伍关联人员分页
     *
     * @param pageReqVO 分页查询
     * @return 应急队伍关联人员分页
     */
    PageResult<TeamUserDO> getTeamUserPage(TeamUserPageReqVO pageReqVO);

    /**
     * 获得应急队伍关联人员列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急队伍关联人员列表
     */
    List<TeamUserDO> getTeamUserList(TeamUserExportReqVO exportReqVO);

}
