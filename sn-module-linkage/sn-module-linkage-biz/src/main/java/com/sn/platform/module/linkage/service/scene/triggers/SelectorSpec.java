package com.sn.platform.module.linkage.service.scene.triggers;

import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.module.linkage.enums.scene.SceneSourceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 设备选择器描述类
 * <p>
 * 例:
 * <p>
 * 固定设备:<pre>{@code
 *
 *     {
 *         "selector":"fixed",
 *         "source":"fixed", //设备ID来源为固定值
 *         "selectorValues":[{"value":"设备ID"}]
 *     }
 *
 *  }</pre>
 * <p>
 *
 * @author laona
 * @since 2025/1/15
 */
@Getter
@Setter
public class SelectorSpec implements Serializable {

    /**
     * @see DeviceSelectorProvider#getProvider()
     */
    @Schema(description = "选择器标识")
    @NotBlank
    private String selector;

    /**
     * @see SceneSourceTypeEnum
     */
    @Schema(description = "来源")
    private String source;

    /**
     * <pre>{@code
     *
     * 固定设备 : [{"value":"设备ID","name":"设备名称"}]
     *
     * }</pre>
     *
     * @see SelectorValue
     */
    @Schema(description = "选择器的值,如选择的部门ID,标签信息等")
    private List<SelectorValue> selectorValues;

    @Schema(description = "固定值,[source]为[fixed]时不能为空")
    private Object value;

    @Schema(description = "拓展信息")
    private Map<String, Object> options;

    public void validate() {
        Assert.notNull(source, "source can not be null");
        if (SceneSourceTypeEnum.fixed.getText().equals(source)) {
            Assert.notNull(value, "value can not be null");
            return;
        }
    }

    public static KeyValue<String, Object> fixed(Object value) {
        KeyValue<String, Object> variableSource = new KeyValue<>();
        variableSource.setKey(SceneSourceTypeEnum.fixed.getText());
        variableSource.setValue(value);
        return variableSource;
    }
}
