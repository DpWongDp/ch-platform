package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.rule.dal.mysql.scene.SceneMapper;
import com.sn.platform.module.rule.dal.mysql.sceneaction.SceneActionMapper;
import com.sn.platform.module.rule.dal.mysql.scenetrigger.SceneTriggerMapper;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/**
 * <h1>物模型上报实时数据消费者</h1>
 *
 * @author laona
 * @since 2025/1/16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RealtimeMessageOnSceneConsumer implements Consumer<Flux<Message<CustomMessage>>> {
    /**
     * 缓存 key
     */
    private final String CACHE_PREFIX = "SCENE_CACHE:REALTIME_MESSAGE:";
    private final long EXPIRED_TIME = 300L;

    private final DeviceApi deviceApi;
    private final RedisUtil redisUtil;
    private final SceneMapper sceneMapper;
    private final SceneTriggerMapper triggerMapper;
    private final SceneActionMapper actionMapper;

    @Override
    public void accept(Flux<Message<CustomMessage>> messageFlux) {
        {
            String messageBody = """
                    {
                                "messageId": "122223",
                                "thingId": "FJ_13D_1F_ZNZM_KGK58_ZM_6",
                                "messageType": "rule_engine",
                                "payload": {
                                    "LD": "true"
                                },
                                "timestamp": 1737008544696,
                                "tenantId": 1873561897519247362
                            }
                    """;
        }

        // // 可以实现流式处理
        // messageFlux
        //         .bufferTimeout(10, Duration.ofSeconds(10))
        //         .subscribe(list -> log.info(JSONUtil.toJsonStr(list)));

        messageFlux.subscribe(customMessage -> {
            CustomMessage message = customMessage.getPayload();
            String thingId = message.getThingId();
            DeviceRespDTO deviceInfo = getDeviceWithCache(thingId);
            if (ObjectUtil.isNull(deviceInfo)) {
                log.warn("[RealtimeMessageOnSceneConsumer] device(thingId:[{}]) is null", thingId);
                return;
            }
            String messageId = message.getMessageId();
            Map<String, Object> payload = message.getPayload();
            // 预设前缀 $productId.$deviceId
            String prefix = deviceInfo.getProductId() + StrUtil.DOT + deviceInfo.getId();
            // 匹配规则
            // 物模型生成 {$productId.$deviceId.$modelCode : $realTimeValue}
            Map<String, Object> resultMap = new ConcurrentHashMap<>();
            for (Map.Entry<String, Object> entry : payload.entrySet()) {
                String key = prefix + StrUtil.DOT + entry.getKey();
                Object value = entry.getValue();
                resultMap.putIfAbsent(key, value);
            }

            // 获取当前规则，是否符合
            String productId = deviceInfo.getProductId();

        });
    }

    // public Object getSceneByProductId(String productId) {
    //     String key = CACHE_PREFIX + "SCENE:" + productId;
    //     String respJson = (String) redisUtil.get(key);
    //     if (StrUtil.isBlank(respJson)) {
    //
    //     }
    // }

    /**
     * 获取设备信息（有缓存）
     *
     * @param thingId thirdId,设备三方ID
     * @return {@link DeviceRespDTO} 设备信息
     */
    public DeviceRespDTO getDeviceWithCache(String thingId) {
        String key = CACHE_PREFIX + "DEVICE:" + thingId;
        String respJson = (String) redisUtil.get(key);
        if (StrUtil.isBlank(respJson)) {
            DeviceRespDTO deviceRespDTO = deviceApi.getDevice(thingId).getUncheckedData();
            redisUtil.set(key, JSONUtil.toJsonStr(deviceRespDTO), EXPIRED_TIME);
            return JSONUtil.toBean((String) redisUtil.get(key), DeviceRespDTO.class);
        }
        return JSONUtil.toBean(respJson, DeviceRespDTO.class);
    }
}
