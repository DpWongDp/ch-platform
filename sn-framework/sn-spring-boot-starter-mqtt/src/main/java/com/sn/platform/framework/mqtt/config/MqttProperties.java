package com.sn.platform.framework.mqtt.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * {@link MqttProperties},
 *
 * @author ：liDongMing
 */
@Data
@ConfigurationProperties(prefix = "driver.mqtt")
public class MqttProperties {

    private String urls;

    private String username;

    private String password;

    private String clientId;

    /**
     * 消费者订阅的Topic
     */
    private List<String> topics;

    private Integer keepAlive;

    private Integer connectionTimeout;

}