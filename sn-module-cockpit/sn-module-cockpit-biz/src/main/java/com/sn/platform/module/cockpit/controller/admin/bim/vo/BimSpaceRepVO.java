package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
/**
 * @author lg
 * @description
 * @date 2024/1/17 14:22
 */
public class BimSpaceRepVO {
    @Schema(description = "空间类型")
    private String spaceName;
    @Schema(description = "空间Code")
    private String spaceCode;
}
