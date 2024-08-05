package com.sn.platform.module.event.service.centerorder;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.emergency.api.emergency.EmergencyApi;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.controller.admin.centerorder.vo.*;
import com.sn.platform.module.event.convert.centerorder.CenterOrderConvert;
import com.sn.platform.module.event.dal.dataobject.centerorder.CenterOrderDO;
import com.sn.platform.module.event.dal.mysql.centerorder.CenterOrderMapper;
import com.sn.platform.module.event.enums.event.*;
import com.sn.platform.module.event.mq.producer.event.EventBusinessProducer;
import com.sn.platform.module.risk.api.casualphoto.CasualPhotoApi;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoRespDTO;
import com.sn.platform.module.risk.api.inspectrecord.InspectRecordApi;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordRespDTO;
import com.sn.platform.module.risk.api.vulnerabilityhandling.VulnerabilityHandlingApi;
import com.sn.platform.module.risk.api.vulnerabilityhandling.dto.VulnerabilityHandingRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmRespDTO;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.event.enums.ErrorCodeConstants.CENTER_ORDER_NOT_EXISTS;

/**
 * 事件中心 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
@Slf4j
public class CenterOrderServiceImpl implements CenterOrderService {
    @Resource
    private CenterOrderMapper centerOrderMapper;
    
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    
    @Value("${alarm.user}")
    private Integer userId;
    
    @Resource
    private CasualPhotoApi casualPhotoApi;
    @Resource
    private VulnerabilityHandlingApi vulnerabilityHandlingApi;
    @Resource
    private InspectRecordApi inspectRecordApi;
    @Resource
    private DictDataApi dictDataApi;
    private static String NO_DEAL = "未处理";
    
    @Resource
    private EmergencyApi emergencyApi;
    @Resource
    private SecurityApi securityApi;
    
    @Resource
    private EventBusinessProducer eventBusinessProducer;
    
    @Override
    public String createCenterOrder(CenterOrderCreateReqVO createReqVO) {
        // 插入
        CenterOrderDO centerOrder = CenterOrderConvert.INSTANCE.convert(createReqVO);
        centerOrder.setId(IdGenerator.getGeneratorId());
        centerOrderMapper.insert(centerOrder);
        // 返回
        return centerOrder.getId();
    }
    
    @Override
    public void updateCenterOrder(CenterOrderUpdateReqVO updateReqVO) {
        // 校验存在
        validateCenterOrderExists(updateReqVO.getId());
        // 更新
        CenterOrderDO updateObj = CenterOrderConvert.INSTANCE.convert(updateReqVO);
        centerOrderMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteCenterOrder(String id) {
        // 校验存在
        validateCenterOrderExists(id);
        // 删除
        centerOrderMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private CenterOrderDO validateCenterOrderExists(String id) {
        CenterOrderDO result = centerOrderMapper.selectById(id);
        if (result == null) {
            throw exception(CENTER_ORDER_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchCenterOrder(Set<String> ids) {
        // 校验存在
        validateCenterOrderExists(ids);
        // 删除
        centerOrderMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<CenterOrderDO> validateCenterOrderExists(Set<String> ids) {
        List<CenterOrderDO> resultList = centerOrderMapper.selectList(CenterOrderDO::getId, ids);
        Set<String> idResult = resultList.stream().map(CenterOrderDO::getId).collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(CENTER_ORDER_NOT_EXISTS.getCode(), CENTER_ORDER_NOT_EXISTS.getMsg().concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public CenterOrderDO getCenterOrder(String id) {
        return centerOrderMapper.selectById(id);
    }
    
    @Override
    public List<CenterOrderDO> getCenterOrderList(Collection<String> ids) {
        return centerOrderMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<CenterOrderDO> getCenterOrderPage(CenterOrderPageReqVO pageReqVO) {
        return centerOrderMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<CenterOrderDO> getCenterOrderList(CenterOrderExportReqVO exportReqVO) {
        return centerOrderMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<Map<String, Object>> statisticsCountEventDate(Long userId, String dateType) {
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusMonths(1);
        List<Map<String, Object>> countTimeList = new ArrayList<>();
        int type = DateTypeEnum.WEEK.getType();
        // 默认近七天统计
        if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
            startTime = endTime.minusMonths(1).plusDays(1);
            type = DateTypeEnum.MONTH.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
            startTime = endTime.minusYears(1).plusMonths(1);
            type = DateTypeEnum.YEAR.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.MONTH.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
            startTime = endTime.minusWeeks(1).plusDays(1);
            type = DateTypeEnum.WEEK.getType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        List<Map<String, Object>> te = centerOrderMapper.statisticsEventByDateCount(type, null, startTime, endTime, EventStatusEnum.FIN.getValue().toString());
        return ObtainStatisticalResults(countTimeList, te);
    }
    
    private List<Map<String, Object>> ObtainStatisticalResults(List<Map<String, Object>> zero, List<Map<String, Object>> notZero) {
        List<Map<String, Object>> result = new ArrayList<>();
        if (zero.size() > 0) {
            zero.forEach(time -> {
                Map<String, Object> te1 = new HashMap<>();
                te1.put("name", time.get(DateStrUtil.START_TIME_STR));
                te1.put("value", BigDecimal.ZERO);
                if (notZero.size() > 0) {
                    notZero.forEach(t -> {
                        if (t.get("name").toString().equals(time.get(DateStrUtil.START_TIME_STR))) {
                            te1.put("value", t.get("value"));
                        }
                    });
                }
                result.add(te1);
            });
        }
        return result;
    }
    
    /**
     * 统计近日，月，年事件类型统计
     */
    @Override
    public List<Map<String, Object>> statisticsEventTypeByDate(Long userId, String startTime, String endTime, String statusCodes) {
        return centerOrderMapper.statisticsEventTypeByDate(userId, startTime, endTime, statusCodes);
    }
    
    
    /**
     * 统计近日，月，年事件状态统计
     */
    @Override
    public List<Map<String, Object>> statisticsEventByDate(Long userId, String startTime, String endTime, Integer eventType) {
        return centerOrderMapper.statisticsEventByDate(userId, startTime, endTime, eventType);
    }
    
    @Override
    public CenterOrderCounterVO toDoEventCount() {
        CenterOrderCounterVO result = new CenterOrderCounterVO();
        // 我的事件总览: 日、周
        Map<String, String> mapBeforeYesterday = generateDateSpan(CountTypeEnum.DAY);
        Map<String, String> mapBeforePrevWeek = generateDateSpan(CountTypeEnum.WEEK);
        
        Map<String, String> mapYesterday = generateYesterday();
        Map<String, String> mapPrevWeek = generatePreviousWeek();
        // 当天事件数
        BigDecimal totalBeforeYesterday = countTotalByTimeSpan(mapBeforeYesterday.get(DateStrUtil.START_TIME_STR), mapBeforeYesterday.get(DateStrUtil.END_TIME_STR), EventStatusEnum.PENDING.getValue().toString(), null);
        // 昨天事件数
        BigDecimal totalYesterday = countTotalByTimeSpan(mapYesterday.get(DateStrUtil.START_TIME_STR), mapYesterday.get(DateStrUtil.END_TIME_STR), EventStatusEnum.PENDING.getValue().toString(), null);
        // 上上周事件数
        BigDecimal totalBeforePrevWeek = countTotalByTimeSpan(mapBeforePrevWeek.get(DateStrUtil.START_TIME_STR), mapBeforePrevWeek.get(DateStrUtil.END_TIME_STR), EventStatusEnum.PENDING.getValue().toString(), null);
        // 上周事件数
        BigDecimal totalPrevWeek = countTotalByTimeSpan(mapPrevWeek.get(DateStrUtil.START_TIME_STR), mapPrevWeek.get(DateStrUtil.END_TIME_STR), EventStatusEnum.PENDING.getValue().toString(), null);
        // 待处理总数
        BigDecimal total = countTotalByTimeSpan(null, null, EventStatusEnum.PENDING.getValue().toString(), null);
        // 日均处理数
        BigDecimal avgTotal = selectAvgByDay(EventStatusEnum.PENDING.getValue().toString());
        final DecimalFormat decimalFormat = new DecimalFormat("#.##");
        
        // 当天环比
        result.setDayOverRate(decimalFormat.format(rate(totalYesterday, totalBeforeYesterday)));
        // 本周环比
        result.setWeekOverRate(decimalFormat.format(rate(totalPrevWeek, totalBeforePrevWeek)));
        // 总数
        result.setTotal(String.valueOf(total));
        // 日均处理数
        result.setAvgCount(String.valueOf(avgTotal));
        return result;
    }
    
    @Override
    public BigDecimal countTotalByTimeSpan(String startTime, String endTime, String statusCodes, Integer eventType) {
        return centerOrderMapper.selectTotalByTimeSpan(startTime, endTime, statusCodes, eventType);
    }
    
    
    /**
     * <h2>获取日期间隔</h2>
     * 目前只支持：当日，当月，当年
     *
     * @param countTypeEnum 分析统计类型
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private static Map<String, String> generateDateSpan(CountTypeEnum countTypeEnum) {
        Map<String, String> dateSpanMap = new HashMap<>(2);
        if (CountTypeEnum.DAY.equals(countTypeEnum)) {
            // 按日
            DateTime beforeYesterday = DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -2);
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateUtil.beginOfDay(beforeYesterday.toJdkDate()).toString());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateUtil.endOfDay(beforeYesterday.toJdkDate()).toString());
        } else if (CountTypeEnum.MONTH.equals(countTypeEnum)) {
            // 按月
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfThisMonth());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else if (CountTypeEnum.YEAR.equals(countTypeEnum)) {
            // 按年
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfThisYear());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfToday());
        } else if (CountTypeEnum.WEEK.equals(countTypeEnum)) {
            // 按周
            dateSpanMap.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfPrevLastWeek());
            dateSpanMap.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfPrevLastWeek());
        } else {
            throw exception("统计维度异常");
        }
        return dateSpanMap;
    }
    
    /**
     * <h2>获取昨天到昨天</h2>
     *
     * @return 如：{'startTime': '2023-06-30 10:15:59', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private Map<String, String> generateYesterday() {
        Map<String, String> map = new HashMap<>(2);
        DateTime yesterday = DateUtil.offset(new Date(), DateField.DAY_OF_YEAR, -1);
        map.put(DateStrUtil.START_TIME_STR, DateUtil.beginOfDay(yesterday.toJdkDate()).toString());
        // 昨天
        map.put(DateStrUtil.END_TIME_STR, DateUtil.endOfDay(yesterday.toJdkDate()).toString());
        return map;
    }
    
    /**
     * <h2>获取上周到上周当天的时间戳</h2>
     *
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private static Map<String, String> generatePreviousWeek() {
        Map<String, String> map = new HashMap<>(2);
        map.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfLastWeek());
        // 去年今天
        map.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfLastWeek());
        return map;
    }
    
    /**
     * <h2>获取上月到上月当天的时间戳</h2>
     *
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private Map<String, String> generatePreviousMonth() {
        Map<String, String> map = new HashMap<>(2);
        map.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfLastMonth());
        // 去年今天
        map.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfLastMonth());
        return map;
    }
    
    /**
     * <h2>获取上年到上年当天的时间戳</h2>
     *
     * @return 如：{'startTime': '2023-01-01 00:00:00', 'endTime': '2023-07-01 10:15:59'}
     */
    @NotNull
    private Map<String, String> generatePreviousYear() {
        Map<String, String> map = new HashMap<>(2);
        map.put(DateStrUtil.START_TIME_STR, DateStrUtil.beginOfLastYear());
        map.put(DateStrUtil.END_TIME_STR, DateStrUtil.endOfLastYear());
        return map;
    }
    
    /**
     * <h2>环比/同比计算逻辑</h2>
     * <p/>
     * 同比是以上年同期为基期相比较，即本期某一时间段与上年某一时间段相比， 可以理解为今年第 n 月与去年第 n 月的比较。
     * 计算公式：同比增长率＝（本期数－同期数）／同期数×100%
     * <p/>
     * 环比是与上一个相邻统计周期相比较，表明统计指标逐期的发展变化 , 可以理解为第 n 月与第 n-1 月的比较。
     * 计算公式：环比增长率 =（本期数－上期数）／上期数 ×100%
     * <p/>
     * 返回两位小数的百分比数值，例如 0.01 == 0.01%
     *
     * @return 非法则为0，否则返回百分比数值部分
     */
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
    
    @Override
    public BigDecimal selectAvgByDay(String statusCodes) {
        return centerOrderMapper.selectAvgByDay(statusCodes);
    }
    
    @Override
    public CenterOrderTrendVO overviewEventTrends(String dateType, String startTimeTemp, String endTimeTemp) {
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusMonths(1);
        int type = DateTypeEnum.WEEK.getType();
        LocalDateTime passEndTime;
        LocalDateTime passStartTime;
        List<Map<String, Object>> countTimeList = new ArrayList<>();
        List<Map<String, Object>> passTimeList = new ArrayList<>();
        List<Map<String, Object>> now = new ArrayList<>();
        List<Map<String, Object>> pass;
        CenterOrderTrendVO re = new CenterOrderTrendVO();
        // 判断日期统计类型
        if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
            startTime = DateUtil.beginOfYear(DateUtil.parseDate(DateUtil.format(endTime.minusMonths(1).plusDays(1), DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND))).toLocalDateTime();
            type = DateTypeEnum.MONTH.getTrendType();
            passEndTime = DateUtil.endOfYear(DateUtil.parseDate(DateUtil.format(endTime.minusYears(1), DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND))).toLocalDateTime();
            passStartTime = DateUtil.beginOfYear(DateUtil.parseDate(DateUtil.format(endTime.minusYears(1), DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND))).toLocalDateTime();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateTemp(CountTypeEnum.MONTH.getCode(), null, null, startTime, endTime);
            passTimeList = DateStrUtil.generateDimensionByTypeAndDateTemp(CountTypeEnum.MONTH.getCode(), null, null, passStartTime, passEndTime);
        }
        if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
            startTime = endTime.minusYears(3).plusMonths(-1);
            type = DateTypeEnum.YEAR.getTrendType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateTemp(CountTypeEnum.YEAR.getCode(), null, null, startTime, endTime);
        }
        if (DateTypeEnum.DAY.getValue().equals(dateType)) {
            startTime = endTime.minusWeeks(1).plusDays(1);
            endTime = endTime.plusDays(1);
            type = DateTypeEnum.DAY.getTrendType();
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateTemp(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime);
        }
        if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
            List<CenterOrderWeekDayVO> monthNoAndWeekNo = getMonthNoAndWeekNo(LocalDateTime.now());
            for (int i = monthNoAndWeekNo.size() - 1; i >= 0; i--) {
                BigDecimal bigDecimal = centerOrderMapper.selectTotalByTimeSpan(monthNoAndWeekNo.get(i).getWeekStart().toString(DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), monthNoAndWeekNo.get(i).getWeekEnd().toString(DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), null, null);
                Map<String, Object> temp = new HashMap<>();
                temp.put("name", monthNoAndWeekNo.get(i).getXAxisName());
                temp.put("value", bigDecimal);
                now.add(temp);
            }
            re.setNowList(now);
        } else {
            now = centerOrderMapper.statisticsEventByDateCount(type, null, startTime, endTime, null);
            pass = centerOrderMapper.statisticsEventByDateCount(type, null, startTime, endTime, null);
            re.setNowList(ObtainStatisticalResults(countTimeList, now));
            if (passTimeList.size() > 0) {
                re.setPassList(ObtainStatisticalResults(passTimeList, pass));
            }
        }
        return re;
    }
    
    /**
     * 获取当月第一天
     */
    public static LocalDateTime getFirstLocalDayOfMonth(LocalDateTime localDateTime) {
        return localDateTime.with(TemporalAdjusters.firstDayOfMonth()).with(LocalTime.MIN);
    }
    
    /**
     * 获取当月第一周  以第一个周一为准
     */
    private static LocalDateTime getFirstMonday(LocalDateTime sourceTime) {
        LocalDateTime firstMondayOfMonth = getFirstLocalDayOfMonth(sourceTime);
        for (int i = 0; i < 6; i++) {
            DayOfWeek dayOfWeekTemp = firstMondayOfMonth.getDayOfWeek();
            if (dayOfWeekTemp.equals(DayOfWeek.MONDAY)) {
                break;
            }
            // 往后推一天
            firstMondayOfMonth = firstMondayOfMonth.plusDays(1);
        }
        return firstMondayOfMonth;
    }
    
    
    /**
     * 生成最近七周日期与获取几月份的第几周 [X月份第X周]
     *
     * @param sourceTime 传入时间
     * @return {@link List<CenterOrderWeekDayVO>}
     * @author ZHH
     */
    public static List<CenterOrderWeekDayVO> getMonthNoAndWeekNo(LocalDateTime sourceTime) {
        List<CenterOrderWeekDayVO> re = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            CenterOrderWeekDayVO te = new CenterOrderWeekDayVO();
            String monthNoAndWeekNo;
            // 获取当月的第一天
            // 获取月第一个周一,从当月第一天开始找
            LocalDateTime firstMondayOfMonth = getFirstMonday(sourceTime);
            // 比较当月的第一个星期一 < = 参数时间
            if (firstMondayOfMonth.isBefore(sourceTime) || firstMondayOfMonth.isEqual(sourceTime)) {
                // 当月第一个周一在当前时间之前 firstMondayOfMonth<=sourceTime
                // 计算两个时间间隔天数
                int dayOfMonthFirstMonday = firstMondayOfMonth.getDayOfMonth();
                int dayOfMonthSourceTime = sourceTime.getDayOfMonth();
                
                int diffDays = dayOfMonthSourceTime - dayOfMonthFirstMonday;
                // 第几周weekNo
                int weekNo = (diffDays / 7) + 1;
                // 月份
                int monthNo = sourceTime.getMonth().getValue();
                monthNoAndWeekNo = monthNo + "月份" + "第" + weekNo + "周";
            } else {
                // 如果当月的第一个周一大于参数时间,则要计算到上个月份去
                // 获取上一个月的第一个周一
                LocalDateTime lastMontLocalDateTime = sourceTime.minusMonths(1);
                // 上个月的第一天
                // 从上个月的第一天开始找周一
                LocalDateTime firstMondayOfMonthLast = getFirstMonday(lastMontLocalDateTime);
                //  计算两个时间间隔天数 (上月第一个周一 减去 当前时间)
                Duration duration = Duration.between(firstMondayOfMonthLast, sourceTime);
                long diffDays = duration.toDays(); // 相差的天数
                // 第几周weekNo
                long weekNo = (diffDays / 7) + 1;
                // 月份
                int monthNo = firstMondayOfMonthLast.getMonth().getValue();// 汉字版月份
                monthNoAndWeekNo = monthNo + "月份" + "第" + weekNo + "周";
            }
            te.setXAxisName(monthNoAndWeekNo);
            te.setWeekStart(DateUtil.beginOfWeek(Date.from(sourceTime.atZone(ZoneId.systemDefault()).toInstant())));
            te.setWeekEnd(DateUtil.endOfWeek(Date.from(sourceTime.atZone(ZoneId.systemDefault()).toInstant())));
            re.add(te);
            sourceTime = sourceTime.plusDays(-7);
        }
        return re;
    }
    
    @Override
    public List<Map<String, Object>> selectTotalByTimeSpanTop(String dateType, String startTimeTemp, String endTimeTemp, Integer eventType) {
        LocalDateTime endTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.endOfToday());
        LocalDateTime startTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.beginOfToday());
        // 判断日期统计类型
        if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
            startTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.beginOfThisMonth());
        }
        if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
            startTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.beginOfThisYear());
            endTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.endOfThisYear());
        }
        if (DateTypeEnum.DAY.getValue().equals(dateType)) {
            startTime = startTime.minusDays(1);
            endTime = endTime.minusDays(1);
        }
        if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
            startTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.beginOfLastWeek());
            endTime = DateStrUtil.changeDataToLocalDateTime(DateStrUtil.endOfLastWeek());
        }
        List<Map<String, Object>> re = centerOrderMapper.selectTotalByTimeSpanTop(DateUtil.format(startTime, DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), DateUtil.format(endTime, DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), eventType);
        List<Map<String, Object>> totalMap = centerOrderMapper.selectTotalCountByTimeSpanTop(DateUtil.format(startTime, DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), DateUtil.format(endTime, DateStrUtil.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND), eventType);
        String total = "0";
        if (totalMap.size() > 0) {
            total = totalMap.get(0).get("total").toString();
        }
        String finalTotal = total;
        re.forEach(te -> {
            te.put("rate", new BigDecimal(te.get("total").toString()).multiply(BigDecimal.valueOf(100)).divide(new BigDecimal(finalTotal), 2, RoundingMode.HALF_UP));
        });
        return re;
    }
    
    @Override
    public CenterOrderTopVO overviewEventTop(String dateType, String status, String eventType) {
        CenterOrderTopVO result = new CenterOrderTopVO();
        String tempCount;
        if (StringUtils.isNotBlank(eventType)) {
            eventType = eventType.concat(", ");
            tempCount = eventType;
        } else {
            tempCount = status;
        }
        int count = 0;
        for (String type : tempCount.split(",")) {
            Integer temp = null;
            String st = null;
            if (StringUtils.isNotBlank(eventType)) {
                eventType = eventType.concat(", ");
                if (StringUtils.isNotBlank(type)) {
                    temp = Integer.valueOf(type);
                }
            } else {
                st = type;
            }
            CenterOrderLeftCounterVO re = new CenterOrderLeftCounterVO();
            re.setTotal(BigDecimal.ZERO.toString());
            re.setYetTotal(BigDecimal.ZERO.toString());
            re.setOverRate(BigDecimal.ZERO.toString());
            // 我的事件总览: 日、周
            // 前天
            Map<String, String> mapBeforeYesterday = generateDateSpan(CountTypeEnum.DAY);
            // 昨天
            Map<String, String> mapYesterday = generateYesterday();
            
            // 上上周
            Map<String, String> mapBeforePrevWeek = generateDateSpan(CountTypeEnum.WEEK);
            // 上周
            Map<String, String> mapPrevWeek = generatePreviousWeek();
            
            // 本月
            Map<String, String> mapThisMonth = generateDateSpan(CountTypeEnum.MONTH);
            // 上月
            Map<String, String> mapPrevMonth = generatePreviousMonth();
            
            // 本年
            Map<String, String> mapThisYear = generateDateSpan(CountTypeEnum.YEAR);
            // 去年
            Map<String, String> mapPrevYear = generatePreviousYear();
            
            final DecimalFormat decimalFormat = new DecimalFormat("#.##");
            if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
                // 本月
                BigDecimal totalMonth = countTotalByTimeSpan(mapThisMonth.get(DateStrUtil.START_TIME_STR), mapThisMonth.get(DateStrUtil.END_TIME_STR), st, temp);
                // 上月
                BigDecimal totalPrevMonth = countTotalByTimeSpan(mapPrevMonth.get(DateStrUtil.START_TIME_STR), mapPrevMonth.get(DateStrUtil.END_TIME_STR), st, temp);
                // 环比
                re.setOverRate(decimalFormat.format(rate(totalMonth, totalPrevMonth)));
                re.setTotal(totalMonth.toString());
                re.setYetTotal(totalPrevMonth.toString());
            }
            if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                // 本年
                BigDecimal totalYear = countTotalByTimeSpan(mapThisYear.get(DateStrUtil.START_TIME_STR), mapThisYear.get(DateStrUtil.END_TIME_STR), st, temp);
                // 去年
                BigDecimal totalPrevYear = countTotalByTimeSpan(mapPrevYear.get(DateStrUtil.START_TIME_STR), mapPrevYear.get(DateStrUtil.END_TIME_STR), st, temp);
                // 环比
                re.setOverRate(decimalFormat.format(rate(totalYear, totalPrevYear)));
                re.setTotal(totalYear.toString());
                re.setYetTotal(totalPrevYear.toString());
            }
            if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
                // 上上周
                BigDecimal totalBeforePrevWeek = countTotalByTimeSpan(mapBeforePrevWeek.get(DateStrUtil.START_TIME_STR), mapBeforePrevWeek.get(DateStrUtil.END_TIME_STR), st, temp);
                // 上周
                BigDecimal totalPrevWeek = countTotalByTimeSpan(mapPrevWeek.get(DateStrUtil.START_TIME_STR), mapPrevWeek.get(DateStrUtil.END_TIME_STR), st, temp);
                // 环比
                re.setOverRate(decimalFormat.format(rate(totalPrevWeek, totalBeforePrevWeek)));
                re.setTotal(totalPrevWeek.toString());
                re.setYetTotal(totalBeforePrevWeek.toString());
            }
            if (DateTypeEnum.DAY.getValue().equals(dateType)) {
                // 前天事件数
                BigDecimal totalBeforeYesterday = countTotalByTimeSpan(mapBeforeYesterday.get(DateStrUtil.START_TIME_STR), mapBeforeYesterday.get(DateStrUtil.END_TIME_STR), st, temp);
                // 昨天事件数
                BigDecimal totalYesterday = countTotalByTimeSpan(mapYesterday.get(DateStrUtil.START_TIME_STR), mapYesterday.get(DateStrUtil.END_TIME_STR), st, temp);
                // 环比
                re.setOverRate(decimalFormat.format(rate(totalYesterday, totalBeforeYesterday)));
                re.setTotal(totalYesterday.toString());
                re.setYetTotal(totalBeforeYesterday.toString());
            }
            if (StringUtils.isNotBlank(eventType)) {
                if (count == 0) {
                    result.setAiAlarmEvent(re);
                } else if (count == 1) {
                    result.setHiddenAlarmEvent(re);
                } else if (count == 2) {
                    result.setNewEvent(re);
                }
            } else {
                if (EventStatusEnum.PENDING.getValue().toString().equals(st)) {
                    result.setTodo(re);
                } else if (EventStatusEnum.DEALING.getValue().toString().equals(st)) {
                    result.setDeal(re);
                } else if (EventStatusEnum.FIN.getValue().toString().equals(st)) {
                    result.setFinish(re);
                }
            }
            count++;
        }
        return result;
    }
    
    @Override
    public void updateCenterOrderApi(CenterOrderUpdateReqVO updateReqVO) {
        // 校验存在
        validateCenterOrderExists(updateReqVO.getId());
        // 更新
        CenterOrderDO updateObj = centerOrderMapper.selectById(updateReqVO.getId());
        BeanUtils.copyProperties(updateReqVO, updateObj);
        centerOrderMapper.updateById(updateObj);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateBusiness(CenterOrderUpdateReqVO updateReqVO) {
        // 更新
        CenterOrderDO updateObj = centerOrderMapper.selectOne(CenterOrderDO::getEventType, updateReqVO.getEventType(), CenterOrderDO::getBusinessKey, updateReqVO.getBusinessKey());
        if (updateObj == null) {
            updateObj = new CenterOrderDO();
            BeanUtils.copyProperties(updateReqVO, updateObj);
            if (updateReqVO.getUserId() == null) {
                if (WebFrameworkUtils.getLoginUserId() != null) {
                    updateReqVO.setUserId(WebFrameworkUtils.getLoginUserId());
                } else {
                    LoginUser loginUser = new LoginUser();
                    loginUser.setId(Long.valueOf(userId));
                    loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
                    loginUser.setTenantId(Long.valueOf(userId));
                    SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
                    updateReqVO.setUserId(Long.valueOf(userId));
                }
            }
            // 根据类别更新状态
            CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(updateReqVO.getUserId());
            if (user.isError()) {
                throw exception("事件中心-更新业务状态-获取用户信息失败");
            }
            CommonResult<DeptRespDTO> dept = deptApi.getDept(user.getData().getDeptId());
            if (user.isError()) {
                throw exception("事件中心-更新业务状态-获取部门信息失败");
            }
            AdminUserRespDTO userData = user.getData();
            DeptRespDTO deptData = dept.getData();
            updateObj.setId(IdGenerator.getGeneratorId());
            if (updateObj.getEventTime() == null) {
                updateObj.setEventTime(LocalDateTime.now());
            }
            updateObj.setEventCode(String.valueOf(updateObj.getEventType()) + System.currentTimeMillis());
            EventTypeStatusEnum eventTypeStatusEnum = EventTypeStatusEnum.valueOf(updateObj.getEventType(), updateReqVO.getStatus());
            if (eventTypeStatusEnum == null) {
                throw exception("事件中心-更新业务状态-状态找不到对应关系！！！");
            }
            updateObj.setStatus(eventTypeStatusEnum.getEventStatus().getValue());
            updateObj.setOriginId(String.valueOf(userData.getId()));
            updateObj.setOriginDeptId(String.valueOf(deptData.getId()));
            updateObj.setOriginName(userData.getNickname());
            updateObj.setOriginDeptName(deptData.getName());
            updateObj.setCreator(String.valueOf(updateReqVO.getUserId()));
            centerOrderMapper.insert(updateObj);
        } else {
            EventTypeStatusEnum eventTypeStatusEnum = EventTypeStatusEnum.valueOf(updateObj.getEventType(), updateReqVO.getStatus());
            if (eventTypeStatusEnum == null) {
                throw exception("事件中心-更新业务状态-状态找不到对应关系！！！");
            }
            updateObj.setStatus(eventTypeStatusEnum.getEventStatus().getValue());
            if(StringUtils.isNotBlank(updateReqVO.getOriginId())){
                updateObj.setOriginId(updateReqVO.getOriginId());
            }
            centerOrderMapper.updateById(updateObj);
        }
    }
    
    @Override
    public Object eventBusinessFind(String id) {
        CenterOrderDO updateObj = centerOrderMapper.selectById(id);
        Object result = new Object();
        // 需要处理与查看页面跳转
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.AI_ALARM.getValue())) {
            CommonResult<SecurityAlarmRespDTO> alarmEvent = securityApi.getAlarmEvent(Long.valueOf(updateObj.getBusinessKey()));
            return alarmEvent.getCheckedData();
        }
        // 随手拍
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.SAFE_SNAP.getValue())) {
            CommonResult<CasualPhotoRespDTO> casualPhoto = casualPhotoApi.getCasualPhoto(Long.valueOf(updateObj.getBusinessKey()));
            return casualPhoto.getCheckedData();
        }
        // 安全检查记录
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.SAFETY_INSPECTION.getValue())) {
            CommonResult<InspectRecordRespDTO> inspectRecord = inspectRecordApi.getInspectRecord(Long.valueOf(updateObj.getBusinessKey()));
            return inspectRecord.getCheckedData();
        }
        // 隐患处理
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.DEFECT_TREATMENT.getValue())) {
            CommonResult<VulnerabilityHandingRespDTO> vulnerabilityHanding = vulnerabilityHandlingApi.getVulnerabilityHanding(Long.valueOf(updateObj.getBusinessKey()));
            return vulnerabilityHanding.getCheckedData();
        }
        // TODO: 风险辨识评估
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.RISK_ASSESS.getValue())) {
        
        }
        // 应急演练
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.EMERGENCY_DRILL.getValue())) {
            CommonResult<DrillLogsRespDTO> emergency = emergencyApi.getEmergencyById(Long.valueOf(updateObj.getBusinessKey()));
            return emergency.getCheckedData();
        }
        // TODO: 安全教育培训
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.SAFETY_TRAINING.getValue())) {
        
        }
        // TODO: 安全教育考试
        if (Objects.equals(updateObj.getEventType(), EventTypeEnum.SAFETY_EXAM.getValue())) {
        
        }
        return result;
    }
    
    @Override
    public List<OrderStatusByTodayRespVO> getOrderByToday() {
        List<OrderStatusByTodayRespVO> voList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        // 初始化工单状态列表
        List<Integer> list = new ArrayList<>();
        list.add(EventStatusEnum.PENDING.getValue());
        list.add(EventStatusEnum.DEALING.getValue());
        list.add(EventStatusEnum.FIN.getValue());
        for (Integer i : list) {
            LambdaQueryWrapper<CenterOrderDO> lqw = Wrappers.lambdaQuery();
            lqw.between(CenterOrderDO::getEventTime, startTime, endTime);
            lqw.eq(true, CenterOrderDO::getStatus, i);
            OrderStatusByTodayRespVO respVO = new OrderStatusByTodayRespVO();
            respVO.setKey(this.conventStatus(i));
            respVO.setValue(centerOrderMapper.selectCount(lqw));
            // 查询当天的数据
            voList.add(respVO);
        }
        return voList;
    }
    
    @Override
    public List<OrderTypeByTodayRespVO> getOrderTypeByToday() {
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.DTGC_EVENT_TYPE.getValue());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        List<OrderTypeByTodayRespVO> list = new ArrayList();
        if (dictList.isSuccess()) {
            dictList.getData().forEach(e -> {
                OrderTypeByTodayRespVO respVO = new OrderTypeByTodayRespVO();
                respVO.setName(e.getLabel().replace("告警", ""));
                LambdaQueryWrapper<CenterOrderDO> lqw = Wrappers.lambdaQuery();
                lqw.between(CenterOrderDO::getEventTime, startTime, endTime);
                lqw.eq(true, CenterOrderDO::getEventType, e.getValue());
                respVO.setValue(centerOrderMapper.selectCount(lqw));
                list.add(respVO);
            });
        }
