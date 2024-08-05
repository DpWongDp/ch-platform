package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author lg
 * @description
 * @date 2024/1/17 14:22
 */
@Data
@ToString(callSuper = true)
public class MiddleInfoRespVO {
    @Schema(description = "数据类型")
    private String name;
    private List<Integer> data;
}
