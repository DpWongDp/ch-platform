package com.sn.platform.module.assets.mqtt.consumer.business.personnel;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.api.device.dto.PersonnelAccessMessageDTO;
import com.sn.platform.module.assets.enums.AssetsTopicConstants;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.mq.producer.PersonnelMessageProducer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * 人员通行业务数据处理类
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
@Component
public class BusinessPersonnelDataHandle implements ConsumerMessage {

    @Value("${defaultPrefix}")
    private String defaultPrefix;

    @Resource
    private PersonnelMessageProducer personnelMessageProducer;

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.BUSINESS_PERSONNEL_PASSAGE_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        //拿到数据之后做初步处理
        handlePersonnelData(message);
    }

    /**
     * 处理人员通行数据
     *  消息体
     *  <code>
     *      {
     *   "messageId": "2b6c205f935842b3b989164f199ef32e",
     *   "messageType": "business_message",
     *   "payload": {
     *     "id": 1, // 编号
     *     "personnelName": "陈明", //人员姓名
     *     "personnelType": 0,  //人员类型(0:园区普通人员;1:外部访客)
     *     "organizationName": "研发部门",//所属部门名称
     *     "productType": 0, //产品类型(0:进出园产品;1:普通门禁产品)
     *     "thirdId": "123456", //设备第三方id
     *     "deviceName": "测试出入口道闸001", //设备名称
     *     "accessTime": 1730897453245, //通行时间(时间戳)
     *     "pictureUrl": "url", //抓拍照片路径
     *     "accessType": 0 //通行类型(0:出;1:进)
     *   },
     *   "timestamp": 1730897458976
     * }
     *  </code>
     * @param message 信息
     */
    private void handlePersonnelData(BaseMessage message){
        if (ObjectUtil.isNull(message)){
            log.warn("[BusinessPersonnelDataHandle]-人员通行记录上报数据为空，丢弃！");
            return;
        }
        if (ObjectUtil.isNull(message.getPayload())){
            log.warn("[BusinessPersonnelDataHandle]-人员通行记录上报数据解析失败,消息丢弃:[{}]",JSONUtil.toJsonStr(message));
            return;
        }
        String payload = message.getPayload().toString();
        if (!JSONUtil.isTypeJSONObject(payload)){
            log.warn("[BusinessPersonnelDataHandle]-人员通行记录上报数据解析失败,消息丢弃:[{}]",JSONUtil.toJsonStr(message));
            return;
        }
        PersonnelAccessMessageDTO personnelMessage = new PersonnelAccessMessageDTO();
        Optional.ofNullable(message.getMessageId()).ifPresent(personnelMessage::setMessageId);
        Optional.ofNullable(message.getMessageType()).ifPresent(personnelMessage::setMessageType);
        Optional.ofNullable(message.getTimestamp()).ifPresent(personnelMessage::setTimestamp);
        personnelMessage.setContent(payload);
        //通过mq发给security模块进行落库
        String topic = defaultPrefix + AssetsTopicConstants.PERSONNEL_MESSAGE_PRODUCER;
        personnelMessageProducer.sendMessage(topic,JSONUtil.toJsonStr(personnelMessage));
    }

}
