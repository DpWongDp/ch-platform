package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceLowCarbonApi;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCountRespDTO;
import com.sn.platform.module.assets.api.device.dto.EventAlarmPointRunCountRespDTO;
import com.sn.platform.module.emergency.api.emergency.EmergencyApi;
import com.sn.platform.module.knowl.api.traininfo.TrainInfoApi;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ZHH
 * @description BIM-厂区概览实现类
 * @date 2024/5/13 10:10
 */
@Service
@Slf4j
public class BimDeviceOverViewServiceImpl implements BimDeviceOverViewService{

    @Resource
    private SecurityApi securityApi;
    @Resource
    private TrainInfoApi trainInfoApi;
    @Resource
    private EmergencyApi emergencyApi;
    @Resource
    private DeviceOverviewApi deviceOverviewApi;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private DeviceLowCarbonApi deviceLowCarbonApi;

    private static String  PRODUCTION_DEVICE="production_equipment";

    private static String  ACU="ACU";

    @Override
    public JSONObject getDeviceStatusCount() {
        return null;
    }

    @Override
    public JSONObject getDeviceTypeCount() {
        return null;
    }

    @Override
    public JSONObject getDeviceAreaCount() {
        return null;
    }

    @Override
    public JSONObject getDevicePointCount() {
        return null;
    }

    @Override
    public JSONArray getDeviceAlarmCount() {
        CommonResult<List<DeviceBimStatisticsRespDTO>> productDeviceAlarmAnalysis = deviceOverviewApi.getProductDeviceAlarmAnalysis(PRODUCTION_DEVICE);
        return JSONUtil.parseArray(productDeviceAlarmAnalysis.getCheckedData());
    }

    @Override
    public List<JSONObject>  getAcuRunCount() {
        List<JSONObject> result = new ArrayList<>();
        EventAlarmPointRunCountRespDTO dto = new EventAlarmPointRunCountRespDTO();
        try {
            dto = deviceLowCarbonApi.pointRoomEventAlarmStatistics("", ACU).getCheckedData();
        }catch (Exception e){
            log.warn("获取设备运行状态失败！错误信息：[{}]", e.getMessage());
        }
        result.add(new JSONObject().set("name", "ACU总数")
                .set("value", ObjectUtil.isEmpty(dto.getTotal()) ? 0 : dto.getTotal())
                .set("unit", "个")
        );
        result.add(new JSONObject().set("name", "ACU在线数")
                .set("value", ObjectUtil.isEmpty(dto.getOnline()) ? 0 : dto.getOnline())
                .set("unit", "个"));
        result.add(new JSONObject().set("name", "总接入设备")
                .set("value", 231)
                .set("unit", "个"));
        result.add(new JSONObject().set("name", "总接入点位")
                .set("value", 2006)
                .set("unit", "个"));
        return result;
    }

    @Override
    public JSONObject getAcuRunSpaceCount() {
        return null;
    }

    @Override
    public List<List<Object>> getAcuRunTypeCount() {
        List<List<Object>> result = new ArrayList<>();
        List<DeviceProductCountRespDTO> list;
        try {
            list = deviceOverviewApi.getProductDeviceCount("ACU")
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
}
