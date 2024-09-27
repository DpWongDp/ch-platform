package com.sn.platform.module.linkage.service.rulesaction;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import com.sn.platform.module.linkage.dal.mysql.rulesaction.LinkageRulesActionMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.LINKAGE_RULES_ACTION_NOT_EXISTS;

/**
 * 设备联动动作执行 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class LinkageRulesActionServiceImpl implements LinkageRulesActionService {

    @Resource
    private LinkageRulesActionMapper linkageRulesActionMapper;

    @Override
    public Long createLinkageRulesAction(LinkageRulesActionSaveReqVO createReqVO) {
        // 插入
        LinkageRulesActionDO linkageRulesAction = BeanUtils.toBean(createReqVO, LinkageRulesActionDO.class);
        linkageRulesActionMapper.insert(linkageRulesAction);
        // 返回
        return linkageRulesAction.getId();
    }

    @Override
    public void updateLinkageRulesAction(LinkageRulesActionSaveReqVO updateReqVO) {
        // 校验存在
        validateLinkageRulesActionExists(updateReqVO.getId());
        // 更新
        LinkageRulesActionDO updateObj = BeanUtils.toBean(updateReqVO, LinkageRulesActionDO.class);
        linkageRulesActionMapper.updateById(updateObj);
    }

    @Override
    public void deleteLinkageRulesAction(Long id) {
        // 校验存在
        validateLinkageRulesActionExists(id);
        // 删除
        linkageRulesActionMapper.deleteById(id);
    }

    private void validateLinkageRulesActionExists(Long id) {
        if (linkageRulesActionMapper.selectById(id) == null) {
            throw exception(LINKAGE_RULES_ACTION_NOT_EXISTS);
        }
    }

    @Override
    public LinkageRulesActionDO getLinkageRulesAction(Long id) {
        return linkageRulesActionMapper.selectById(id);
    }

    @Override
    public PageResult<LinkageRulesActionDO> getLinkageRulesActionPage(LinkageRulesActionPageReqVO pageReqVO) {
        return linkageRulesActionMapper.selectPage(pageReqVO);
    }

}