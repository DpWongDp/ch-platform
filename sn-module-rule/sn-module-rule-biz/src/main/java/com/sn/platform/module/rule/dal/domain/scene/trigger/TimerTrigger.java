package com.sn.platform.module.rule.dal.domain.scene.trigger;

import com.sn.platform.module.rule.scene.TriggerProvider;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TimerTrigger extends TimerSpec implements TriggerProvider.TriggerConfig, Serializable {
    @Serial
    private static final long serialVersionUID = 510484252170292700L;
}
