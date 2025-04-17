package com.sn.platform.module.assets.service.mqtt;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@SpringBootTest
@ComponentScan(
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.sn\\.platform\\.module\\.assets\\.mqtt\\.consumer\\.realtime\\..*"
        )
)
public class MqttPublisherTest {

    private static final String MQTT_URL = "tcp://192.168.1.211:1883";
    private static final String MQTT_USERNAME = "senergy";
    private static final String MQTT_PASSWORD = "senergy.123!";
    private static final String MQTT_CLIENT_ID = "sn-client-assets-" + UUID.randomUUID().toString();
    private static final String MQTT_TOPIC = "/iot/real_time_data/properties";
    
    private MqttClient mqttClient;
    private ObjectMapper objectMapper = new ObjectMapper();



    @BeforeEach
    public void setup() throws MqttException {
        // 使用内存持久化
        MemoryPersistence persistence = new MemoryPersistence();
        
        // 创建MQTT客户端
        mqttClient = new MqttClient(MQTT_URL, MQTT_CLIENT_ID, persistence);
        
        // 配置MQTT连接选项
        MqttConnectOptions connectOptions = new MqttConnectOptions();
        connectOptions.setUserName(MQTT_USERNAME);
        connectOptions.setPassword(MQTT_PASSWORD.toCharArray());
        connectOptions.setCleanSession(true);
        connectOptions.setAutomaticReconnect(true);
        connectOptions.setConnectionTimeout(10);
        
        // 连接到MQTT服务器
        mqttClient.connect(connectOptions);
        
        System.out.println("Connected to MQTT broker: " + MQTT_URL);
    }

    @AfterEach
    public void tearDown() throws MqttException {
        if (mqttClient != null && mqttClient.isConnected()) {
            mqttClient.disconnect();
            mqttClient.close();
            System.out.println("Disconnected from MQTT broker");
        }
    }

    @Test
    public void testContinuousMqttMessagePublishing() throws Exception {
        // 创建消息内容
        Map<String, Object> message = new HashMap<>();
        message.put("meterType", "electric");
        message.put("thingId", "FJ_18D_B1_DYJK_D1AT961_91_1_53");
        
        Map<String, Object> payload = new HashMap<>();
        payload.put("fault_status", 0);
        message.put("payload", payload);
        
        // 将消息转换为JSON字符串
        String messageContent = objectMapper.writeValueAsString(message);
        
        // 设置消息质量
        int qos = 1; // 至少一次
        
        // 连续发送消息
        int messageCount = 0;
        
        try {
            while (true) {
                MqttMessage mqttMessage = new MqttMessage(messageContent.getBytes());
                mqttMessage.setQos(qos);
                
                mqttClient.publish(MQTT_TOPIC, mqttMessage);
                messageCount++;
                
                System.out.println("Published message #" + messageCount + ": " + messageContent);
                
                // 每秒发送一条消息
                TimeUnit.MILLISECONDS.sleep(1);
                
                // 可选：设置一个终止条件，例如发送100条消息后停止
                // 如果需要一直发送，可以注释掉这个条件
                if (messageCount >= 100000000) {
                    break;
                }
                if (messageCount % 100 == 0) {
                    log.info("Published message #" + messageCount + ": " + messageContent);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Message publishing interrupted");
        }
    }
}