//        OrderTypeByTodayRespVO respVO = new OrderTypeByTodayRespVO();
//        respVO.setName("告警");
//        respVO.setValue(Long.valueOf(securityApi.countAlarmByTime(startTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), endTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).getCheckedData().toString()));
//        list.add(respVO);
        return list;
    }
    
    @Override
    public CenterOrderVerticalRespVO getOrderVerticalChart() {
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.DTGC_EVENT_TYPE.getValue());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        List<String> list = new ArrayList<>();
        List<Long> integerList = new ArrayList<>();
        List<Long> integersList = new ArrayList<>();
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        dictList.getData().forEach(e -> {
            list.add(e.getLabel());
            LambdaQueryWrapper<CenterOrderDO> lqw = new LambdaQueryWrapper<>();
            lqw.eq(true, CenterOrderDO::getEventType, e.getValue());
            lqw.lt(true, CenterOrderDO::getStatus, EventStatusEnum.FIN.getValue());
            lqw.between(CenterOrderDO::getEventTime, startTime, endTime);
            integerList.add(centerOrderMapper.selectCount(lqw));
            LambdaQueryWrapper<CenterOrderDO> lqw1 = new LambdaQueryWrapper<>();
            lqw1.eq(true, CenterOrderDO::getEventType, e.getValue());
            lqw1.eq(true, CenterOrderDO::getStatus, EventStatusEnum.FIN.getValue());
            lqw1.between(CenterOrderDO::getEventTime, startTime, endTime);
            integersList.add(centerOrderMapper.selectCount(lqw1));
            
        });
        CenterOrderVerticalRespVO respVO = new CenterOrderVerticalRespVO();
        respVO.setXData(list);
        JSONObject json = new JSONObject();
        json.set(EventStatusEnum.FIN.getDescribe(), integersList);
        json.set(NO_DEAL, integerList);
        respVO.setChartdata(json);
        return respVO;
    }
    
    @Override
    public List<CenterOrderListChartRespVO> getOrderListChart() {
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.DTGC_EVENT_TYPE.getValue());
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        Map<String, String> map = dictList.getData().stream().collect(Collectors.toMap(DictDataRespDTO::getValue, DictDataRespDTO::getLabel));
        List<CenterOrderListChartRespVO> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        LambdaQueryWrapper<CenterOrderDO> lqw = new LambdaQueryWrapper<>();
        lqw.between(CenterOrderDO::getEventTime, startTime, endTime);
        lqw.last("limit 10");
        lqw.orderByDesc(true, CenterOrderDO::getEventTime);
        List<CenterOrderDO> lists = centerOrderMapper.selectList(lqw);
        for (CenterOrderDO orderDO : lists) {
            CenterOrderListChartRespVO respVO = new CenterOrderListChartRespVO();
            String eventType = map.get(String.valueOf(orderDO.getEventType()));
            respVO.setColumn1(StringUtils.isNotBlank(eventType)?eventType.replace("告警", ""):"");
            respVO.setColumn2(orderDO.getEventTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            if (StringUtils.isNotBlank(orderDO.getOriginId())) {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(orderDO.getOriginId()));
                if (user.isSuccess()) {
                    if (ObjectUtils.isNotEmpty(user.getData())) {
                        respVO.setColumn3(user.getData().getNickname());
                    }
                }
            }else {
                respVO.setColumn3("");
            }
            respVO.setColumn4(this.conventStatus(orderDO.getStatus()));
            list.add(respVO);
        }
        return list;
    }
    
    @Override
    public CenterOrderServenDayRespVO getOrderTrendServenDay() {
        CenterOrderServenDayRespVO respVO = new CenterOrderServenDayRespVO();
        DictDataReqDTO queryDTO = new DictDataReqDTO();
        queryDTO.setDictType(DictTypeEnum.DTGC_EVENT_TYPE.getValue());
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(queryDTO);
        List<String> stringList = new ArrayList<>();
        JSONObject jsonObject = new JSONObject();
        dictList.getData().forEach(e -> {
            // 近一周(近7天)
            int capacity = 7;
            List<Long> longList = new ArrayList<>();
            for (int i = 0; i < capacity; i++) {
                LocalDateTime local = LocalDateTime.now().minusDays(6).plusDays(i);
                LocalDateTime firstDay = LocalDateTime.of(local.toLocalDate(), LocalTime.MIN);
                LocalDateTime lastDay = LocalDateTime.of(local.toLocalDate(), LocalTime.MAX);
                System.out.println(firstDay);
                LambdaQueryWrapper<CenterOrderDO> center = Wrappers.lambdaQuery();
                center.eq(true, CenterOrderDO::getEventType, e.getValue());
                center.between(true, CenterOrderDO::getEventTime, firstDay, lastDay);
                longList.add(centerOrderMapper.selectCount(center));
            }
            jsonObject.set(e.getLabel().replace("告警", ""), longList);
        });
        // 近一周(近7天)
        int capacity = 7;
        List<BigDecimal> longList = new ArrayList<>();
        for (int i = 0; i < capacity; i++) {
            LocalDateTime local = LocalDateTime.now().minusDays(6).plusDays(i);
            LocalDateTime firstDay = LocalDateTime.of(local.toLocalDate(), LocalTime.MIN);
//            LocalDateTime lastDay = LocalDateTime.of(local.toLocalDate(), LocalTime.MAX);
//            System.out.println(firstDay);
//            longList.add(securityApi.countAlarmByTime(firstDay.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), lastDay.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).getCheckedData());
            stringList.add(firstDay.format(DateTimeFormatter.ofPattern("MM-dd")));
        }
//        jsonObject.set("告警", longList);
        respVO.setData(jsonObject);
        respVO.setXData(stringList);
        return respVO;
    }
    
    @Override
    public CenterOrderTrendYearRespVO getOrderTrendYear() {
        CenterOrderTrendYearRespVO respVO = new CenterOrderTrendYearRespVO();
        List<Long> list = new ArrayList<>();
        List<Long> longList = new ArrayList<>();
        List<String> stringList = new ArrayList<>();
        JSONObject jsonObject = new JSONObject();
        // 近半年(近6个月)
        int capacity = 6;
        for (int i = 0; i < capacity; i++) {
            LocalDateTime local = LocalDateTime.now().minusMonths(capacity - 1).plusMonths(i);
            LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(local.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
            LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(local.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
            LambdaQueryWrapper<CenterOrderDO> lqw = Wrappers.lambdaQuery();
            lqw.between(true, CenterOrderDO::getEventTime, firstDayOfMonth, lastDayOfMonth);
            lqw.eq(true, CenterOrderDO::getStatus, EventStatusEnum.FIN.getValue());
            list.add(centerOrderMapper.selectCount(lqw));
            LambdaQueryWrapper<CenterOrderDO> lqws = Wrappers.lambdaQuery();
            lqws.between(true, CenterOrderDO::getEventTime, firstDayOfMonth, lastDayOfMonth);
            lqws.lt(true, CenterOrderDO::getStatus, EventStatusEnum.FIN.getValue());
            longList.add(centerOrderMapper.selectCount(lqws));
            stringList.add(firstDayOfMonth.getYear() + "年" + firstDayOfMonth.getMonth().getValue() + "月");
        }
        jsonObject.set(EventStatusEnum.FIN.getDescribe(), list);
        jsonObject.set(NO_DEAL, longList);
        respVO.setXData(stringList);
        respVO.setChartdata(jsonObject);
        return respVO;
    }
    
    public static String conventStatus(Integer status) {
        if (EventStatusEnum.FIN.getValue().equals(status)) {
            return EventStatusEnum.FIN.getDescribe();
        } else if (EventStatusEnum.PENDING.getValue().equals(status)) {
            return EventStatusEnum.PENDING.getDescribe();
        } else if (EventStatusEnum.DEALING.getValue().equals(status)) {
            return EventStatusEnum.DEALING.getDescribe();
        }
        return null;
    }
    
    @Override
    public void sendEventBusinessMessage(CenterOrderBusinessReqDTO dto) {
        eventBusinessProducer.sendEventBusinessMessage(dto);
    }
}
