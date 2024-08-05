package com.sn.platform.module.assets.enums.tooladjusting;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author LLD
 * @date 2023/11/8
 */
@Getter
@AllArgsConstructor
public enum ToolStateEnum {

    /**
     * 工具校准状态
     */
    START(0, "待处理"),

    PROCESSING(1, "处理中"),

    END(2, "已处理");



    private Integer state;

    private String name;
}
