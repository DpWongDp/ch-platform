package com.sn.platform.module.rule.dal.domain.scene.trigger;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Data
public class DeviceSelectorSpec implements Serializable {
    @Serial
    private static final long serialVersionUID = 2705351239789770405L;
    /**
     * @see DeviceSelectorProvider#getProvider()
     */
    @Schema(description = "选择器标识")
    @NotBlank
    private String selector;

    /**
     * <pre>{@code
     *
     * 固定设备 : [{"value":"设备ID","name":"设备名称"}]
     * 如：[{"value": "1861600532552175616","name": "温度感应器（测试）"}]
     * }</pre>
     *
     * @see SelectorValue
     */
    @Schema(description = "选择器的值,如选择的设备ID,名称信息等")
    private List<SelectorValue> selectorValues;

    /**
     * 拓展属性
     * <pre>{@code
     * properties.key 为 $deviceId.$modelCode
     * properties.value 为 $modelValue
     *
     * {
     *     "properties": [
     *         {
     *             "key": "test-device-id.test-model-code-1",
     *             "value": "test-model-name-1"
     *         },
     *         {
     *             "key": "test-device-id2.test-model-code-1",
     *             "value": "test-model-name-2"
     *         }
     *     ]
     * }
     * }</pre>
     */
    @Schema(description = "拓展字段")
    @NotBlank
    private Map<String, Object> options;
}
