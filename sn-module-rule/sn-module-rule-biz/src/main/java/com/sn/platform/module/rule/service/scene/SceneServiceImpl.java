package com.sn.platform.module.rule.service.scene;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.rule.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.mysql.scene.SceneMapper;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import com.sn.platform.module.rule.service.scenetrigger.SceneTriggerService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.SCENE_NOT_EXISTS;

/**
 * 场景信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class SceneServiceImpl extends ServiceImpl<SceneMapper, SceneDO> implements SceneService {

    @Resource
    private SceneMapper sceneMapper;
    @Resource
    private SceneTriggerService triggerService;
    @Resource
    private SceneActionService actionService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public String createScene(SceneSaveReqVO createReqVO) {
        // 插入
        SceneDO scene = BeanUtils.toBean(createReqVO, SceneDO.class);
        sceneMapper.insert(scene);
        String sceneId = scene.getId();

        // trigger
        SceneTriggerSaveReqVO triggerVO = createReqVO.getTriggerVO();
        triggerVO.setSceneId(sceneId);
        String triggerId = triggerService.createSceneTrigger(triggerVO);

        // action
        SceneActionSaveReqVO actionVO = createReqVO.getActionVO();
        actionVO.setSceneId(sceneId);
        actionVO.setTriggerId(triggerId);
        String actionId = actionService.createSceneAction(actionVO);

        // 返回
        return sceneId;
    }

    @Override
    public void updateScene(SceneSaveReqVO updateReqVO) {
        // 校验存在
        validateSceneExists(updateReqVO.getId());
        // 更新
        SceneDO updateObj = BeanUtils.toBean(updateReqVO, SceneDO.class);
        sceneMapper.updateById(updateObj);
    }

    @Override
    public void deleteScene(String id) {
        // 校验存在
        validateSceneExists(id);
        // 删除
        sceneMapper.deleteById(id);
    }

    private SceneDO validateSceneExists(String id) {
        var entity = sceneMapper.selectById(id);
        if (entity == null) {
            throw exception(SCENE_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public SceneDO getScene(String id) {
        return sceneMapper.selectById(id);
    }

    @Override
    public PageResult<SceneDO> getScenePage(ScenePageReqVO pageReqVO) {
        return sceneMapper.selectPage(pageReqVO);
    }

    @Override
    public List<SceneDO> getAllSceneList(ScenePageReqVO pageReqVO) {
        return sceneMapper.selectAllList(pageReqVO);
    }

}