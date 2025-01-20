package com.sn.platform.module.assets.api.device.dto;

import lombok.Data;

/**
 * <h1>输入输出参数 VO</h1>
 * @author laona
 * @since 2024/12/9
 */
@Data
public class InputDTO<KT, VT> {

    /**
     * 标识
     */
    private KT name;
    /**
     * 值
     */
    private VT value;
}
