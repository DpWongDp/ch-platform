package com.sn.platform.module.security.mq.consumer.bim;

import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.sn.platform.module.security.api.security.dto.SecurityBimAlarmPushDTO;
import com.sn.platform.module.security.mq.message.bim.BimSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * 针对 {@link BimSendConsumer} 的消费者
 */
@Component
@Slf4j
public class BimSendConsumer implements Consumer<BimSendMessage> {

    @Value("${bim.bimUrl}")
    private String bimUrl;

    @Override
    public void accept(BimSendMessage message) {
        log.info("[accept][消息内容({})]", message);
        pushBim(message.getIndexCode(), message.getStatus(), message.getAlarmLevel(), message.getDescription(), message.getEventId(), message.getAlarmTime());
    }

    public void pushBim(String indexCode, Integer status, Integer alarmLevel, String description, String eventId, LocalDateTime alarmTime) {
        try {
            List<SecurityBimAlarmPushDTO> body = new ArrayList<>();
            SecurityBimAlarmPushDTO te = new SecurityBimAlarmPushDTO();
            te.setTwinID(indexCode);
            te.setSeverity(alarmLevel);
            te.setStatus(status);
            te.setSourceAlertKey(description);
            te.setSummary(description);
            te.setSourceIdentifier(eventId);
            te.setLastOccurrence(alarmTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            body.add(te);
            String post = HttpRequest.post(bimUrl)
                    .contentType(ContentType.JSON.getValue())
                    .body(JSON.toJSONString(body))
                    .timeout(2000)
                    .execute()
                    .body();
            log.error("获取推送bim告警记录请求结果: [{}]", post);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("获取推送bim告警记录请求结果失败！！！");
        }
    }

}
