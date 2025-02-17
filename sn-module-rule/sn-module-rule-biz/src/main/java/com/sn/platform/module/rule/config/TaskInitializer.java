package com.sn.platform.module.rule.config;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.rule.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.rule.enums.SceneTypeEnum;
import com.sn.platform.module.rule.events.event.SchedulingCreateEvent;
import com.sn.platform.module.rule.service.scene.SceneService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author laona
 * @since 2025/2/11
 */
@Slf4j
@Component
@DependsOn("schedulingConfiguration")
public class TaskInitializer implements CommandLineRunner {

    @Resource
    private SceneService sceneService;
    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Override
    public void run(String... args) throws Exception {
        TenantContextHolder.setIgnore(true);
        Long oldTenantId = TenantContextHolder.getTenantId();
        try {
            List<SceneDO> resultList = sceneService.list(
                    Wrappers.<SceneDO>lambdaQuery()
                            .eq(SceneDO::getEnabled, 1)
                            .eq(SceneDO::getDeleted, 0)
                            .eq(SceneDO::getType, SceneTypeEnum.timer.getId())
            );
            // 没有数据不用处理
            if (CollUtil.isEmpty(resultList)) {
                return;
            }
            log.debug("[TaskInitializer] 加载定时场景数量: [{}]", CollectionUtil.size(resultList));
            resultList.stream()
                    .map(sd -> SchedulingCreateEvent.of(sd.getId(), sd.getTenantId()))
                    .forEach(event -> eventPublisher.publishEvent(event));
            /*// 加载所有符合规则的定时规则
            resultList.forEach(sceneDO -> {
                TenantContextHolder.setIgnore(false);
                TenantContextHolder.setTenantId(sceneDO.getTenantId());
                // 获取触发器
                List<SceneTriggerDO> triggerDOList = triggerService.list(
                        Wrappers.<SceneTriggerDO>lambdaQuery()
                                .eq(SceneTriggerDO::getSceneId, sceneDO.getId())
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
                            new TimerActionRunner(sceneDO, triggerDO, actionService, deviceApi,
                                    dynamicTaskManager, timerTriggerBO.getCronExpression());
                        });
            });*/
        } catch (Exception e) {
            log.error("[TaskInitializer] 加载定时场景: [{}]", e.getMessage(), e);
        } finally {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(oldTenantId);
        }
    }
}
