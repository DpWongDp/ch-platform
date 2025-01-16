package com.sn.platform.module.rule.scene.triggers;

import com.sn.platform.module.rule.dal.domain.scene.trigger.TimerTrigger;
import com.sn.platform.module.rule.scene.TriggerProvider;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Component
public class TimerTriggerProvider implements TriggerProvider<TimerTrigger> {
    public static final String PROVIDER = "timer";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public String getName() {
        return "手动触发";
    }

    @Override
    public TimerTrigger newConfig() {
        return new TimerTrigger();
    }

    @Override
    public void applyRuleNode(TimerTrigger config, Map<String, Object> model, Map<String, Object> sceneNode) {
        // RuleNodeModel timerNode = new RuleNodeModel();
        // timerNode.setId("scene:timer");
        // timerNode.setName("定时触发场景");
        // timerNode.setExecutor("timer");
        // //使用最小负载节点来执行定时
        // timerNode.setConfiguration(FastBeanCopier.copy(config, new HashMap<>()));
        // model.getNodes().add(timerNode);
        // //定时->场景
        // model.link(timerNode, sceneNode);
    }
}
