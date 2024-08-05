package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.DeviceLowCarbonApi;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimSpaceStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCountRespDTO;
import com.sn.platform.module.assets.api.device.dto.EventAlarmPointRunCountRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author LLD
 * @date 2024/1/12
 */
@Slf4j
@Service
public class BimMachineDeviceServiceImpl implements BimMachineDeviceService{

    @Resource
    private DeviceLowCarbonApi deviceLowCarbonApi;
    @Resource
    private DeviceOverviewApi deviceOverviewApi;
    @Resource
    private DeviceApi deviceApi;

    private static String  PRODUCTION_DEVICE="production_equipment";

    @Override
    public List<JSONObject> getDeviceOperation() {
        List<JSONObject> result = new ArrayList<>();
        EventAlarmPointRunCountRespDTO dto = new EventAlarmPointRunCountRespDTO();
        try {
            dto = deviceLowCarbonApi.pointRoomEventAlarmStatistics("", "production_equipment").getCheckedData();
        }catch (Exception e){
            log.warn("获取设备运行状态失败！错误信息：[{}]", e.getMessage());
        }
        result.add(new JSONObject().set("name", "在线")
                .set("value", ObjectUtil.isEmpty(dto.getOnline()) ? 0 : dto.getOnline()));
        result.add(new JSONObject().set("name", "离线")
                .set("value", ObjectUtil.isEmpty(dto.getOffline()) ? 0 : dto.getOffline()));
        result.add(new JSONObject().set("name", "故障")
                .set("value", ObjectUtil.isEmpty(dto.getFault()) ? 0 : dto.getFault()));
        return result;
    }

    @Override
    public List<List<Object>> getDeviceCategoryCount() {
        List<List<Object>> result = new ArrayList<>();
        List<DeviceProductCountRespDTO> list;
        try {
            list = deviceOverviewApi.getProductDeviceCount("production_equipment")
                    .getCheckedData();
        }catch (Exception e){
            list = new ArrayList<>();
        }
        for(DeviceProductCountRespDTO li: list){
            if (StringUtils.isNotBlank(li.getCategoryName()) && !li.getCategoryName().equals("生产设备")) {
                List<Object> objs = new ArrayList<>();
                objs.add(li.getCategoryName());
                objs.add(li.getValue());
                result.add(objs);
            }
        }
        return result;
    }

    @Override
    public JSONArray getDeviceJobStatistics() {
        return JSONUtil.parseArray(deviceOverviewApi.getProductDeviceStatistics(PRODUCTION_DEVICE).getCheckedData());
    }

    @Override
    public List<JSONObject>  getDeviceSpaceStatistics() {
        List<JSONObject> result = new ArrayList<>();
        List<DeviceBimSpaceStatisticsRespDTO> data = deviceOverviewApi.getProductDeviceSpaceStatistics(PRODUCTION_DEVICE).getCheckedData();
        if (data.size() > 0) {
            for (int i = data.size() - 1; i >= 0; i--) {
                if (StringUtils.isNotBlank(data.get(i).getSpaceName())) {
                    result.add(new JSONObject().set("x", data.get(i).getSpaceName())
                            .set("y", new BigDecimal(data.get(i).getCount())));
                }
            }
        }
        return result;
    }
}
