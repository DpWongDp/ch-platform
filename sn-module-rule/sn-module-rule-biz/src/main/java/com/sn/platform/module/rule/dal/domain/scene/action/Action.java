package com.sn.platform.module.rule.dal.domain.scene.action;

import com.sn.platform.module.rule.scene.actions.AlarmActionProvider;
import com.sn.platform.module.rule.scene.actions.DeviceActionProvider;
import com.sn.platform.module.rule.scene.actions.NotifyActionProvider;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class Action implements Serializable {
    @Serial
    private static final long serialVersionUID = -1844322529368521487L;

    @Schema(description = "执行器类型")
    @NotNull
    private String executor;

    private Integer parallel;

    private AlarmAction alarm;

    private DeviceAction device;

    private NotifyAction notify;

    @Schema(description = "其他执行器配置")
    private Map<String, Object> configuration;

    @Schema(description = "拓展信息")
    private Map<String, Object> options;

    /**
     * 执行器
     */
    public interface Executor {
        String notify = NotifyActionProvider.PROVIDER;
        String device = DeviceActionProvider.PROVIDER;
        String alarm = AlarmActionProvider.PROVIDER;
    }
}
