package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductPlanRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRunLogsDTO;
import com.sn.platform.module.cockpit.api.bim.BimAlarmEventDataRepDTO;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.dto.MeteringStatisticsRespDTO;
import com.sn.platform.module.event.enums.event.DictTypeEnum;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.BimAlarmEventQueryReqDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author ZHH
 * @description BIM-厂区概览实现类
 * @date 2024/5/13 10:10
 */
@Service
public class BimFactoryOverViewServiceImpl implements BimFactoryOverViewService{

    @Resource
    private SecurityApi securityApi;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private MeteringApi meteringApi;

    @Override
    public JSONObject getDeviceData(Integer type, String deviceCode) throws IllegalAccessException {
        JSONObject result = new JSONObject();
        String deviceCodeParam = JSONUtil.parseObj(deviceCode).get("id").toString();
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setDeviceCode(deviceCodeParam);
        CommonResult<DeviceRespDTO> deviceData = deviceApi.getByDeviceCode(queryRespDTO);
        DeviceRespDTO device = deviceData.getCheckedData();
        switch (type) {
            case 1:
                //基础参数
                break;
            case 2:
                //运行状态
                return getDeviceRun(device.getDeviceCode());
            case 3:
                //生产计划
                return getProductPlan(device.getDeviceCode());
            case 4:
                //能耗分析
                return getEnergyStatic(device.getDeviceCode());
            case 5:
                //告警信息
                return getAlarm(device.getDeviceCode());
            case 6:
                //启停记录
                return getUpDownRecord(device.getDeviceCode());
            default:
                throw new IllegalAccessException(StrUtil.format("不能解析bim设备信息类型"));
        }
        return result;
    }

    private JSONObject getDeviceRun(String deviceCode) {
        JSONObject result = new JSONObject();
        //获取设备信息
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setDeviceCode(deviceCode);
        CommonResult<Map<String, String>> deviceData = deviceApi.getDeviceMetadataByDeviceCode(queryRespDTO);
        Map<String, String> checkedData = deviceData.getCheckedData();
        //构造设备属性返回Bim数据格式
        BimAlarmEventDataRepDTO repDTO = new BimAlarmEventDataRepDTO();
        repDTO.setTitleName(Arrays.asList("属性名称", "参数值"));
        List<List<String>> rowData = new ArrayList<>();
        checkedData.forEach((k,v)->{
            List<String> data = new ArrayList<>();
            data.add(k);
            data.add(v);
            rowData.add(data);
        });
        repDTO.setRowData(rowData);
        result = JSONUtil.parseObj(repDTO);
        return result;
    }

    private JSONObject getEnergyStatic(String deviceCode) {
        JSONObject result = new JSONObject();
        //获取告警记录
        BimAlarmEventQueryReqDTO queryReqDTO = new BimAlarmEventQueryReqDTO();
        queryReqDTO.setDeviceCode(deviceCode);
        CommonResult<List<MeteringStatisticsRespDTO>> alarmData = meteringApi.overviewEnergy(deviceCode);
        List<MeteringStatisticsRespDTO> checkedData = alarmData.getCheckedData();
        //构造能耗返回Bim数据格式
        BimAlarmEventDataRepDTO repDTO = new BimAlarmEventDataRepDTO();
        repDTO.setTitleName(Arrays.asList("统计时间", "用电量","统计时间", "用电量"));
        List<List<String>> rowData = new ArrayList<>();
        if (checkedData.size() > 0) {
            for (MeteringStatisticsRespDTO checkedDatum : checkedData) {
                List<String> data = new ArrayList<>();
                if (checkedDatum.getType().equals("day")) {
                    data.add("今日");
                    data.add(String.valueOf(checkedDatum.getTotal()).concat("kw.h"));
                    data.add("昨日");
                    data.add(String.valueOf(checkedDatum.getYesterTotal()).concat("kw.h"));
                }
                if (checkedDatum.getType().equals("week")) {
                    data.add("本周");
                    data.add(String.valueOf(checkedDatum.getTotal()).concat("kw.h"));
                    data.add("上周");
                    data.add(String.valueOf(checkedDatum.getYesterTotal()).concat("kw.h"));
                }
                if (checkedDatum.getType().equals("month")) {
                    data.add("本月");
                    data.add(String.valueOf(checkedDatum.getTotal()).concat("kw.h"));
                    data.add("上月");
                    data.add(String.valueOf(checkedDatum.getYesterTotal()).concat("kw.h"));
                }
                if (checkedDatum.getType().equals("year")) {
                    data.add("本年");
                    data.add(String.valueOf(checkedDatum.getTotal()).concat("kw.h"));
                    data.add("上年");
                    data.add(String.valueOf(checkedDatum.getYesterTotal()).concat("kw.h"));
                }
                rowData.add(data);
            }
        }
        repDTO.setRowData(rowData);
        result = JSONUtil.parseObj(repDTO);
        return result;
    }

