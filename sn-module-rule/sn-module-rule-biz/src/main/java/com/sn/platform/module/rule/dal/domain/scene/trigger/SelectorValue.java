package com.sn.platform.module.rule.dal.domain.scene.trigger;

import cn.hutool.core.bean.BeanUtil;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class SelectorValue implements Serializable {
    @Serial
    private static final long serialVersionUID = -7556713137306967076L;
    /**
     * SelectorValue 间的条件，and 还是 or
     */
    private String type;
    private String deviceId;
    private String termType;
    private String key;
    private String name;
    private Object value;

    public Map<String, Object> toMap() {
        return BeanUtil.beanToMap(this);
    }
}
