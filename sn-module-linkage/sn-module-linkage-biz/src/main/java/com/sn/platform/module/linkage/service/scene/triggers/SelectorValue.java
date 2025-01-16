package com.sn.platform.module.linkage.service.scene.triggers;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author laona
 * @since 2025/1/15
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class SelectorValue {

    @Schema(description = "值")
    private Object value;

    @Schema(description = "名称")
    private String name;

}
