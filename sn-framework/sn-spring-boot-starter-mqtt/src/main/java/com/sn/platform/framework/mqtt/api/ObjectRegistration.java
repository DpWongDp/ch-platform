package com.sn.platform.framework.mqtt.api;

/**
 * {@link ObjectRegistration},
 *
 * @author ：liDongMing
 * @date ：2022/3/24 10:46
 * @description：
 */
public interface ObjectRegistration<T> {

    T getObject();

    void unregister();
}
