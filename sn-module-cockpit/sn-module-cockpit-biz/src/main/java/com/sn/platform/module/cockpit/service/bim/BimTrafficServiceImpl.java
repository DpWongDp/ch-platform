package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordDataRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
@Service
@Slf4j
public class BimTrafficServiceImpl implements BimTrafficService{

    @Resource
    private SecurityApi securityApi;

    @Override
    public List<JSONObject> getPersonNumCount() {
        List<JSONObject> result = new ArrayList<>();
        //获取今日在厂情况
        Map<String, Object> params = new HashMap<>();
        params.put(DateStrUtil.START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -6)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        params.put(DateStrUtil.END_TIME_STR, DateUtil.format(DateUtil.endOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, 0)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        CommonResult<List<Map<String, Object>>> passSeven = securityApi.getTrafficStatisticsByTime(params);
        List<Map<String, Object>> passSevenCheckedData = passSeven.getCheckedData();
        params = new HashMap<>();
        params.put(DateStrUtil.START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -7)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        params.put(DateStrUtil.END_TIME_STR, DateUtil.format(DateUtil.endOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        CommonResult<List<Map<String, Object>>> passEight = securityApi.getTrafficStatisticsByTime(params);
        List<Map<String, Object>> passEightCheckedData = passEight.getCheckedData();
        //获取今日进出情况
        params = new HashMap<>();
        params.put(DateStrUtil.START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, 0)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        params.put(DateStrUtil.END_TIME_STR, DateUtil.format(DateUtil.endOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, 0)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        CommonResult<List<Map<String, Object>>> today = securityApi.getTrafficStatisticsByTime(params);
        //获取昨日进出情况
        params = new HashMap<>();
        params.put(DateStrUtil.START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        params.put(DateStrUtil.END_TIME_STR, DateUtil.format(DateUtil.endOfDay(DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1)), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        CommonResult<List<Map<String, Object>>> yesterday = securityApi.getTrafficStatisticsByTime(params);
        List<Map<String, Object>> todayCheckedData = today.getCheckedData();
        List<Map<String, Object>> yesterdayCheckedData = yesterday.getCheckedData();
        //今日进厂
        BigDecimal todayInNum = BigDecimal.ZERO;
        //今日离厂
        BigDecimal todayOutNum = BigDecimal.ZERO;
        //昨日进厂
        BigDecimal yesterdayInNum = BigDecimal.ZERO;
        //昨日离厂
        BigDecimal yesterdayOutNum = BigDecimal.ZERO;
        //今日在厂
        BigDecimal totalNum;
        //昨日在厂
        BigDecimal yesterdayTotalNum;
        //今日累计进厂
        BigDecimal todayTotalInNum = BigDecimal.ZERO;
        //今日累计离厂
        BigDecimal todayTotalOutNum = BigDecimal.ZERO;
        //昨日累计进厂
        BigDecimal yesterdayTotalInNum = BigDecimal.ZERO;
        //昨日累计离厂
        BigDecimal yesterdayTotalOutNum = BigDecimal.ZERO;
        for (Map<String, Object> checkedDatum : todayCheckedData) {
            if (checkedDatum.get("name").equals("进厂")) {
                todayInNum = new BigDecimal(checkedDatum.get("value").toString());
            }
            if (checkedDatum.get("name").equals("离厂")) {
                todayOutNum = new BigDecimal(checkedDatum.get("value").toString());
            }
        }
        for (Map<String, Object> yestCheck : yesterdayCheckedData) {
            if (yestCheck.get("name").equals("进厂")) {
                yesterdayInNum = new BigDecimal(yestCheck.get("value").toString());
            }
            if (yestCheck.get("name").equals("离厂")) {
                yesterdayOutNum = new BigDecimal(yestCheck.get("value").toString());
            }
        }
        for (Map<String, Object> yestCheck : passSevenCheckedData) {
            if (yestCheck.get("name").equals("进厂")) {
                todayTotalInNum = new BigDecimal(yestCheck.get("value").toString());
            }
            if (yestCheck.get("name").equals("离厂")) {
                todayTotalOutNum = new BigDecimal(yestCheck.get("value").toString());
            }
        }
        for (Map<String, Object> yestCheck : passEightCheckedData) {
            if (yestCheck.get("name").equals("进厂")) {
                yesterdayTotalInNum = new BigDecimal(yestCheck.get("value").toString());
            }
            if (yestCheck.get("name").equals("离厂")) {
                yesterdayTotalOutNum = new BigDecimal(yestCheck.get("value").toString());
            }
        }
        totalNum = todayTotalInNum.subtract(todayTotalOutNum);
        yesterdayTotalNum = yesterdayTotalInNum.subtract(yesterdayTotalOutNum);
        result.add(new JSONObject().set("name", "今日进厂")
                .set("value", todayInNum)
                .set("unit", "人次"));
        result.add(new JSONObject().set("name", "环比")
                .set("value", rate(todayInNum, yesterdayInNum))
                .set("unit", "%"));
        result.add(new JSONObject().set("name", "今日出厂")
                .set("value", todayOutNum)
                .set("unit", "人次"));
        result.add(new JSONObject().set("name", "环比")
                .set("value", rate(todayOutNum, yesterdayOutNum))
                .set("unit", "%"));
        result.add(new JSONObject().set("name", "今日在厂")
                .set("value", totalNum)
                .set("unit", "人"));
        result.add(new JSONObject().set("name", "环比")
                .set("value", rate(totalNum, yesterdayTotalNum))
                .set("unit", "%"));
        return result;
    }

    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if(current.compareTo(BigDecimal.ZERO) > 0){
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public BimMultiDimensionVO getPersonNumCountDay() {
        BimMultiDimensionVO result = new BimMultiDimensionVO();
        CommonResult<List<Map<String, Object>>> record =  securityApi.getPersonNumCountDay();
        List<Map<String, Object>> checkedData = record.getCheckedData();
        // xData
        LinkedList<String> xData = checkedData.stream()
                .map(e -> e.get("date").toString())
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> inList = checkedData.stream()
                .map(e -> new BigDecimal(e.get("entering").toString()))
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> outList = checkedData.stream()
                .map(e -> new BigDecimal(e.get("leaving").toString()))
                .collect(Collectors.toCollection(LinkedList::new));
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("进厂人次", inList);
        chartdata.put("出厂人次", outList);
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }

    @Override
    public List<SecurityTrafficRecordDataRespDTO> getPersonAcrossRecord() {
        CommonResult<SecurityTrafficRecordRespDTO> trafficRecord = securityApi.getTrafficRecord();
        return trafficRecord.getCheckedData().getData();
    }

    @Override
    public List<JSONObject> getParkingManager() {
        List<JSONObject> result = new ArrayList<>();
        CommonResult<List<Map<String, Object>>> day = securityApi.getCarPersonNumCountDay();
        List<Map<String, Object>> checkedData = day.getCheckedData();
        for (Map<String, Object> checkedDatum : checkedData) {
            if(checkedDatum.get("name").equals("当前空闲")){
                result.add(new JSONObject().set("name", "占用车位")
                        .set("value", checkedDatum.get("value")));
            }
            if(checkedDatum.get("name").equals("当前占用")){
                result.add(new JSONObject().set("name", "剩余车位")
                        .set("value", checkedDatum.get("value")));
            }
        }
        return result;
    }

    @Override
    public BimMultiDimensionVO getCarNumCountDay() {
        BimMultiDimensionVO result = new BimMultiDimensionVO();
        CommonResult<List<Map<String, Object>>> record =  securityApi.getCarTrafficStatisticsByTime("day");
        List<Map<String, Object>> checkedData = record.getCheckedData();
        // xData
        LinkedList<String> xData = checkedData.stream()
                .map(e -> e.get("date").toString())
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> inList = checkedData.stream()
                .map(e -> new BigDecimal(e.get("entering").toString()))
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> outList = checkedData.stream()
                .map(e -> new BigDecimal(e.get("leaving").toString()))
                .collect(Collectors.toCollection(LinkedList::new));
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("进厂车次", inList);
        chartdata.put("出厂车次", outList);
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }

    @Override
    public List<SecurityTrafficRecordDataRespDTO> getCarAcrossRecord() {
        CommonResult<List<SecurityTrafficRecordDataRespDTO>> trafficRecord = securityApi.getCarTrafficRecord();
        return trafficRecord.getCheckedData();
    }
}
