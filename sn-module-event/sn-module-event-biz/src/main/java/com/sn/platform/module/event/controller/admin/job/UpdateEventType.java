package com.sn.platform.module.event.controller.admin.job;

import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import com.sn.platform.module.event.service.eventtohik.EventToHikService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Component // 把此类托管给 Spring，不能省略
@Slf4j
public class UpdateEventType {
    @Resource
    private EventToHikService event;
    @Resource
    private RedisUtil redisUtil;
    @XxlJob("updateEventTypeToHlk")
    public void updateEventTypeToHlk(){
        try {
            //初始化数据
            Object eventTypeToHlk = redisUtil.get("eventTypeToHlk");
            if (eventTypeToHlk == null) {
                EventToHikExportReqVO eventToHikPageReqVO = new EventToHikExportReqVO();
                List<EventToHikDO> toHikList = event.getToHikList(eventToHikPageReqVO);
                String re = toHikList.stream().map(EventToHikDO::getCode).collect(Collectors.joining(","));
                redisUtil.set("eventTypeToHlk", re, 43200);
            }
        }catch (Exception e){
            e.printStackTrace();
            log.error("更新所有海康事件码失败！！");
        }
    }
}