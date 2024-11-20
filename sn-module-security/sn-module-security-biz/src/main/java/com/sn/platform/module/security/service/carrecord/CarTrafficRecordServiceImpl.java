package com.sn.platform.module.security.service.carrecord;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.util.echarts.EchartsUtils;
import com.sn.platform.framework.es.doc.CarRecordDocument;
import com.sn.platform.framework.es.mapper.CarRecordDocumentMapper;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.dal.mysql.cartrafficanalysis.CarTrafficAnalysisMapper;
import com.sn.platform.module.security.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author wuZhuoQian
 * @Date 2022/1/10 11:02
 * <p>
 * 人员通行记录管理服务实现类
 */

@Slf4j
@Service
public class CarTrafficRecordServiceImpl implements CarTrafficAnalysisService {


    @Resource
    private CarTrafficAnalysisMapper carTrafficAnalysisDao;
    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("MM-dd");

    private DateTimeFormatter yearFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    private DateTimeFormatter hourFormatter = DateTimeFormatter.ofPattern("HH:00");

    @Resource
    private CarRecordDocumentMapper carRecordDocumentMapper;

    @Resource
    private CarRecordService carRecordService;

    @Override
    public List<Map<String, Object>> getEntranceByMonth() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String endTime = dateTimeFormatter.format(now);
        String startTime = dateTimeFormatter.format(now.minusDays(30));
        List<Map<String, Object>> entranceByMonth = new ArrayList<>();
        entranceByMonth = getCarTrafficCountTime(startTime, endTime, "dd");
//        List<Map<String, Object>> entranceByMonth = carTrafficAnalysisDao.getEntranceByMonth(startTime, endTime);
        for (int i = 0; i < 30; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusDays(i).getDayOfMonth();
            map.put("date", dayFormatter.format(now.minusDays(i)));
            map.put("entering", 0);
            map.put("leaving", 0);
            for (Map<String, Object> objectMap : entranceByMonth) {
                if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                    map.put("entering", objectMap.get("entering"));
                    map.put("leaving", objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    @Override
    public List<HashMap<String, Object>> getCarTrafficByType(String[] internalCarTypes, String[] temporaryCarTypes,String updateTime) {
        try {
            int temporaryCar = 0;
            int internalCar = 0;
            //统计在园区的内部员工数量
            Map<String, Object> totalInternal = carTrafficAnalysisDao.getCarTrafficByType(internalCarTypes,updateTime);
            Map<String, Object> totaltTemporary = carTrafficAnalysisDao.getCarTrafficByType(temporaryCarTypes,updateTime);
            if (CollectionUtil.isNotEmpty(totalInternal)) {
                internalCar = Integer.valueOf(totalInternal.get("entry").toString()) - Integer.valueOf(totalInternal.get("departure").toString()) < 0 ? 0 :
                        Integer.valueOf(totalInternal.get("entry").toString()) - Integer.valueOf(totalInternal.get("departure").toString());
            }
            if (CollectionUtil.isNotEmpty(totaltTemporary)) {
                temporaryCar = Integer.valueOf(totaltTemporary.get("entry").toString()) - Integer.valueOf(totaltTemporary.get("departure").toString()) < 0 ? 0 :
                        Integer.valueOf(totaltTemporary.get("entry").toString()) - Integer.valueOf(totaltTemporary.get("departure").toString());
            }

            List<HashMap<String, Object>> list = new ArrayList<>();
            HashMap<String, Object> inThePark = new HashMap<>();
            inThePark.put("name", "在场车辆");
            inThePark.put("value", internalCar + temporaryCar);
            list.add(inThePark);
            HashMap<String, Object> internal = new HashMap<>();
            internal.put("name", "内部车辆");
            internal.put("value", internalCar);
            list.add(internal);
            HashMap<String, Object> temporary = new HashMap<>();
            temporary.put("name", "临停车辆");
            temporary.put("value", temporaryCar);
            list.add(temporary);

            return list;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Map<String, Object>> getDepartureByMonth(String startTime, String endTime) {
        return carTrafficAnalysisDao.getDepartureByMonth(startTime, endTime);
    }


    @Override
    public List<Map<String, Object>> getEntranceByWeek() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String endTime = dateTimeFormatter.format(now);
        String startTime = dateTimeFormatter.format(now.minusDays(7));
        List<Map<String, Object>> entranceByMonth = new ArrayList<>();
        entranceByMonth = getCarTrafficCountTime(startTime, endTime, "dd");
//        List<Map<String, Object>> entranceByMonth = carTrafficAnalysisDao.getEntranceByMonth(startTime, endTime);
        for (int i = 0; i < 7; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusDays(i).getDayOfMonth();
            map.put("date", dayFormatter.format(now.minusDays(i)));
            map.put("entering", 0);
            map.put("leaving", 0);
            for (Map<String, Object> objectMap : entranceByMonth) {
                if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                    map.put("entering", objectMap.get("entering"));
                    map.put("leaving", objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    @Override
    public List<Map<String, Object>> getDepartureByWeek(String startTime, String endTime) {
        return carTrafficAnalysisDao.getDepartureByWeek(startTime, endTime);
    }


    @Override
    public List<Map<String, Object>> getEntranceByDay(String startTime, String endTime) {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        if (StringUtils.isBlank(startTime)) {
            now = LocalDateTime.now();
            startTime = dateTimeFormatter.format(now.minusDays(1));
        }
        if (StringUtils.isBlank(endTime)) {
            endTime = dateTimeFormatter.format(now);
        }
        List<Map<String, Object>> entranceByMonth = new ArrayList<>();
        entranceByMonth = getCarTrafficCountTime(startTime, endTime, "HH");
//        List<Map<String, Object>> entranceByMonth = carTrafficAnalysisDao.getEntranceByDay(startTime, endTime);
        for (int i = 0; i < 24; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusHours(i).getHour();
            map.put("date", hourFormatter.format(now.minusHours(i)));
            map.put("entering", 0);
            map.put("leaving", 0);
            for (Map<String, Object> objectMap : entranceByMonth) {
                if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                    map.put("entering", objectMap.get("entering"));
                    map.put("leaving", objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    @Override
    public List<Map<String, Object>> getDepartureByDay(String startTime, String endTime) {
        return carTrafficAnalysisDao.getDepartureByDay(startTime, endTime);
    }


    /**
     * 统计今日累计车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    @Override
    public Map<String, Object> getCarTrafficByToday(String startTime, String endTime) {
        return getStatisticsFlowAndLinkRelative(startTime, endTime, DateUtils.DateType.DAY);
    }


    /**
     * 统计本周累计车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    @Override
    public Map<String, Object> statisticsFlowByWeek(String startTime, String endTime) {
        return getStatisticsFlowAndLinkRelative(startTime, endTime, DateUtils.DateType.WEEK);
    }


    /**
     * 统计本月累计车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    @Override
    public Map<String, Object> statisticsFlowByMonth(String startTime, String endTime) {
        return getStatisticsFlowAndLinkRelative(startTime, endTime, DateUtils.DateType.MONTH);
    }


    /**
     * 统计本年累计车流量(环比)
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return
     */
    @Override
    public Map<String, Object> statisticsFlowByYear(String startTime, String endTime) {
        return getStatisticsFlowAndLinkRelative(startTime, endTime, DateUtils.DateType.YEAR);
    }


    /**
     * 获取统计流量和环比
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param dateType  周期类型 如: 昨日，上一周，上一个月，上一年
     * @return
     * @throws ParseException
     */
    @NotNull
    private Map<String, Object> getStatisticsFlowAndLinkRelative(String startTime, String endTime, DateUtils.DateType dateType) {
        try {
            //查询当前周期累积驶入驶出车流量
            int currentPeriodInFlow = carTrafficAnalysisDao.statisticsInFlowByTime(startTime, endTime);
            int currentPeriodOutFlow = carTrafficAnalysisDao.statisticsOutFlowByTime(startTime, endTime);
            //获取上一周期时间
            String lastPeriodStartTime = DateUtils.getPreviousPeriod(startTime, dateType);
            String lastPeriodEndTime = DateUtils.getPreviousPeriod(endTime, dateType);
            //查询上一周期累积驶入驶出车流量
            int lastPeriodInFlow = carTrafficAnalysisDao.statisticsInFlowByTime(lastPeriodStartTime, lastPeriodEndTime);
            int lastPeriodOutFlow = carTrafficAnalysisDao.statisticsOutFlowByTime(lastPeriodStartTime, lastPeriodEndTime);
            HashMap<String, Object> result = new HashMap<>();
            //---设置驶入数据
            result.put("inNum", currentPeriodInFlow);
            //计算环比
            NumberFormat nf = NumberFormat.getPercentInstance();
            nf.setMaximumFractionDigits(2);
            String rate;
            if (lastPeriodInFlow > 0) {
                rate = nf.format(((float) currentPeriodInFlow - (float) lastPeriodInFlow) / (float) lastPeriodInFlow);
                result.put("inRate", rate);
            } else if (lastPeriodInFlow == 0 && currentPeriodInFlow == 0) {
                result.put("inRate", nf.format(0));
            } else {
                result.put("inRate", nf.format(1));
            }

            //---设置驶出数据
            result.put("outNum", currentPeriodOutFlow);
            //计算环比
            String outRate;
            if (lastPeriodOutFlow > 0) {
                outRate = nf.format(((float) currentPeriodOutFlow - (float) lastPeriodOutFlow) / (float) lastPeriodOutFlow);
                result.put("outRate", outRate);
            } else if (lastPeriodOutFlow == 0 && currentPeriodOutFlow == 0) {
                result.put("outRate", nf.format(0));
            } else {
                result.put("outRate", nf.format(1));
            }
            return result;
        } catch (Exception e) {
            log.error("获取车流量统计及环比有误", e);
            throw new RuntimeException(e.getMessage());
        }
    }


    /**
     * 统计当天在园车辆,及在园不同类型车辆数 - 大屏接口
     */
    @Override
    public Map<String, Object> countCarInThePark(String startTime, String endTime) {
        Map<String, Object> map = carTrafficAnalysisDao.countCarInThePark(startTime, endTime);
        return map;
    }

    /**
     * @param startTime
     * @param endTime
     * @return
     */
    @Override
    public Echarts vehicleAccessStatistics(Date startTime, Date endTime, int interval) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startTime);
        int startHour = calendar.get(Calendar.HOUR_OF_DAY);
        Echarts reEcharts;
        List<Map<String, Object>> listIn = carTrafficAnalysisDao.getByDay(startTime, endTime, true, interval);
        List<Map<String, Object>> listOut = carTrafficAnalysisDao.getByDay(startTime, endTime, false, interval);
        Map<String, Object> map = new HashMap<>();
        map.put("IN", "进门");
        map.put("OUT", "出门");
        try {
            int max = 24;
            String[] xData = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
                    "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
            reEcharts = EchartsUtils.ctorECharts(map, listIn, listOut, max, xData, "line");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return reEcharts;
    }


    @Override
    public List<Map<String, Object>> getCarTypeTrafficByDay() {
        try {
            LocalDateTime now = LocalDateTime.now();
            String endTime = dateTimeFormatter.format(now);
            String startTime = dateTimeFormatter.format(now.minusDays(1));

            List<Map<String, Object>> list = new ArrayList<>();
            List<Map<String, Object>> trafficTypeByYear = carTrafficAnalysisDao.getCarTypeTrafficByHour(startTime, endTime);
            for (int i = 0; i < 24; i++) {
                Map<String, Object> map = new HashMap<>();
                int date = now.minusHours(i).getHour();
                map.put("date", hourFormatter.format(now.minusHours(i)));
                map.put("internal", 0);
                map.put("temporary", 0);
                for (Map<String, Object> objectMap : trafficTypeByYear) {
                    if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                        map.put("internal", objectMap.get("internal"));
                        map.put("temporary", objectMap.get("temporary"));
                    }
                }
                list.add(map);
            }
            Collections.reverse(list);
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Map<String, Object>> getCarTypeTrafficByWeek() {
        try {
            LocalDateTime now = LocalDateTime.now();
            String endTime = dateTimeFormatter.format(now);
            String startTime = dateTimeFormatter.format(now.minusDays(7));

            List<Map<String, Object>> list = new ArrayList<>();
            List<Map<String, Object>> trafficTypeByYear = carTrafficAnalysisDao.getCarTypeTrafficByDay(startTime, endTime);
            for (int i = 0; i < 7; i++) {
                Map<String, Object> map = new HashMap<>();
                int date = now.minusDays(i).getDayOfMonth();
                map.put("date", dayFormatter.format(now.minusDays(i)));
                map.put("internal", 0);
                map.put("temporary", 0);
                for (Map<String, Object> objectMap : trafficTypeByYear) {
                    if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                        map.put("internal", objectMap.get("internal"));
                        map.put("temporary", objectMap.get("temporary"));
                    }
                }
                list.add(map);
            }
            Collections.reverse(list);
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Map<String, Object>> getCarTypeTrafficByMonth() {
        try {
            LocalDateTime now = LocalDateTime.now();
            String endTime = dateTimeFormatter.format(now);
            String startTime = dateTimeFormatter.format(now.minusDays(30));

            List<Map<String, Object>> list = new ArrayList<>();
            List<Map<String, Object>> trafficTypeByYear = carTrafficAnalysisDao.getCarTypeTrafficByDay(startTime, endTime);
            for (int i = 0; i < 30; i++) {
                Map<String, Object> map = new HashMap<>();
                int date = now.minusDays(i).getDayOfMonth();
                map.put("date", dayFormatter.format(now.minusDays(i)));
                map.put("internal", 0);
                map.put("temporary", 0);
                for (Map<String, Object> objectMap : trafficTypeByYear) {
                    if (String.valueOf(date).equals(objectMap.get("xDate").toString())) {
                        map.put("internal", objectMap.get("internal"));
                        map.put("temporary", objectMap.get("temporary"));
                    }
                }
                list.add(map);
            }
            Collections.reverse(list);
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<Map<String, Object>> getCarTypeTrafficByYear() {
        try {
            LocalDateTime now = LocalDateTime.now();
            String endTime = dateTimeFormatter.format(now);
            List<Map<String, Object>> list = new ArrayList<>();
            for (int i = 0; i < 12; i++) {
                Map<String, Object> map = new HashMap<>();
                map.put("date", yearFormatter.format(now.minusMonths(i)));
                map.put("internal", 0);
                map.put("temporary", 0);
                LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(now.minusMonths(i).with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(now.minusMonths(i).with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                Map<String, Object> objectMap =carTrafficAnalysisDao.getCarTypeTrafficByMonth(dateTimeFormatter.format(firstDayOfMonth), dateTimeFormatter.format(lastDayOfMonth));
                if (ObjectUtil.isNotEmpty(objectMap)){
                    map.put("internal", objectMap.get("internal"));
                    map.put("temporary", objectMap.get("temporary"));
                }
                list.add(map);
            }
            Collections.reverse(list);
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    @Override
    public int statisticsByTimeAndVehicleOut( int vehicleOut) {
        LocalDateTime now = LocalDateTime.now();
        String startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
        String endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
//        return carTrafficAnalysisDao.statisticsByTimeAndVehicleOut(startTime,endTime,vehicleOut);
        return carRecordService.carTrafficRecordList(new CarRecordPageReqVO().setVehicleOut(vehicleOut), startTime, endTime).size();
    }

    private List<Map<String, Object>> getCarTrafficCountTime(String startTime, String endTime, String format) {
        List<Map<String, Object>> personTrafficByDay = new ArrayList<>();
        List<CarRecordDocument> trafficRecordDocuments = carRecordService.carTrafficRecordList(new CarRecordPageReqVO(), startTime, endTime);
        Map<String, List<CarRecordDocument>> traffic = trafficRecordDocuments.stream().collect(Collectors.groupingBy(tr -> tr.getCrossTime().format(DateTimeFormatter.ofPattern(format))));
        //筛选日期分组
        traffic.forEach((time, dateList) -> {
            Map<String, Object> temp = new HashMap<>();
            temp.put("xDate", time);
            //筛选进出类型分组
            Map<Integer, List<CarRecordDocument>> typeGroup = dateList.stream().collect(Collectors.groupingBy(CarRecordDocument::getVehicleOut));
            typeGroup.forEach((ty, typeList) -> {
                if (ty.equals(0)) {
                    temp.put("leaving", typeList.size());
                }
                if (ty.equals(1)) {
                    temp.put("entering", typeList.size());
                }
            });
            personTrafficByDay.add(temp);
        });
        return personTrafficByDay;
    }

}
