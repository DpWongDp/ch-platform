package com.sn.platform.module.emergency.service.proposaluser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserPageReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 应急预案关联人员 Service 接口
 *
 * @author 广西文船
 */
public interface ProposalUserService {

    /**
     * 创建应急预案关联人员
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProposalUser(@Valid ProposalUserCreateReqVO createReqVO);

    /**
     * 更新应急预案关联人员
     *
     * @param updateReqVO 更新信息
     */
    void updateProposalUser(@Valid ProposalUserUpdateReqVO updateReqVO);

    /**
     * 删除应急预案关联人员
     *
     * @param id 编号
     */
    void deleteProposalUser(Long id);

    /**
     * 获得应急预案关联人员
     *
     * @param id 编号
     * @return 应急预案关联人员
     */
    ProposalUserDO getProposalUser(Long id);

    /**
     * 获得应急预案关联人员列表
     *
     * @param ids 编号
     * @return 应急预案关联人员列表
     */
    List<ProposalUserDO> getProposalUserList(Collection<Long> ids);

    /**
     * 获得应急预案关联人员分页
     *
     * @param pageReqVO 分页查询
     * @return 应急预案关联人员分页
     */
    PageResult<ProposalUserDO> getProposalUserPage(ProposalUserPageReqVO pageReqVO);

    /**
     * 获得应急预案关联人员列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 应急预案关联人员列表
     */
    List<ProposalUserDO> getProposalUserList(ProposalUserExportReqVO exportReqVO);

}
