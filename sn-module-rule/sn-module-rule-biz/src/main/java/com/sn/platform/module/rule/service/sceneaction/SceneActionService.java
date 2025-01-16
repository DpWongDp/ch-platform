package com.sn.platform.module.rule.service.sceneaction;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionPageReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 场景执行器 Service 接口
 *
 * @author 超级管理员
 */
public interface SceneActionService extends IService<SceneActionDO> {

    /**
     * 创建场景执行器
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createSceneAction(@Valid SceneActionSaveReqVO createReqVO);

    /**
     * 更新场景执行器
     *
     * @param updateReqVO 更新信息
     */
    void updateSceneAction(@Valid SceneActionSaveReqVO updateReqVO);

    /**
     * 删除场景执行器
     *
     * @param id 编号
     */
    void deleteSceneAction(String id);

    /**
     * 获得场景执行器
     *
     * @param id 编号
     * @return 场景执行器
     */
    SceneActionDO getSceneAction(String id);

    /**
    * 获得所有场景执行器列表
    *
    * @param pageReqVO 查询参数
    * @return 所有场景执行器列表
    */
    List<SceneActionDO> getAllSceneActionList(SceneActionPageReqVO pageReqVO);

    /**
     * 获得场景执行器分页
     *
     * @param pageReqVO 分页查询
     * @return 场景执行器分页
     */
    PageResult<SceneActionDO> getSceneActionPage(SceneActionPageReqVO pageReqVO);

    SceneActionDO getSceneActionBySceneId(String sceneId);
}