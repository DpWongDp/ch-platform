package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 会议室使用状态占比
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class RoomProportionVO {

    @Schema(description = "使用率")
    private String usingRate;

    @Schema(description = "空闲率")
    private String unUsingRate;
}
