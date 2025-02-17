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
            log.info("[TaskInitializer] 加载定时场景数量: [{}]", CollectionUtil.size(resultList));
            resultList.stream()
                    .map(sd -> SchedulingCreateEvent.of(sd.getId(), sd.getTenantId()))
                    .forEach(event -> eventPublisher.publishEvent(event));
        } catch (Exception e) {
            log.error("[TaskInitializer] 加载定时场景: [{}]", e.getMessage(), e);
        } finally {
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(oldTenantId);
        }
    }
}
