package com.sn.platform.module.security.service.carrecord;

import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceParkingReqDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ParkingSituationServiceImpl implements ParkingSituationService {

    @Resource
    private CarTrafficAnalysisService carTrafficAnalysisService;

    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private DeviceApi deviceApi;

    private SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private final static String OCCUPATION_OF_PARKING_SPACES = "occupation_of_parking_spaces";

    private final static String PARKING = "parking";

    private final static String SPACE_STATUS = "SPACE_STATUS";

    private final static String OCCUPATION = "占用";

    private final static String CURRENT_OCCUPATION = "当前停车位占用";

    @Override
    public List<Map<String, Object>> getCarTypeTrafficByDateType(String dateType) {
        List<Map<String, Object>> result = Lists.newArrayList();
        if ("day".equals(dateType)) {
            result = carTrafficAnalysisService.getCarTypeTrafficByDay();
        }
        if ("week".equals(dateType)) {
            result = carTrafficAnalysisService.getCarTypeTrafficByWeek();
        }
        if ("month".equals(dateType)) {
            result = carTrafficAnalysisService.getCarTypeTrafficByMonth();
        }
        if ("year".equals(dateType)) {
            result = carTrafficAnalysisService.getCarTypeTrafficByYear();
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> getCarTrafficByDateType(String dateType) {
        List<Map<String, Object>> result = Lists.newArrayList();
        if ("day".equals(dateType)) {
            result = carTrafficAnalysisService.getEntranceByDay(null, null);
        }
        if ("week".equals(dateType)) {
            result = carTrafficAnalysisService.getEntranceByWeek();
        }
        if ("month".equals(dateType)) {
            result = carTrafficAnalysisService.getEntranceByMonth();
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> countCar() {
        DictDataReqDTO dictDataReqDTO=new DictDataReqDTO();
        dictDataReqDTO.setDictType(OCCUPATION_OF_PARKING_SPACES);
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(dictDataReqDTO);
        Integer carport = 0;
        Integer internalCar = 0;
        Integer outnalCar = 0;
        String updateTime = "2024-06-01 10:17:08";
        //统计固定车位占用
        for (DictDataRespDTO dict : dictList.getCheckedData()) {
            if (CURRENT_OCCUPATION.equals(dict.getLabel())) {
                carport = Integer.valueOf(dict.getValue());
                updateTime = sformat.format(dict.getUpdateTime());
            }
        }
        //统计总车位
        DeviceParkingReqDTO deviceVo = new DeviceParkingReqDTO();
        deviceVo.setProductCode(PARKING);
        deviceVo.setAttr(SPACE_STATUS);
        deviceVo.setValue(OCCUPATION);
        CommonResult<Map<String, Object>> mapCommonResult = deviceApi.analysisDeviceRunByStatus(deviceVo);
        Map<String, Object> map = mapCommonResult.getData();
        //统计进出车辆
        List<Map<String, Object>> mapCommonResult1 = countCarInOut(updateTime);
        List<Map<String, Object>> resultlist = new ArrayList<>();
        List<Map<String, Object>> list = mapCommonResult1;
        for (Map<String, Object> objectMap : list) {
            System.out.println(objectMap.containsKey("out"));
            //统计出场车辆
            if (objectMap.containsKey("outnalCar")) {
                outnalCar = Integer.valueOf(objectMap.get("outnalCar").toString());
            }
            //统计入园车辆
            if (objectMap.containsKey("internalCar")) {
                internalCar = Integer.valueOf(objectMap.get("internalCar").toString());
            }
        }
        Map<String, Object> recordsTotalMap = new HashMap<>();
        recordsTotalMap.put("name", "园区总车位");
        int recordsTotal = Integer.parseInt(map.get("recordsTotal").toString());
        recordsTotalMap.put("value", recordsTotal);
        resultlist.add(recordsTotalMap);
        Map<String, Object> recordsMap = new HashMap<>();
        recordsMap.put("name", "当前占用");
        int recordsTotal1 = Integer.valueOf(carport + internalCar - outnalCar > recordsTotal ? 0 : carport + internalCar - outnalCar < 0 ? 0 : carport + internalCar - outnalCar);
        recordsMap.put("value", recordsTotal1);
        resultlist.add(recordsMap);
        Map<String, Object> freeMap = new HashMap<>();
        freeMap.put("name", "当前空闲");
        freeMap.put("value", Math.max(recordsTotal - recordsTotal1, 0));
        resultlist.add(freeMap);
        Map<String, Object> onLineMap = new HashMap<>();
        onLineMap.put("name", "在场车辆");
        onLineMap.put("value", recordsTotal1);
        resultlist.add(onLineMap);
        Map<String, Object> internalMap = new HashMap<>();
        internalMap.put("name", "内部车辆");
        internalMap.put("value", recordsTotal1 - carport);
        resultlist.add(internalMap);
        Map<String, Object> temporaryMap = new HashMap<>();
        temporaryMap.put("name", "临停车辆");
        temporaryMap.put("value", carport);
        resultlist.add(temporaryMap);
        return resultlist;
    }

    private List<Map<String, Object>> countCarInOut(String updateTime) {
        HashMap<String, Object> in=new LinkedHashMap<>();
        in.put("internalCar",   carTrafficAnalysisService.statisticsByTimeAndVehicleOut(0));
        HashMap<String, Object> out=new LinkedHashMap<>();
        out.put("outnalCar", carTrafficAnalysisService.statisticsByTimeAndVehicleOut(1));
        List<Map<String, Object>> list = new ArrayList<>();
        list.add(in);
        list.add(out);
        return list;
    }
}
