package com.sn.platform.module.assets.job;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备离线Job:若当前设备近10分钟内未上报，则设置设备离线
 * @date 2024/9/10
 */
@Component
@Slf4j
public class DeviceStatusJob {

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private RedisUtil redisUtil;

    @XxlJob("updateDeviceStatusJob")
    @TenantIgnore
    public void updateDeviceStatusJob(){
        //全表获取在线的设备信息
        List<DeviceDO> deviceDOList = deviceMapper.selectList(DeviceDO::getState, DeviceStatusEnum.ONLINE.getValue());
        if (CollUtil.isEmpty(deviceDOList)){
            return;
        }
        deviceDOList.forEach(deviceDO -> {
            //判断在线设备是否近10分钟都没有数据上报
            String key = RedisKeyConstants.DEVICE_STATUS + ":" + deviceDO.getId();
            boolean result = redisUtil.hasKey(key);
            if(!result){
                //索引失效：当前设备近10分钟内都没有数据上报 -> 设置状态为离线
                deviceDO.setState(DeviceStatusEnum.OFFLINE.getValue());
                deviceMapper.updateById(deviceDO);

                //置为离线，并同时将设备缓存进行删除，保证状态同步
                redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
            }
        });
    }
}
