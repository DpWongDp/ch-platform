package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.DeviceBimStatisticsFinishRespDTO;
import com.sn.platform.module.assets.api.device.DeviceProductQualityRespDTO;
import com.sn.platform.module.assets.api.device.dto.BimProductProcessReqDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductProcessCountRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductProcessThisWeekRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
@Service
@Slf4j
public class BimProductServiceImpl implements BimProductService{
    @Resource
    private DeviceApi deviceApi;

    @Override
    public List<BigDecimal> getProcessProgressOverview(Integer processType) {
        List<BigDecimal> result  = new ArrayList<>();
        List<BigDecimal> resultTemp  = new ArrayList<>();
        resultTemp = deviceApi.getProcessProgressOverview(new BimProductProcessReqDTO().setProcessType(processType)).getCheckedData();
        for (BigDecimal rate : resultTemp) {
            result.add(rate.multiply(new BigDecimal("100")));
        }
        return result;
    }

    @Override
    public  List<List<Object>> getProcessPlan(Integer processType) {
        List<List<Object>> result = new ArrayList<>();
        List<DeviceProductProcessCountRespDTO> list = null;
        try {
            String beginTime =  DateUtil.beginOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            String endTime = DateUtil.endOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            list = deviceApi.getProcessPlan(new BimProductProcessReqDTO().setProcessType(processType).setBeginTime(beginTime).setEndTime(endTime)).getCheckedData();
        }catch (Exception e){
            list = new ArrayList<>();
        }
        for(DeviceProductProcessCountRespDTO li: list){
            List<Object> objs = new ArrayList<>();
            objs.add(li.getProcessName());
            objs.add(li.getQuantityName());
            objs.add(li.getPlan());
            objs.add(li.getFinish());
            result.add(objs);
        }
        return result;
    }

    @Override
    public BimMultiDimensionVO getSixMonthProcessPlan(Integer processType) {
        BimMultiDimensionVO result = new BimMultiDimensionVO();
        List<DeviceBimStatisticsFinishRespDTO> data = deviceApi.getSixMonthProcessPlan(new BimProductProcessReqDTO().setProcessType(processType)).getCheckedData();
        // xData
        LinkedList<String> xData = data.stream()
                .map(DeviceBimStatisticsFinishRespDTO::getDate)
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> finishList = data.stream()
                .map(DeviceBimStatisticsFinishRespDTO::getFinish)
                .collect(Collectors.toCollection(LinkedList::new));
//        LinkedList<BigDecimal> toFinishList = data.stream()
//                .map(DeviceBimStatisticsFinishRespDTO::getToFinish)
//                .collect(Collectors.toCollection(LinkedList::new));
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("已完成", finishList);
//        chartdata.put("未完成", toFinishList);
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }

    @Override
    public List<JSONObject> getThisWeekProcessProgress(Integer processType) {
        List<JSONObject> result = new ArrayList<>();
        CommonResult<List<DeviceBimStatisticsRespDTO>> day = deviceApi.getThisWeekProcessProgress(new BimProductProcessReqDTO().setProcessType(processType));
        List<DeviceBimStatisticsRespDTO> checkedData = day.getCheckedData();
        for (DeviceBimStatisticsRespDTO checkedDatum : checkedData) {
            if(checkedDatum.getName().equals("已完成")){
                if (checkedDatum.getValue().indexOf(".") > 0) {
                    result.add(new JSONObject().set("name", "已完成")
                            .set("value", checkedDatum.getValue().substring(0,checkedDatum.getValue().indexOf("."))));
                }else {
                    result.add(new JSONObject().set("name", "已完成")
                            .set("value", checkedDatum.getValue()));
                }
            }
            if(checkedDatum.getName().equals("未完成")){
                if ((checkedDatum.getValue().indexOf(".") > 0)) {
                    result.add(new JSONObject().set("name", "未完成")
                            .set("value", checkedDatum.getValue().substring(0,checkedDatum.getValue().indexOf("."))));
                }else {
                    result.add(new JSONObject().set("name", "未完成")
                            .set("value", checkedDatum.getValue()));
                }
            }
        }
        return result;
    }

