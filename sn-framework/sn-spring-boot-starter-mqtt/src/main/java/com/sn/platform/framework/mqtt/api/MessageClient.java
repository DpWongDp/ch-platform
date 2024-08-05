package com.sn.platform.framework.mqtt.api;

/**
 * {@link MessageClient},
 *
 * @author ：liDongMing
 * @date ：2022/3/24
 */
public interface MessageClient {

    String getClientId();

    void onMessage(String var1, Object var2) throws Exception;
}