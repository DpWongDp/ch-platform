package com.sn.platform.module.rule.dal.domain.scene.trigger;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class Trigger implements Serializable {
    @Serial
    private static final long serialVersionUID = -3875854946608871724L;

    private String type;

    private DeviceTrigger device;

    private TimerTrigger timer;

}
