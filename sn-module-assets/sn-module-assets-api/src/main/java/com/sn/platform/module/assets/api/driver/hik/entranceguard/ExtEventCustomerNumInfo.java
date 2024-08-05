package com.sn.platform.module.assets.api.driver.hik.entranceguard;

import lombok.Data;

import java.io.Serializable;

/**
 * 通道事件信息
 */
@Data
public class ExtEventCustomerNumInfo implements Serializable {

    private static final long serialVersionUID = -2786945769354938372L;

    //通道号
    private Integer AccessChannel;

    //进人数
    private Integer EntryTimes;

    //出人数
    private Integer ExitTimes;

    //总通行人数
    private Integer TotalTimes;
}
