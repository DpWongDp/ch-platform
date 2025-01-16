package com.sn.platform.module.linkage.service.scene.triggers;

import cn.hutool.extra.validation.ValidationUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author laona
 * @since 2025/1/15
 */
@Getter
@Setter
public class DeviceTrigger extends SelectorSpec implements SceneTriggerProvider.TriggerConfig, Serializable {
    @Serial
    private static final long serialVersionUID = -4528202602023541283L;

    @NotBlank(message = "产品ID不能为空")
    @Schema(description = "产品ID")
    private String productId;

    @Override
    public void validate() {
        // 实时数据不做任何处理
        ValidationUtil.validate(this);
    }
}
