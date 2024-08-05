package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.module.cockpit.service.cockpit.CockpitShowService;
import com.sn.platform.module.emergency.api.emergency.EmergencyApi;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyInfoRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.knowl.api.traininfo.TrainInfoApi;
import com.sn.platform.module.knowl.api.traininfo.dto.SafetyEducationCountDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityAiAlarmDataRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAiAlarmRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountQueryDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountRespDTO;
import com.sn.platform.module.security.enums.security.DictTypeEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
@Service
@Slf4j
public class BimAlarmServiceImpl implements BimAlarmService{

    @Resource
    private SecurityApi securityApi;
    @Resource
    private TrainInfoApi trainInfoApi;
    @Resource
    private EmergencyApi emergencyApi;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private CockpitShowService cockpitShowService;

    @Override
    public SecurityAiAlarmDataRespDTO getAiAlarm() {
        CommonResult<SecurityAiAlarmRespDTO> aiAlarmCount = securityApi.getAiAlarmCount();
        return aiAlarmCount.getCheckedData().getData();
    }

    @Override
    public JSONObject getEmergency() {
        CommonResult<List<EmergencyInfoRespDTO>> emergencyInfo = emergencyApi.getEmergencyInfo();
        JSONObject re = JSONUtil.parseObj(emergencyInfo);
        return re;
    }

    @Override
    public JSONObject getEmergencyMiddle() {
        CommonResult<EmergencyMiddleInfoRespDTO> emergencyMiddleInfo = emergencyApi.getEmergencyMiddleInfo();
        JSONObject re = JSONUtil.parseObj(emergencyMiddleInfo);
        return re;
    }

    @Override
    public JSONObject getSafetyEducationCount() {
        JSONObject json = new JSONObject();
        SafetyEducationCountDTO checkedData;
        try {
            checkedData = trainInfoApi.getSafetyEducationCount().getCheckedData();
        }catch (Exception e){
            checkedData = new SafetyEducationCountDTO();
            checkedData.setTrainInfoTotal(0L);
            checkedData.setTrainCompletedTotal(0L);
            checkedData.setTrainUncompletedTotal(0L);
            checkedData.setExamineInfoTotal(0L);
            checkedData.setExamineCompletedTotal(0L);
            checkedData.setExamineUncompletedTotal(0L);
        }
        List<String> yDataLeft = Arrays.asList("本年培训总数", "已完成", "未完成");
        List<String> yDataRight = Arrays.asList("本年考核总数", "已完成", "未完成");
        List<Long> leftChartValue = Arrays.asList(checkedData.getTrainInfoTotal(),
                checkedData.getTrainCompletedTotal(), checkedData.getTrainUncompletedTotal());
        List<Long> rightChartValue = Arrays.asList(checkedData.getExamineInfoTotal(),
                checkedData.getExamineCompletedTotal(), checkedData.getExamineUncompletedTotal());
        JSONObject data = new JSONObject();
        data.put("leftChartValue", leftChartValue);
        data.put("rightChartValue", rightChartValue);

        json.put("yDataLeft", yDataLeft);
        json.put("yDataRight", yDataRight);
        json.put("data", data);
        return json;
    }

    @Override
    public MeteringCommonRankResDTO analysisWeekTopPlace() {
        return securityApi.analysisWeekTopPlace().getCheckedData();
    }

