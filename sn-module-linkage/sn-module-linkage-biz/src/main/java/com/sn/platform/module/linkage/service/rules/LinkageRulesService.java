package com.sn.platform.module.linkage.service.rules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesRespVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesSaveReqVO;
import jakarta.validation.Valid;

/**
 * 规则 Service 接口
 *
 * @author ZHH
 */
public interface LinkageRulesService {

    /**
     * 创建规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLinkageRules(@Valid LinkageRulesSaveReqVO createReqVO);

    /**
     * 更新规则
     *
     * @param updateReqVO 更新信息
     */
    void updateLinkageRules(@Valid LinkageRulesSaveReqVO updateReqVO);

    /**
     * 删除规则
     *
     * @param id 编号
     */
    void deleteLinkageRules(Long id);

    /**
     * 获得规则
     *
     * @param id 编号
     * @return 规则
     */
    LinkageRulesRespVO getLinkageRules(Long id);

    /**
     * 获得规则分页
     *
     * @param pageReqVO 分页查询
     * @return 规则分页
     */
    PageResult<LinkageRulesRespVO> getLinkageRulesPage(LinkageRulesPageReqVO pageReqVO);

    void actionForRules(Long id, Boolean action);
}