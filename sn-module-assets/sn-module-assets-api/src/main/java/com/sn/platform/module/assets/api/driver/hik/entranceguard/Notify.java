package com.sn.platform.module.assets.api.driver.hik.entranceguard;

import lombok.Data;

import java.io.Serializable;

/**
 * 海康门禁事件
 */
@Data
public class Notify implements Serializable {

    private static final long serialVersionUID = 8856549854365027075L;

    //通知方法名称
    private String method;

    //通知方法参数
    private Params params;
}
