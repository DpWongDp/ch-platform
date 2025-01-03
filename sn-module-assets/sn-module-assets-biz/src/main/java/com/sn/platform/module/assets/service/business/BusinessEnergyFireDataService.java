package com.sn.platform.module.assets.service.business;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * BusinessEnergyFireDataService 服务类，负责处理能源消防信息上报的消息。
 */
@Slf4j
@Service
public class BusinessEnergyFireDataService {

    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private RedisUtil redisUtil;

    /**
     * 处理接收到的能源消防信息上报消息。
     *
     * @param message 消息内容，包含 payload
     */
    public void handleMessage(BaseMessage message) {
        if (ObjectUtil.isNull(message)) {
            log.warn("[BusinessEnergyFireDataService]-能源消防信息上报数据为空，丢弃！");
            return;
        }

        String payload = message.getPayload().toString();
        if (!JSONUtil.isTypeJSONObject(payload)) {
            log.warn("[BusinessEnergyFireDataService]-能源消防信息上报缺失payload参数，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }

        JSONObject jsonObject = JSONUtil.toBean(payload, JSONObject.class);

        if (!(jsonObject.containsKey("state") && StringUtils.isNotBlank(jsonObject.getStr("state")))) {
            log.warn("[BusinessEnergyFireDataService]-能源消防信息上报缺失state参数，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }

        String tenantCode = jsonObject.getStr("tenantCode");
        if (StringUtils.isBlank(tenantCode)) {
            log.warn("[BusinessEnergyFireDataService]-能源消防信息上报tenantCode参数有误，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }

        if (ObjectUtil.isNull(jsonObject.getJSONArray("categoryCodeList"))) {
            log.warn("[BusinessEnergyFireDataService]-能源消防信息上报数据缺失分类编号，消息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }

        List<String> categoryCodeList = jsonObject.getBeanList("categoryCodeList", String.class);
        String state = jsonObject.getStr("state");
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(Long.valueOf(tenantCode));

        List<String> deviceIds = deviceMapper.getDeviceIdsByCategoryCode(categoryCodeList);
        if(null != deviceIds && !deviceIds.isEmpty()){
            Long rows = deviceMapper.updateDeviceStateByCategoryCode(state, categoryCodeList);
            log.info("[BusinessEnergyFireDataService]-批量更新设备状态完成，更新设备类别:[{}], 本次更新条数:[{}]", categoryCodeList, rows);

            //刷新redis
            if(DeviceStatusEnum.ONLINE.getValue().equals(state)){
                deviceIds.forEach(deviceId -> redisUtil.set(RedisKeyConstants.DEVICE_STATUS + ":" + deviceId,
                        DeviceStatusEnum.ONLINE.getValue(),
                        3600
                ));
            }
        }
    }
}
