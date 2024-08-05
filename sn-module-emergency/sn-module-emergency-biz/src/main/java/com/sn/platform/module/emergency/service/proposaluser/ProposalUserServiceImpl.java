package com.sn.platform.module.emergency.service.proposaluser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserExportReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserPageReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserUpdateReqVO;
import com.sn.platform.module.emergency.convert.proposaluser.ProposalUserConvert;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import com.sn.platform.module.emergency.dal.mysql.proposaluser.ProposalUserMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.PROPOSAL_USER_NOT_EXISTS;

/**
 * 应急预案关联人员 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ProposalUserServiceImpl implements ProposalUserService {

    @Resource
    private ProposalUserMapper proposalUserMapper;

    @Override
    public Long createProposalUser(ProposalUserCreateReqVO createReqVO) {
        // 插入
        ProposalUserDO proposalUser = ProposalUserConvert.INSTANCE.convert(createReqVO);
        proposalUserMapper.insert(proposalUser);
        // 返回
        return proposalUser.getId();
    }

    @Override
    public void updateProposalUser(ProposalUserUpdateReqVO updateReqVO) {
        // 校验存在
        validateProposalUserExists(updateReqVO.getId());
        // 更新
        ProposalUserDO updateObj = ProposalUserConvert.INSTANCE.convert(updateReqVO);
        proposalUserMapper.updateById(updateObj);
    }

    @Override
    public void deleteProposalUser(Long id) {
        // 校验存在
        validateProposalUserExists(id);
        // 删除
        proposalUserMapper.deleteById(id);
    }

    private void validateProposalUserExists(Long id) {
        if (proposalUserMapper.selectById(id) == null) {
            throw exception(PROPOSAL_USER_NOT_EXISTS);
        }
    }

    @Override
    public ProposalUserDO getProposalUser(Long id) {
        return proposalUserMapper.selectById(id);
    }

    @Override
    public List<ProposalUserDO> getProposalUserList(Collection<Long> ids) {
        return proposalUserMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProposalUserDO> getProposalUserPage(ProposalUserPageReqVO pageReqVO) {
        return proposalUserMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProposalUserDO> getProposalUserList(ProposalUserExportReqVO exportReqVO) {
        return proposalUserMapper.selectList(exportReqVO);
    }

}