    @Override
    public JSONObject analysisPastYearAlarm() {
        JSONObject json = new JSONObject();
        //y轴
        Map<String, List<BigDecimal>> xData = new HashMap<>();
        //x轴
        List<String> name = new ArrayList<>();
        List<BigDecimal> xDataValue = new ArrayList<>();
        //查询
        SecurityAlarmCountQueryDTO queryDTO = new SecurityAlarmCountQueryDTO();
        queryDTO.setDateType("year");
        List<SecurityAlarmCountRespDTO> securityAlarmCountRespDTOS = cockpitShowService.analysisSecurityAlarmCount(queryDTO);
        if (securityAlarmCountRespDTOS.size() > 0) {
            for (SecurityAlarmCountRespDTO securityAlarmCountRespDTO : securityAlarmCountRespDTOS) {
                if (securityAlarmCountRespDTO.getName().equals("告警总数")) {
                    List<Map<String, Object>> data = securityAlarmCountRespDTO.getData();
                    for (Map<String, Object> datum : data) {
                        name.add(datum.get("name").toString().substring(2).replace("-0", "-"));
                        xDataValue.add(new BigDecimal(datum.get("value").toString()));
                    }
                }
            }
        }
        xData.put("告警数", xDataValue);
        json.put("xData", name);
        json.put("data", xData);
        return json;
    }

    @Override
    public List<JSONObject> analysisSecurityAlarmCount() {
        List<JSONObject> result = new ArrayList<>();
        BigDecimal today = BigDecimal.ZERO;
        BigDecimal yesterday = BigDecimal.ZERO;
        BigDecimal month = BigDecimal.ZERO;
        BigDecimal yesMonth = BigDecimal.ZERO;
        try {
             today = securityApi.countAlarmByTime(DateStrUtil.beginOfToday(), DateStrUtil.endOfToday()).getCheckedData();
             yesterday = securityApi.countAlarmByTime(DateStrUtil.beginOfOffsetDay(-1), DateStrUtil.endOfOffsetDay(-1)).getCheckedData();
             month = securityApi.countAlarmByTime(DateStrUtil.beginOfThisMonth(), DateStrUtil.endOfThisMonth()).getCheckedData();
             yesMonth = securityApi.countAlarmByTime(DateStrUtil.beginOfLastMonth(), DateStrUtil.endOfLastMonth()).getCheckedData();
        }catch (Exception e){
            log.warn("获取设备运行状态失败！错误信息：[{}]", e.getMessage());
        }
        result.add(new JSONObject().set("name", "今日告警")
                .set("value", today)
                .set("unit", "个")
        );
        result.add(new JSONObject().set("name", "环比")
                .set("value", rate(today, yesterday))
                .set("unit", "%"));
        result.add(new JSONObject().set("name", "本月告警")
                .set("value", month)
                .set("unit", "个"));
        result.add(new JSONObject().set("name", "环比")
                .set("value", rate(month, yesMonth))
                .set("unit", "%"));
        return result;
    }

    @Override
    public List<BigDecimal> analysisSecurityAlarmTypeCount() {
        CommonResult<List<Map<String, Object>>> aiAlarmCount = securityApi.analysisSecurityAlarmTypeCount();
        List<Map<String, Object>> checkedData = aiAlarmCount.getCheckedData();
        List<String> name =  Arrays.asList("出入安全告警", "人员安全告警", "作业安全告警", "运输安全告警", "重点设备房告警","设备告警");
        int[] temp = new int[name.size()];
        List<BigDecimal> result = new ArrayList<>(name.size());
        for (Map<String, Object> checkedDatum : checkedData) {
            if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()) != null) {
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(0)) {
                    temp[0] = temp[0] + (int) checkedDatum.get("num");
                }
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(1)) {
                    temp[1] = temp[1] + (int) checkedDatum.get("num");
                }
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(2)) {
                    temp[2] = temp[2] + (int) checkedDatum.get("num");
                }
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(3)) {
                    temp[3] = temp[3] + (int) checkedDatum.get("num");
                }
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(4)) {
                    temp[4] = temp[4] + (int) checkedDatum.get("num");
                }
                if (checkedDatum.get(DictTypeEnum.ORDER_TYPE.getValue()).equals(-1)) {
                    temp[5] = temp[5] + (int) checkedDatum.get("num");
                }
            }
        }
        for (int i : temp) {
            result.add(BigDecimal.valueOf(i));
        }
        return result;
    }

    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if (current.compareTo(BigDecimal.ZERO) > 0) {
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous).multiply(BigDecimal.valueOf(100)).divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}
