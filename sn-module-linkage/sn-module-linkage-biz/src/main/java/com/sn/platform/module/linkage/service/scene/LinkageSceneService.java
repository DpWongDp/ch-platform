package com.sn.platform.module.linkage.service.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageScenePageReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneRespVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneSaveReqVO;
import jakarta.validation.Valid;

/**
 * 场景 Service 接口
 *
 * @author ZHH
 */
public interface LinkageSceneService {

    /**
     * 创建场景
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLinkageScene(@Valid LinkageSceneSaveReqVO createReqVO);

    /**
     * 更新场景
     *
     * @param updateReqVO 更新信息
     */
    void updateLinkageScene(@Valid LinkageSceneSaveReqVO updateReqVO);

    /**
     * 删除场景
     *
     * @param id 编号
     */
    void deleteLinkageScene(Long id);

    /**
     * 获得场景
     *
     * @param id 编号
     * @return 场景
     */
    LinkageSceneRespVO getLinkageScene(Long id);

    /**
     * 获得场景分页
     *
     * @param pageReqVO 分页查询
     * @return 场景分页
     */
    PageResult<LinkageSceneRespVO> getLinkageScenePage(LinkageScenePageReqVO pageReqVO);

    void actionForRules(Long id, Boolean action);
}