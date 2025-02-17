package com.sn.platform.module.rule.events;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.rule.config.TimerActionRunner;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TimerTriggerBO;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.enums.SceneTypeEnum;
import com.sn.platform.module.rule.events.event.SchedulingCreateEvent;
import com.sn.platform.module.rule.events.event.SchedulingDeleteEvent;
import com.sn.platform.module.rule.job.DynamicTaskManager;
import com.sn.platform.module.rule.service.scene.SceneService;
import com.sn.platform.module.rule.service.sceneaction.SceneActionService;
import com.sn.platform.module.rule.service.scenetrigger.SceneTriggerService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

/**
 * @author laona
 * @since 2025/2/13
 */
@Slf4j
@Component
public class SchedulingEventHandler {

    @Resource
    private DynamicTaskManager taskManager;
    @Resource
    private SceneService sceneService;
    @Resource
    private SceneTriggerService triggerService;
    @Resource
    private SceneActionService actionService;
    @Resource
    private DeviceApi deviceApi;

    @EventListener
    public void addTask(SchedulingCreateEvent createEvent) {
        log.debug("SchedulingCreateEvent, taskId: {}", createEvent.getTaskId());
        if (StrUtil.isBlank(createEvent.getTaskId()) || ObjectUtil.isNull(createEvent.getTenantId())) {
            log.error("SchedulingCreateEvent, taskId or tenantId is empty: {}", JSONUtil.toJsonStr(createEvent));
            return;
        }
        // 忽略租户
        TenantContextHolder.setIgnore(true);
        Long oldTenantId = TenantContextHolder.getTenantId();
        try {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(createEvent.getTenantId());
            SceneDO sceneDO = sceneService.getById(createEvent.getTaskId());
            if (ObjectUtil.isNull(sceneDO)) {
                log.info("SchedulingCreateEvent, taskId: {}", createEvent.getTaskId());
                return;
            }
            // 获取触发器
            List<SceneTriggerDO> triggerDOList = triggerService.list(
                    Wrappers.<SceneTriggerDO>lambdaQuery()
                            .eq(SceneTriggerDO::getSceneId, createEvent.getTaskId())
                            .eq(SceneTriggerDO::getType, SceneTypeEnum.timer.getId())
                            .eq(SceneTriggerDO::getDeleted, 0)
            );
            if (CollUtil.isEmpty(triggerDOList)) {
                log.debug("[TaskInitializer] 场景:[{}, id=[{}]没有适配的触发器", sceneDO.getName(), sceneDO.getId());
                return;
            }
            log.debug("[TaskInitializer] 场景:[{}, id=[{}]]有[{}]个触发器",
                    sceneDO.getName(), sceneDO.getId(), CollectionUtil.size(triggerDOList));
            triggerDOList.stream()
                    .filter(Objects::nonNull)
                    .forEach(triggerDO -> {
                        // TriggerBO timerBO = BeanUtil.copyProperties(triggerDO, TriggerBO.class, "timer");
                        JSONObject timerJsonObj = JSONUtil.parseObj(triggerDO.getTimer());
                        TimerTriggerBO timerTriggerBO = BeanUtil.toBean(timerJsonObj, TimerTriggerBO.class);
                        // timerBO.setTimer(timerTriggerBO);
                        new TimerActionRunner(sceneDO, triggerDO, actionService, deviceApi, taskManager, timerTriggerBO.getCronExpression()).run();
                    });
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(oldTenantId);
        }
    }


    @EventListener
    public void removeTask(SchedulingDeleteEvent deleteEvent) {
        log.debug("SchedulingDeleteEvent, taskId: {}", deleteEvent.getTaskId());
        taskManager.removeTask(deleteEvent.getTaskId());
    }

}
