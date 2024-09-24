package com.sn.platform.module.energy.mq.consumer;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.mq.rocketmq.message.PropertyMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.dto.EnergyTimedMessageVO;
import com.sn.platform.module.energy.mq.producer.EnergyMessageProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * 延时能源消息，将能源数据定时1个小时
 * @author LLD
 * @date 2024/9/9
 */
@Slf4j
@Component
@SuppressWarnings("Duplicates")
public class EnergyTimedMessageConsumer implements Consumer<EnergyTimedMessageVO> {

    private final RedisUtil redisUtil;
    private final EnergyMessageProducer energyMessageProducer;

    @SuppressWarnings("ALL")
    public EnergyTimedMessageConsumer(RedisUtil redisUtil,
                                      EnergyMessageProducer energyMessageProducer){
        this.redisUtil = redisUtil;
        this.energyMessageProducer = energyMessageProducer;
    }

    @Override
    public void accept(EnergyTimedMessageVO messageVO) {
        String redisKey = messageVO.getRedisKey();
        if(redisUtil.hasKey(redisKey)){
            PropertyMessage propertyMessage = JSONUtil.toBean(redisUtil.getStr(redisKey), PropertyMessage.class);
            // 推送到 ES 水电气入库逻辑
            energyMessageProducer.send(propertyMessage);
            // 推送后删除Redis缓存
            redisUtil.del(redisKey);
        }
    }

}
