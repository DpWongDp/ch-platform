package com.sn.platform.module.rule.service.scenetrigger;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerPageReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 场景触发器 Service 接口
 *
 * @author 超级管理员
 */
public interface SceneTriggerService extends IService<SceneTriggerDO> {

    /**
     * 创建场景触发器
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createSceneTrigger(@Valid SceneTriggerSaveReqVO createReqVO);

    /**
     * 更新场景触发器
     *
     * @param updateReqVO 更新信息
     */
    void updateSceneTrigger(@Valid SceneTriggerSaveReqVO updateReqVO);

    /**
     * 删除场景触发器
     *
     * @param id 编号
     */
    void deleteSceneTrigger(String id);

    /**
     * 获得场景触发器
     *
     * @param id 编号
     * @return 场景触发器
     */
    SceneTriggerDO getSceneTrigger(String id);

    /**
    * 获得所有场景触发器列表
    *
    * @param pageReqVO 查询参数
    * @return 所有场景触发器列表
    */
    List<SceneTriggerDO> getAllSceneTriggerList(SceneTriggerPageReqVO pageReqVO);

    /**
     * 获得场景触发器分页
     *
     * @param pageReqVO 分页查询
     * @return 场景触发器分页
     */
    PageResult<SceneTriggerDO> getSceneTriggerPage(SceneTriggerPageReqVO pageReqVO);

    /**
     * 通过场景获得场景触发器
     *
     * @param sceneId 场景编号
     * @return 场景触发器
     */
    SceneTriggerDO getSceneTriggerBySceneId(String sceneId);

    /**
     * 通过场景 id 删除触发器
     * @param sceneId sceneId
     */
    void deleteSceneTriggerBySceneId(String sceneId);
}