    @Override
    public List<JSONObject> getWeekVolumeRate(Integer processType) {
        List<JSONObject> result = new ArrayList<>();
        List<DeviceProductQualityRespDTO> data = deviceApi.getWeekVolumeRate(new BimProductProcessReqDTO().setProcessType(processType)).getCheckedData();
        for (DeviceProductQualityRespDTO checkedDatum : data) {
            if (StringUtils.isNotBlank(checkedDatum.getQuantityName())) {
                result.add(new JSONObject().set("x", checkedDatum.getQuantityName())
                        .set("y", new BigDecimal(checkedDatum.getFinishRate()).multiply(new BigDecimal("100"))));
            }
        }
        return result;
    }

    @Override
    public List<JSONObject> getThisWeekProductPlan(Integer processType) {
        List<JSONObject> result = new ArrayList<>();
        CommonResult<List<DeviceProductProcessThisWeekRespDTO>> day = deviceApi.getThisWeekProductPlan(new BimProductProcessReqDTO().setProcessType(processType));
        List<DeviceProductProcessThisWeekRespDTO> checkedData = day.getCheckedData();
        for (DeviceProductProcessThisWeekRespDTO checkedDatum : checkedData) {
            JSONObject temp = new JSONObject();
                temp.set("column1",  checkedDatum.getColumn1());
                temp.set("column2",  checkedDatum.getColumn2());
                temp.set("column3",  checkedDatum.getColumn3());
                temp.set("column4",  checkedDatum.getColumn4());
            result.add(temp);
        }
        return result;
    }

    @Override
    public List<JSONObject> getDetailProcessProgress(Integer processType) {
        List<JSONObject> result = new ArrayList<>();
        CommonResult<List<DeviceBimStatisticsRespDTO>> day = deviceApi.getDetailProcessProgress(new BimProductProcessReqDTO().setProcessType(processType));
        List<DeviceBimStatisticsRespDTO> checkedData = day.getCheckedData();
        for (DeviceBimStatisticsRespDTO checkedDatum : checkedData) {
            if(checkedDatum.getName().equals("在线")){
                result.add(new JSONObject().set("name", "在线")
                        .set("value", checkedDatum.getValue()));
            }
            if(checkedDatum.getName().equals("离线")){
                result.add(new JSONObject().set("name", "离线")
                        .set("value", checkedDatum.getValue()));
            }
            if(checkedDatum.getName().equals("故障")){
                result.add(new JSONObject().set("name", "故障")
                        .set("value", checkedDatum.getValue()));
            }
        }
        return result;
    }

    @Override
    public List<JSONObject> getThisWeekProductPlanDetail(Integer processType) {
        List<JSONObject> result = new ArrayList<>();
        BigDecimal finish = BigDecimal.ZERO;
        BigDecimal toFinish = BigDecimal.ZERO;
        CommonResult<List<DeviceBimStatisticsRespDTO>> day = deviceApi.getThisWeekProcessProgress(new BimProductProcessReqDTO().setProcessType(processType));
        List<DeviceBimStatisticsRespDTO> checkedData = day.getCheckedData();
        for (DeviceBimStatisticsRespDTO checkedDatum : checkedData) {
            String value = null;
            if (checkedDatum.getValue().indexOf(".") > 0) {
                value = checkedDatum.getValue().substring(0,checkedDatum.getValue().indexOf("."));
            }else {
                value = checkedDatum.getValue();
            }
            if(checkedDatum.getName().equals("已完成")){
                result.add(new JSONObject().set("name", "已完成")
                        .set("value", value)
                        .set("unit", "个"));
                finish =  finish.add(new BigDecimal(value));
            }
            if(checkedDatum.getName().equals("未完成")){
                result.add(new JSONObject().set("name", "未完成")
                        .set("value", value)
                        .set("unit", "个"));
                toFinish = toFinish.add(new BigDecimal(value));
            }
        }
        result.add(new JSONObject().set("name", "计划总数")
                .set("value", finish.add(toFinish))
                .set("unit", "个")
        );
        result.add(new JSONObject().set("name", "完成率")
                .set("value", finish.add(toFinish).compareTo(BigDecimal.ZERO)<=0?BigDecimal.ZERO:finish.divide(finish.add(toFinish), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_UP))
                .set("unit", "%"));
        return result;
    }
}
