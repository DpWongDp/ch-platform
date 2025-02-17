package com.sn.platform.module.rule.service.scene;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.rule.controller.admin.scene.vo.ScenePageReqVO;
import com.sn.platform.module.rule.controller.admin.scene.vo.SceneSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.mysql.scene.SceneMapper;
import com.sn.platform.module.rule.events.event.SchedulingCreateEvent;
import com.sn.platform.module.rule.events.event.SchedulingDeleteEvent;
import com.sn.platform.module.rule.job.DynamicTaskManager;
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
@Transactional(rollbackFor = Exception.class)
public class SceneServiceImpl extends ServiceImpl<SceneMapper, SceneDO> implements SceneService {

    @Resource
    private SceneMapper sceneMapper;
    @Resource
    private DynamicTaskManager dynamicTaskManager;
    @Resource
    private SceneTriggerService triggerService;
    @Resource
    private SceneActionService actionService;

    @Override
    public String createScene(SceneSaveReqVO createReqVO) {
        // 插入
        SceneDO scene = BeanUtils.toBean(createReqVO, SceneDO.class);
        sceneMapper.insert(scene);

        if (scene.getEnabled() == 1) {
            // 创建定时任务
            dynamicTaskManager.submit(SchedulingCreateEvent.of(scene.getId(), TenantContextHolder.getTenantId()));
        } else if (scene.getEnabled() == 0) {
            // 删除定时任务
            dynamicTaskManager.submit(SchedulingDeleteEvent.of(scene.getId(), TenantContextHolder.getTenantId()));
        }

        // 返回
        return scene.getId();
    }

    @Override
    public void updateScene(SceneSaveReqVO updateReqVO) {
        // 校验存在
        validateSceneExists(updateReqVO.getId());
        // 更新
        SceneDO updateObj = BeanUtils.toBean(updateReqVO, SceneDO.class);
        sceneMapper.updateById(updateObj);

        if (updateObj.getEnabled() == 1) {
            // 创建定时任务
            dynamicTaskManager.submit(SchedulingCreateEvent.of(updateObj.getId(), TenantContextHolder.getTenantId()));
        } else if (updateObj.getEnabled() == 0) {
            // 删除定时任务
            dynamicTaskManager.submit(SchedulingDeleteEvent.of(updateObj.getId(), TenantContextHolder.getTenantId()));
        }
    }

    @Override
    public void deleteScene(String id) {
        // 校验存在
        SceneDO sceneDO = validateSceneExists(id);
        // 删除
        sceneMapper.deleteById(id);
        // 删除触发器
        triggerService.deleteSceneTriggerBySceneId(id);
        // 删除执行动作
        actionService.deleteSceneActionBySceneId(id);
        // 删除定时任务
        dynamicTaskManager.submit(SchedulingDeleteEvent.of(sceneDO.getId(), TenantContextHolder.getTenantId()));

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