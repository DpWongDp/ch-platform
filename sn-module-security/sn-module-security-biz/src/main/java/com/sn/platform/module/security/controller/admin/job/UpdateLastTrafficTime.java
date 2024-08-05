package com.sn.platform.module.security.controller.admin.job;

import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.security.controller.admin.utils.HikDateUtils;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
import com.sn.platform.module.security.service.trafficrecord.TrafficRecordService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Component // 把此类托管给 Spring，不能省略
@Slf4j
public class UpdateLastTrafficTime {
    @Resource
    private TrafficRecordService trafficRecordService;
    @Resource
    private CarRecordService carRecordService;
    @Resource
    private RedisUtil redisUtil;
//     添加定时任务
    @XxlJob("updateLastTrafficTime")
    public void updateLastTrafficTime(){
        try {
            String param = XxlJobHelper.getJobParam();
            String isoDate = null;
            String isoCarDate = null;
            if (StringUtils.isNotBlank(param)) {
                LocalDateTime eventTime = LocalDateTime.parse(param, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                String dateToString = eventTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                isoDate = HikDateUtils.timeToISO(dateToString);
                isoCarDate = HikDateUtils.timeToISO(dateToString);
            } else {
                TrafficRecordDO data = trafficRecordService.getTheLatestData();
                if (Objects.nonNull(data)){
                    LocalDateTime eventTime = data.getEventTime();
                    String dateToString = eventTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    isoDate = HikDateUtils.timeToISO(dateToString);
                }
                CarRecordDO carData = carRecordService.getTheLatestData();
                if (Objects.nonNull(carData)){
                    LocalDateTime eventTime = carData.getCrossTime();
                    String dateToString = eventTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    isoCarDate = HikDateUtils.timeToISO(dateToString);
                }
            }
            redisUtil.set("LastTrafficRecordTime", isoDate, 43200);
            redisUtil.set("LastCarTrafficRecordTime", isoCarDate, 43200);
        }catch (Exception e){
            e.printStackTrace();
            log.error("更新最后通行记录时间失败！！");
        }
    }
}