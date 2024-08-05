package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**今日工单统计
 * @author lg
 * @since 2024/1/25
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BimSmartOrderDataRespVO implements Serializable {
    @Schema(description = "类型")
    private String key;
    @Schema(description = "工单数量")
    private String value;
}
