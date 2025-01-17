package com.sn.platform.module.rule.service.scene;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rule.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 场景信息 Service 接口
 *
 * @author 超级管理员
 */
public interface SceneService extends IService<SceneDO> {

    /**
     * 创建场景信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createScene(@Valid SceneSaveReqVO createReqVO);

    /**
     * 更新场景信息
     *
     * @param updateReqVO 更新信息
     */
    void updateScene(@Valid SceneSaveReqVO updateReqVO);

    /**
     * 删除场景信息
     *
     * @param id 编号
     */
    void deleteScene(String id);

    /**
     * 获得场景信息
     *
     * @param id 编号
     * @return 场景信息
     */
    SceneDO getScene(String id);

    /**
    * 获得所有场景信息列表
    *
    * @param pageReqVO 查询参数
    * @return 所有场景信息列表
    */
    List<SceneDO> getAllSceneList(ScenePageReqVO pageReqVO);

    /**
     * 获得场景信息分页
     *
     * @param pageReqVO 分页查询
     * @return 场景信息分页
     */
    PageResult<SceneDO> getScenePage(ScenePageReqVO pageReqVO);

}