    private JSONObject getProductPlan(String deviceCode) {
        JSONObject result = new JSONObject();
        //获取生产计划记录
        CommonResult<List<DeviceProductPlanRespDTO>> plan = deviceApi.getProductPlan(deviceCode);
        //构造告警返回Bim数据格式
        BimAlarmEventDataRepDTO repDTO = new BimAlarmEventDataRepDTO();
        repDTO.setTitleName(Arrays.asList("工程名称", "实际开始时间", "计划产量", "生产进度"));
        List<List<String>> rowData = new ArrayList<>();
        if (plan.getCheckedData().size() > 0) {
            for (DeviceProductPlanRespDTO checkedDatum : plan.getCheckedData()) {
                List<String> data = new ArrayList<>();
                data.add(checkedDatum.getProjectName());
                data.add(checkedDatum.getActualBeginTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                data.add(checkedDatum.getPlannedOutput());
                data.add(checkedDatum.getProductProgress().concat("%"));
                rowData.add(data);
            }
        }
        repDTO.setRowData(rowData);
        result = JSONUtil.parseObj(repDTO);
        return result;
    }

    private JSONObject getUpDownRecord(String deviceCode) {
        JSONObject result = new JSONObject();
        //获取启停记录
        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
        queryRespDTO.setDeviceCode(deviceCode);
        DeviceRespDTO device = deviceApi.getByDeviceCode(queryRespDTO).getCheckedData();
        DeviceQueryRespDTO queryRespDTO1 = new DeviceQueryRespDTO();
        queryRespDTO1.setId(device.getId());
        List<DeviceRunLogsDTO> checkedData = deviceApi.getUpDownRecord(queryRespDTO1).getCheckedData();
        //构造启停记录返回Bim数据格式
        BimAlarmEventDataRepDTO repDTO = new BimAlarmEventDataRepDTO();
        repDTO.setTitleName(Arrays.asList("启动时间", "停止时间", "运行时长"));
        List<List<String>> rowData = new ArrayList<>();
        if (checkedData.size() > 0) {
            for (DeviceRunLogsDTO checkedDatum : checkedData) {
                List<String> data = new ArrayList<>();
                data.add(checkedDatum.getCollectionTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                data.add(checkedDatum.getLastCollectionTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                int minute = Integer.parseInt(checkedDatum.getRunTime());
                data.add((minute / 60)+"时"+(minute % 60)+"分");
                rowData.add(data);
            }
        }
        repDTO.setRowData(rowData);
        result = JSONUtil.parseObj(repDTO);
        return result;
    }

    private JSONObject getAlarm(String deviceCode) {
        JSONObject result = new JSONObject();
        //获取告警记录
        BimAlarmEventQueryReqDTO queryReqDTO = new BimAlarmEventQueryReqDTO();
        queryReqDTO.setDeviceCode(deviceCode);
        CommonResult<List<SecurityAlarmRespDTO>> alarmData = securityApi.getAlarmData(queryReqDTO);
        List<SecurityAlarmRespDTO> checkedData = alarmData.getCheckedData();
        //构造告警返回Bim数据格式
        BimAlarmEventDataRepDTO repDTO = new BimAlarmEventDataRepDTO();
        repDTO.setTitleName(Arrays.asList("告警编号", "告警类型", "告警级别", "发生时间"));
        List<List<String>> rowData = new ArrayList<>();
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.ALARM_LEVEL.getValue());
        CommonResult<List<DictDataRespDTO>> alarmLevel = dictDataApi.getDictList(queryDTO);
        if (checkedData.size() > 0) {
            for (SecurityAlarmRespDTO checkedDatum : checkedData) {
                List<String> data = new ArrayList<>();
                data.add(checkedDatum.getEventCode());
                data.add(checkedDatum.getDeAlarmType());
                //告警等级解析
                List<DictDataRespDTO> alarmLevelLabel = alarmLevel.getCheckedData().stream().filter(sysParam -> checkedDatum.getAlarmLevel().toString().equals(sysParam.getValue())).collect(Collectors.toList());
                if (alarmLevelLabel.size()>0) {
                    data.add(alarmLevelLabel.get(0).getLabel());
                }else {
                    data.add("");
                }
                data.add(checkedDatum.getAlarmTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                rowData.add(data);
            }
        }
        repDTO.setRowData(rowData);
        result = JSONUtil.parseObj(repDTO);
        return result;
    }
}
