package com.sn.platform.module.linkage.service.scene.triggers;

import com.sn.platform.module.linkage.service.scene.SceneProviders;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/15
 */
@Getter
@Setter
public class Trigger implements Serializable {
    @Serial
    private static final long serialVersionUID = 4035436119349513857L;

    @Schema(description = "触发方式")
    @NotNull(message = "触发方式不能为空")
    private String type;

    @Schema(description = "防抖配置")
    private String shakeLimit;

    @Schema(description = "[type]为[device]时不能为空")
    private DeviceTrigger device;

    @Schema(description = "[type]为[timer]时不能为空")
    private TimerTrigger timer;

    @Schema(description = "[type]不为[device,timer,collector]时不能为控")
    private Map<String, Object> configuration;

    public String getTypeName(){
        return provider().getName();
    }

    public SceneTriggerProvider.TriggerConfig triggerConfig() {
        switch (type) {
            case DeviceTriggerProvider.PROVIDER:
                return device;
            case TimerTriggerProvider.PROVIDER:
                return timer;
            default:
                SceneTriggerProvider.TriggerConfig config = provider().newConfig();
                if (configuration != null) {
                    config.with(configuration);
                }
                return config;
        }
    }

    private SceneTriggerProvider<SceneTriggerProvider.TriggerConfig> provider() {
        return SceneProviders.getTriggerProviderNow(type);
    }

    public void validate() {
        Assert.notNull(type, "error.scene_rule_trigger_cannot_be_null");
        triggerConfig().validate();
    }

    public static Trigger device(DeviceTrigger device) {
        Trigger trigger = new Trigger();
        trigger.setType(DeviceTriggerProvider.PROVIDER);
        trigger.setDevice(device);
        return trigger;
    }

    public static Trigger manual() {
        Trigger trigger = new Trigger();
        trigger.setType(ManualTriggerProvider.PROVIDER);
        return trigger;
    }

}
