package com.sn.platform.module.assets.service.eventalarm;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmChildTypeRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmStatisticsRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmTrendAlarmRespVO;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.assets.dal.mysql.eventalarm.EventAlarmMapper;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.EventAlarmChildTypeRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityDeviceAlarmDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EventDeviceAlarmServiceImpl  implements EventDeviceAlarmService{

    @Resource
    private EventAlarmMapper eventAlarmMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private SecurityApi securityApi;

    @Override
    public List<EventAlarmChildTypeRespVO> statisticalAlarmTypes(String dateType, String deviceCode) {
        LocalDateTime now =LocalDateTime.now();
        LocalDateTime firstDate = null;
        LocalDateTime lastDate = null;
        if (DateTypeEnum.DAY.getValue().equals(dateType)){
            // 获取当前月第一天及最后一天
            firstDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
            lastDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        } else if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
            // 周一
            LocalDate monday = LocalDate.from(now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
            firstDate=LocalDateTime.of(monday,LocalTime.MIN);
            // 周日
            LocalDate sunday = LocalDate.from(now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
            lastDate=LocalDateTime.of(sunday,LocalTime.MIN);

        }else if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
            // 获取当前月第一天及最后一天
            firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
            lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
        }else if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
            // 获取今年第一天及最后一天
            firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
            lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);

        }
        SecurityDeviceAlarmDTO securityDeviceAlarmDTO=new SecurityDeviceAlarmDTO();
        securityDeviceAlarmDTO.setStartTime(firstDate);
        securityDeviceAlarmDTO.setEndTime(lastDate);
        securityDeviceAlarmDTO.setDeviceCode(deviceCode);
        CommonResult<List<EventAlarmChildTypeRespDTO>> result = securityApi.countMapByChildType(securityDeviceAlarmDTO);
        List<EventAlarmChildTypeRespVO> list= DeviceConvert.INSTANCE.convertChildTypeRespDTO(result.getData());
        return list;
    }

    @Override
    public EventAlarmTrendAlarmRespVO trendAlarmChart(String dateType, String deviceCode) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        Map result=new HashMap();
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }
        List<String> dateList=new ArrayList<>();
        List<String> timeList=new ArrayList<>();
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<Map<String, String>> countTimeList = new ArrayList<>();
        int capacity;
        Date currentDate = new Date();
        //先去查询数据的类型
        LocalDateTime firstTime=null;
        LocalDateTime lastTime=null;
        LocalDateTime now=LocalDateTime.now();
        Date startTime;
        Date endTime;
        Date thisDate = new Date();
        switch (countType) {
            case WEEK:
                startTime = DateUtil.beginOfWeek(new Date());
                endTime = DateUtil.endOfWeek(new Date());
                Date weekTime = startTime;
                // 周一
                LocalDate monday = LocalDate.from(now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
                firstTime=LocalDateTime.of(monday,LocalTime.MIN);
                // 周日
                LocalDate sunday = LocalDate.from(now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
                lastTime=LocalDateTime.of(sunday,LocalTime.MIN);
                do {
                    // 这天的最后
                    Date endDay = DateUtil.endOfDay(weekTime);
                    timeList.add(DateUtil.format(weekTime, "yyyy-MM-dd"));
                    // 未来时间置为空
                    if(thisDate.compareTo(weekTime) >= 0 && thisDate.compareTo(endDay) <= 0){
                        endDay = thisDate;
                    }else if (thisDate.compareTo(weekTime) <= 0){
                        //加一天
                        weekTime = DateUtil.offsetDay(weekTime, 1);
                        continue;
                    }

                    //加一天
                    weekTime = DateUtil.offsetDay(weekTime, 1);
                } while (weekTime.compareTo(endTime) <= 0);
                break;
            case MONTH:
                startTime = DateUtil.beginOfMonth(new Date());
                endTime = DateUtil.endOfMonth(new Date());
                Date monthTime = startTime;
                firstTime = LocalDateTime.of(LocalDate.from(now .with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                lastTime = LocalDateTime.of(LocalDate.from(now .with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                do {
                    // 这天的最后
                    Date endDay = DateUtil.endOfDay(monthTime);
                    timeList.add(DateUtil.format(monthTime, "yyyy-MM-dd"));
                    // 未来时间置为空
                    if(thisDate.compareTo(monthTime) >= 0 && thisDate.compareTo(endDay) <= 0){
                        endDay = thisDate;
                    }else if (thisDate.compareTo(monthTime) <= 0){
                        //加一天
                        monthTime = DateUtil.offsetDay(monthTime, 1);
                        continue;
                    }
                    //加一天
                    monthTime = DateUtil.offsetDay(monthTime, 1);
                } while (monthTime.compareTo(endTime) <= 0);
                break;
            case YEAR:
                startTime = DateUtil.beginOfYear(new Date());
                endTime = DateUtil.endOfYear(new Date());
                Date yearTime = startTime;
                firstTime = LocalDateTime.of(LocalDate.from(now .with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
                lastTime = LocalDateTime.of(LocalDate.from(now .with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
                do {
                    // 这月的最后
                    Date endMonth = DateUtil.endOfMonth(yearTime);
                    timeList.add(DateUtil.format(yearTime, "yyyy-MM"));
                    // 未来时间置为空
                    if(thisDate.compareTo(yearTime) >= 0 && thisDate.compareTo(endMonth) <= 0){
                        endMonth = thisDate;
                    }else if (thisDate.compareTo(yearTime) <= 0){
                        //加一个月
                        yearTime = DateUtil.offsetMonth(yearTime, 1);
                        continue;
                    }

                    //加一个月
                    yearTime = DateUtil.offsetMonth(yearTime, 1);
                } while (yearTime.compareTo(endTime) <= 0);
                break;
            case DAY:

                startTime = DateUtil.beginOfDay(new Date());
                endTime = DateUtil.endOfDay(new Date());
                Date dayTime = startTime;
                firstTime=LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
                lastTime=LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
                do {
                    // 这个小时的最后
                    Date endHour = DateUtil.endOfHour(dayTime);
                    timeList.add(DateUtil.format(dayTime, "HH:mm:ss"));
                    // 未来时间置为空
                    if(thisDate.compareTo(dayTime) >= 0 && thisDate.compareTo(endHour) <= 0){
                        endHour = thisDate;
                    }else if (thisDate.compareTo(dayTime) <= 0){
                        //加一个小时
                        dayTime = DateUtil.offsetHour(dayTime, 1);
                        continue;
                    }
                    //加一个小时
                    dayTime = DateUtil.offsetHour(dayTime, 1);
                } while (dayTime.compareTo(endTime) <= 0);
                break;
            default:
                break;
        }
        Duration duration = Duration.between(firstTime, lastTime); // 获取两个时间点之间的持续时间
        long daysBetween=1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toHours()+1; // 转换为天数
        }else if (DateTypeEnum.WEEK.equals(countType)||DateTypeEnum.MONTH.equals(countType)){
            daysBetween = duration.toDays()+1; // 转换为天数
        }else{
           daysBetween=12;
        }
        SecurityDeviceAlarmDTO securityDeviceAlarmDTO=new SecurityDeviceAlarmDTO();
        securityDeviceAlarmDTO.setStartTime(firstTime);
        securityDeviceAlarmDTO.setEndTime(lastTime);
        securityDeviceAlarmDTO.setDeviceCode(deviceCode);
        List<String> childTypeList=securityApi.countChildTypeByDevice(securityDeviceAlarmDTO).getData();
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime start=null;
        LocalDateTime end=null;

        if (childTypeList.size()>0){
            for (String type: childTypeList) {
                Map maps=new HashMap();
                List<Long> list=new ArrayList<>();
                for (int d=0;d<daysBetween;d++){
                    if (DateTypeEnum.DAY.equals(countType)) {
                        start = firstTime.plusHours(d);
                        end =   firstTime.plusHours(d+1);
                        dateList.add(dateTimeFormatter.format(start));
                    }else if (DateTypeEnum.WEEK.equals(countType)||DateTypeEnum.MONTH.equals(countType)){
                        start = firstTime.plusDays(d);
                        end =   firstTime.plusDays(d+1);
                       dateList.add(dateTimeFormatter.format(start).substring(0,10));
                    }else{
                        start = firstTime.plusMonths(d);
                        dateList.add(dateTimeFormatter.format(start).substring(0,7));
                        end   = firstTime.plusMonths(d+1);
                    }
                    SecurityDeviceAlarmDTO alarmDTO=new SecurityDeviceAlarmDTO();
                    alarmDTO.setDeviceCode(deviceCode);
                    alarmDTO.setStartTime(start);
                    alarmDTO.setEndTime(end);
                    alarmDTO.setDeAlarmType(type);
                    list.add(securityApi.countAlarmByTimeAndDeviceCode(alarmDTO).getData());
                }
                    maps.put(type,list);
                    resultList.add(maps);
            }
        }
        List<String> collect = dateList.stream()
                .distinct()
                .collect(Collectors.toList());
        EventAlarmTrendAlarmRespVO trendAlarmRespVO=new EventAlarmTrendAlarmRespVO();
        trendAlarmRespVO.setDate(timeList);
        trendAlarmRespVO.setList(resultList);
        // 获取统计数据
        return trendAlarmRespVO;
    }

    @Override
    public List<EventAlarmStatisticsRespVO> alarmStatistics(String deviceCode) {
        List<String> list=this.data();
        List<EventAlarmStatisticsRespVO> mapList=new ArrayList<>();
        for (String dateType: list) {
            LocalDateTime now =LocalDateTime.now();
            LocalDateTime firstDate = null;
            LocalDateTime lastDate = null;
            LocalDateTime yesterStartTime=null;
            LocalDateTime yesterEndTime=null;
            LambdaQueryWrapper<EventAlarmDO> lqwYester= Wrappers.lambdaQuery();
            lqwYester.eq(true,EventAlarmDO::getDeviceCode,deviceCode);
            if (DateTypeEnum.DAY.getValue().equals(dateType)){
                // 获取当前月第一天及最后一天
                firstDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
                lastDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
                yesterStartTime = firstDate.minusDays(1);
                yesterEndTime=lastDate.minusDays(1);
            } else if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
                // 周一
                LocalDate monday = LocalDate.from(now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
                firstDate=LocalDateTime.of(monday,LocalTime.MIN);
                // 周日
                LocalDate sunday = LocalDate.from(now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
                lastDate=LocalDateTime.of(sunday,LocalTime.MIN);
                yesterStartTime = firstDate.minusWeeks(1);
                yesterEndTime=lastDate.minusWeeks(1);
            }else if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
                // 获取当前月第一天及最后一天
                firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                yesterStartTime = firstDate.minusMonths(1);
                yesterEndTime=lastDate.minusMonths(1);
            }else if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                // 获取今年第一天及最后一天
                firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
                lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
                yesterStartTime = firstDate.minusYears(1);
                yesterEndTime=lastDate.minusYears(1);
            }
            EventAlarmStatisticsRespVO respVO=new EventAlarmStatisticsRespVO();
            respVO.setType(dateType);
            SecurityDeviceAlarmDTO securityDeviceAlarmDTO=new SecurityDeviceAlarmDTO();
            securityDeviceAlarmDTO.setDeviceCode(deviceCode);
            securityDeviceAlarmDTO.setStartTime(firstDate);
            securityDeviceAlarmDTO.setEndTime(lastDate);
            respVO.setTotal(securityApi.countAlarmByTimeAndDeviceCode(securityDeviceAlarmDTO).getData());
            SecurityDeviceAlarmDTO yesterDeviceAlarmDTO=new SecurityDeviceAlarmDTO();
            yesterDeviceAlarmDTO.setDeviceCode(deviceCode);
            yesterDeviceAlarmDTO.setStartTime(yesterStartTime);
            yesterDeviceAlarmDTO.setEndTime(yesterEndTime);
            respVO.setYesterTotal(securityApi.countAlarmByTimeAndDeviceCode(yesterDeviceAlarmDTO).getData());
            mapList.add(respVO);
        }
        return mapList;
    }
    public List data(){
        List<String> list=new ArrayList<>();
        list.add(DateTypeEnum.DAY.getValue());
        list.add(DateTypeEnum.WEEK.getValue());
        list.add(DateTypeEnum.MONTH.getValue());
        list.add(DateTypeEnum.YEAR.getValue());
        return list;
    }
}
