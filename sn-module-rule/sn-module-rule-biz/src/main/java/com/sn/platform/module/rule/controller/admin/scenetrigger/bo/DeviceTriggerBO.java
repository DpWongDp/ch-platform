package com.sn.platform.module.rule.controller.admin.scenetrigger.bo;

import com.sn.platform.module.rule.dal.domain.scene.trigger.SelectorValue;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class DeviceTriggerBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6874576088312892447L;
    private String productId;
    private String productName;
    private String selector;
    private Long snakeLimit;
    private List<SelectorValue> selectorValues;
    private TriggerOptionBO options;
}
