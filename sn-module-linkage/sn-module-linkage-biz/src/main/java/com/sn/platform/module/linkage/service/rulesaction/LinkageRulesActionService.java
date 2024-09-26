package com.sn.platform.module.linkage.service.rulesaction;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import jakarta.validation.Valid;

/**
 * 设备联动动作执行 Service 接口
 *
 * @author ZHH
 */
public interface LinkageRulesActionService {

    /**
     * 创建设备联动动作执行
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLinkageRulesAction(@Valid LinkageRulesActionSaveReqVO createReqVO);

    /**
     * 更新设备联动动作执行
     *
     * @param updateReqVO 更新信息
     */
    void updateLinkageRulesAction(@Valid LinkageRulesActionSaveReqVO updateReqVO);

    /**
     * 删除设备联动动作执行
     *
     * @param id 编号
     */
    void deleteLinkageRulesAction(Long id);

    /**
     * 获得设备联动动作执行
     *
     * @param id 编号
     * @return 设备联动动作执行
     */
    LinkageRulesActionDO getLinkageRulesAction(Long id);

    /**
     * 获得设备联动动作执行分页
     *
     * @param pageReqVO 分页查询
     * @return 设备联动动作执行分页
     */
    PageResult<LinkageRulesActionDO> getLinkageRulesActionPage(LinkageRulesActionPageReqVO pageReqVO);

}