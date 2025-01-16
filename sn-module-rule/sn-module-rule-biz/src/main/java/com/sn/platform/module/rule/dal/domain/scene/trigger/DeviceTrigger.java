package com.sn.platform.module.rule.dal.domain.scene.trigger;

import com.sn.platform.framework.common.util.validation.ValidationUtils;
import com.sn.platform.module.rule.scene.TriggerProvider;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
public class DeviceTrigger extends DeviceSelectorSpec implements TriggerProvider.TriggerConfig, Serializable {
    @Serial
    private static final long serialVersionUID = 4837730533821788982L;

    @NotBlank(message = "产品ID不能为空")
    @Schema(description = "产品ID")
    private String productId;

    @Override
    public void validate() {
        // 实时数据不做任何处理
        ValidationUtils.validate(this);
    }
}
