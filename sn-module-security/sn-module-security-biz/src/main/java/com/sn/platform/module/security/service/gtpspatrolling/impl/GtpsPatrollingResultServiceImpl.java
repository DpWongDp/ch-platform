package com.sn.platform.module.security.service.gtpspatrolling.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.util.echarts.EchartsUtils;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.GtpsPatrollingResultReqVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.MaintenanceDeviceVO;
import com.sn.platform.module.security.controller.admin.gtpspatrolling.vo.SecurityAndPatrolCountVO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingResultDO;
import com.sn.platform.module.security.dal.dataobject.gtpspatrolling.GtpsPatrollingRouteDO;
import com.sn.platform.module.security.dal.mysql.gtpspatrolling.GtpsPatrollingResultMapper;
import com.sn.platform.module.security.enums.PatrollingTaskConstarts;
import com.sn.platform.module.security.service.gtpspatrolling.GtpsPatrollingResultService;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@Service
public class GtpsPatrollingResultServiceImpl extends ServiceImpl<GtpsPatrollingResultMapper, GtpsPatrollingResultDO> implements GtpsPatrollingResultService {


    @Resource
    private GtpsPatrollingResultMapper gtpsPatrollingResultMapper;


    @Override
    public PageResult<GtpsPatrollingResultDO> findListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult) {
        return gtpsPatrollingResultMapper.selectPage(gtpsPatrollingResult);
    }

    @Override
    public List<GtpsPatrollingResultDO> findList(GtpsPatrollingResultDO gtpsPatrollingResult) {
        return gtpsPatrollingResultMapper.findList(gtpsPatrollingResult);
    }

    @Override
    public GtpsPatrollingRouteDO getById(String id) {
        return null;
    }

    @Override
    public void insert(GtpsPatrollingResultDO gtpsPatrollingPlan) {
        gtpsPatrollingResultMapper.insert(gtpsPatrollingPlan);
    }

    @Override
    public void update(GtpsPatrollingResultDO gtpsPatrollingPlan) {
        gtpsPatrollingResultMapper.updateById(gtpsPatrollingPlan);
    }

    @Override
    public void delete(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            String[] idArray = ids.split(",");
            List<String> list = Lists.newArrayList();
            list.addAll(Arrays.asList(idArray));
            gtpsPatrollingResultMapper.deleteByIds(list);
        }
    }

    @Override
    public PageResult<GtpsPatrollingResultDO>  findResultListByPage(GtpsPatrollingResultReqVO gtpsPatrollingResult) {
        return gtpsPatrollingResultMapper.selectPage(gtpsPatrollingResult);
    }

    @Override
    public List<Map<String, Object>> countResultStatus(String beginTime, String endTime) {
        List<Map<String, Object>> list = gtpsPatrollingResultMapper.countResultStatus(beginTime, endTime);
        List<Map<String, Object>> arrayList = new ArrayList<>();
        //不及时巡查的状态为 1 2 3
        List<String> noInTimeList = Arrays.asList("1", "2", "3");
        Integer noInTimeCount = 0;  //不准时数量
        Integer inTimeCount = 0;    //准时数量
        Integer forgetCount = 0;    //漏巡数量
        for (Map<String, Object> map : list) {
            String status = String.valueOf(map.get("status"));
            Integer count = Integer.parseInt(String.valueOf(map.get("count")));
            if (noInTimeList.contains(status)) {
                noInTimeCount += count;
            } else if ("0".equals(status)) {
                inTimeCount += count;
            } else {
                forgetCount += count;
            }
        }
        Map<String, Object> resultMap1 = new HashMap<>();
        resultMap1.put("name", "准时");
        resultMap1.put("value", inTimeCount);
        arrayList.add(resultMap1);

        Map<String, Object> resultMap2 = new HashMap<>();
        resultMap2.put("name", "不准时");
        resultMap2.put("value", noInTimeCount);
        arrayList.add(resultMap2);

        Map<String, Object> resultMap3 = new HashMap<>();
        resultMap3.put("name", "漏巡");
        resultMap3.put("value", forgetCount);
        arrayList.add(resultMap3);

        return arrayList;
    }

    @Override
    public List<Map<String, Object>> countResultCountByMonth(String startTime, String endTime) {
        List<Map<String, Object>> list = gtpsPatrollingResultMapper.countResultCountByMonth(startTime, endTime);
        //获取x轴
        List<String> xDaysStr = findDaysStr(startTime, endTime);
        //y轴补0
        Integer[] data = new Integer[xDaysStr.size()];
        for (int i = 0; i < xDaysStr.size(); i++) {
            data[i] = 0;
        }
        //匹配日期 调整y轴数据
        for (int i = 0; i < xDaysStr.size(); i++) {
            int index = i;
            Optional<Map<String, Object>> daysMapOptional = list.stream().filter(e -> xDaysStr.get(index).equals(String.valueOf(e.get("days")))).findFirst();
            if (daysMapOptional.isPresent()) {
                Map<String, Object> map = daysMapOptional.get();
                Integer count = Integer.parseInt(String.valueOf(map.get("count")));
                data[i] = count;
            }
        }
        //返回数据map
        List<Map<String, Object>> result = Lists.newArrayList();
        for (int i = 0; i < xDaysStr.size(); i++) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", xDaysStr.get(i));
            map.put("value", data[i]);
            result.add(map);
        }
        return result;
    }

    @Override
    public Echarts countResultCountByYear(String startTime, String endTime) {
        List<Map<String, Object>> map = gtpsPatrollingResultMapper.countResultCountByYear(startTime, endTime);
        return EchartsUtils.createMonth(map);
    }

    @Override
    public List<Map<String, Object>> countRouteResult(String startTime, String endTime) {
        return gtpsPatrollingResultMapper.countRouteResult(startTime, endTime);
    }

    @Override
    public List<Map<String, Object>> countResultCountBySevenDay(String startTime, String endTime) {
        List<Map<String, Object>> list = gtpsPatrollingResultMapper.countResultCountByDay(startTime, endTime);
        //获取x轴
        List<String> xDaysStr = findDaysStr(startTime, endTime);
        //y轴补0
        Integer[] data = new Integer[xDaysStr.size()];
        for (int i = 0; i < xDaysStr.size(); i++) {
            data[i] = 0;
        }
        //匹配日期 调整y轴数据
        for (int i = 0; i < xDaysStr.size(); i++) {
            int index = i;
            Optional<Map<String, Object>> daysMapOptional = list.stream().filter(e -> xDaysStr.get(index).equals(String.valueOf(e.get("days")))).findFirst();
            if (daysMapOptional.isPresent()) {
                Map<String, Object> map = daysMapOptional.get();
                Integer count = Integer.parseInt(String.valueOf(map.get("count")));
                data[i] = count;
            }
        }
        //返回数据map
        List<Map<String, Object>> result = Lists.newArrayList();
        for (int i = 0; i < xDaysStr.size(); i++) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", xDaysStr.get(i));
            map.put("value", data[i]);
            result.add(map);
        }
        return result;
    }

    @Override
    public SecurityAndPatrolCountVO countResultStatusCountByDate(String startTime, String endTime) {
        SecurityAndPatrolCountVO securityAndPatrolCountVO = new SecurityAndPatrolCountVO();
        List<Map<String, Object>> list = gtpsPatrollingResultMapper.countResultStatus(startTime, endTime);
        List<Map<String, Object>> arrayList = new ArrayList<>();
        //不及时巡查的状态为 1 2 3
        List<String> noInTimeList = Arrays.asList("1", "2", "3");
        Integer noInTimeCount = 0;  //不准时数量
        Integer inTimeCount = 0;    //准时数量
        Integer forgetCount = 0;    //漏巡数量
        Integer total = 0;    //总量
        for (Map<String, Object> map : list) {
            String status = String.valueOf(map.get("status"));
            Integer count = Integer.parseInt(String.valueOf(map.get("count")));
            if (noInTimeList.contains(status)) {
                noInTimeCount += count;
            } else if ("0".equals(status)) {
                inTimeCount += count;
            } else {
                forgetCount += count;
            }
            total += count;
        }
        securityAndPatrolCountVO.setTotal(new BigDecimal(total));
        securityAndPatrolCountVO.setDoneTotal(new BigDecimal(inTimeCount));
        securityAndPatrolCountVO.setNoDealWithTotal(new BigDecimal(forgetCount));
        securityAndPatrolCountVO.setHandleTotal(new BigDecimal(noInTimeCount));
        return securityAndPatrolCountVO;
    }

    @Override
    public List<MaintenanceDeviceVO> countGtpsPatrolByType(CountTypeEnum countType) {
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]");
            throw new IllegalArgumentException("非法统计类型");
        }
        List<MaintenanceDeviceVO> resultList = null;
        List<Map<String, String>> countTimeList = null;
        int capacity;
        Date currentDate = new Date();
        if (CountTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            capacity = 7;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            generateDimensionList(DateUtil.offsetDay(currentDate, 1 - PatrollingTaskConstarts.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (CountTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天)
            capacity = 30;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            generateDimensionList(DateUtil.offsetDay(currentDate, 1 - PatrollingTaskConstarts.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (CountTypeEnum.YEAR.equals(countType)) {
            // 近一年(近12个月)
            capacity = 12;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - PatrollingTaskConstarts.BEFORE_ONE_YEAR_BY_MONTH),
                    countTimeList, DateField.MONTH, countType, 1);
        }

        if (CollUtil.isEmpty(countTimeList)) {
            log.error("非法统计类型: [{}]]");
            throw new IllegalArgumentException("非法统计类型");
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 获取统计数据
        for (Map<String, String> map : countTimeList) {
            String start = map.get(PatrollingTaskConstarts.KEY_START_TIME);
            LocalDateTime localDate = LocalDateTime.parse(start, formatter);
            String startTime = formatter.format(LocalDateTime.of(localDate.toLocalDate(), LocalTime.MIN));
            if (CountTypeEnum.YEAR.equals(countType)) {
                LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(localDate.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                startTime = formatter.format(firstDayOfMonth);
            }
            String end = map.get(PatrollingTaskConstarts.KEY_END_TIME);
            MaintenanceDeviceVO maintenanceDeviceVO = gtpsPatrollingResultMapper.countResultByTime(startTime, end);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MaintenanceDeviceVO(DateUtil.parse(startTime).toDateStr(), BigDecimal.ZERO);
            }
            // 统计维度是年的，则返回到月份即可 2023-05
            this.formatDimension(countType, maintenanceDeviceVO);
            resultList.add(maintenanceDeviceVO);
        }
        return resultList;
    }


    //JAVA 获取时间段内的每一天
    private List<String> findDaysStr(String startTime, String endTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dBegin = null;
        Date dEnd = null;
        try {
            dBegin = sdf.parse(startTime);
            dEnd = sdf.parse(endTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        List<String> daysStrList = new ArrayList<String>();
        daysStrList.add(sdf.format(dBegin));
        Calendar calBegin = Calendar.getInstance();
        calBegin.setTime(dBegin);
        Calendar calEnd = Calendar.getInstance();
        calEnd.setTime(dEnd);
        while (dEnd.after(calBegin.getTime())) {
            calBegin.add(Calendar.DAY_OF_MONTH, 1);
            String dayStr = sdf.format(calBegin.getTime());
            daysStrList.add(dayStr);
        }
        return daysStrList;
    }

    /**
     * <h2>生成统计维度列表</h2>
     *
     * @param currentDate   当前日期
     * @param countTimeList 统计时间列表
     * @param hourOfDay     日期间隔(间隔单位)
     * @param countType     {@link CountTypeEnum} 统计类型枚举
     * @param offset        偏移量(正数代表未来日期，负数代表过去的日期)
     */
    private static void generateDimensionList(DateTime currentDate,
                                              List<Map<String, String>> countTimeList,
                                              DateField hourOfDay,
                                              CountTypeEnum countType,
                                              int offset) {
        DateTime beginDate = currentDate;
        DateTime endDate = DateTime.now();
        while (beginDate.isBeforeOrEquals(endDate)) {
            countTimeList.add(generatorStartAndEndDateMap(beginDate, countType));
            beginDate = beginDate.offset(hourOfDay, offset);
        }
    }

    /**
     * <h2>返回装载开始日期和结果日期的 Map 对象</h2>
     *
     * @param beginDate 开始日期(时间)
     * @return map：{'startTime': 'xxxx', 'endTime': 'xxxxxx'}
     */
    @NotNull
    private static HashMap<String, String> generatorStartAndEndDateMap(DateTime beginDate, CountTypeEnum countType) {
        HashMap<String, String> map = new HashMap<>(2);
        map.put(PatrollingTaskConstarts.KEY_START_TIME, DateUtil.beginOfDay(beginDate.toJdkDate()).toString());
        String endTime = CountTypeEnum.YEAR.equals(countType)
                ? DateUtil.endOfMonth(beginDate.toJdkDate()).toString()
                : DateUtil.endOfDay(beginDate.toJdkDate()).toString();
        map.put(PatrollingTaskConstarts.KEY_END_TIME, endTime);
        return map;
    }

    /**
     * <h2>格式化统计维度</h2>
     * 主要针对年统计维度，2023-06-01 -> 2023-06
     *
     * @param countType           {@link CountTypeEnum} 统计维度枚举类
     * @param maintenanceDeviceVO {@link MaintenanceDeviceVO} 维保设备VO
     */
    private void formatDimension(CountTypeEnum countType, MaintenanceDeviceVO maintenanceDeviceVO) {
        if (CountTypeEnum.YEAR.equals(countType)) {
            maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 7));
        }
    }
}
