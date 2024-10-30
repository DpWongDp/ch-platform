package com.sn.platform.framework.common.util.date;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.enums.DataTypeConstants;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import jakarta.validation.constraints.NotNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

@Deprecated
public class DateOrderUtils {

    //
//        * <h2>生成统计维度列表</h2>
//            * @param currentDate 当前日期
//	 * @param countTimeList 统计时间列表
//	 * @param hourOfDay 日期间隔(间隔单位)
//	 * @param countType {@link CountTypeEnum} 统计类型枚举
//	 * @param offset 偏移量(正数代表未来日期，负数代表过去的日期)
//	 */
    public static void generateDimensionList(DateTime currentDate,
                                             List<Map<String, String>> countTimeList,
                                             DateField hourOfDay,
                                             DateTypeEnum countType,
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
    private static HashMap<String, String> generatorStartAndEndDateMap(DateTime beginDate, DateTypeEnum countType) {
        HashMap<String, String> map = new HashMap<>(2);
        String startTime =DateTypeEnum.YEAR.equals(countType)
                ? DateUtil.beginOfMonth(beginDate.toJdkDate()).toString():DateUtil.beginOfDay(beginDate.toJdkDate()).toString();
        String endTime = DateTypeEnum.YEAR.equals(countType)
                ? DateUtil.endOfMonth(beginDate.toJdkDate()).toString()
                : DateUtil.endOfDay(beginDate.toJdkDate()).toString();
        if (DateTypeEnum.DAY.equals(countType) ){
            startTime=DateUtil.beginOfDay(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfDay(beginDate.toJdkDate()).toString();
        }
        if (DateTypeEnum.HOUR.equals(countType)){
            startTime=DateUtil.beginOfHour(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfHour(beginDate.toJdkDate()).toString();
        }
        map.put(DataTypeConstants.KEY_START_TIME, startTime);
        map.put(DataTypeConstants.KEY_END_TIME, endTime);
        return map;
    }

    /**
    * 生成本月周年维时间维度集合
    * @param currentDate 当前日期
	* @param countTimeList 统计时间列表
	* @param hourOfDay 日期间隔
	* @param countType 统计类型枚举
	* @param offset 偏移量(正数代表未来日期，负数代表过去的日期)
    * @author ZHH
    */
    public static void generateThisDimensionList(DateTime beginDate, DateTime endDate,CountTypeEnum countTypeEnum,DateTime currentDate,
                                             List<Map<String, String>> countTimeList,
                                             DateField hourOfDay,
                                             DateTypeEnum countType,
                                             int offset) {
        if (beginDate == null) {
            if(CountTypeEnum.MONTH.equals(countTypeEnum)) {
                // 本月
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisMonth());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            } else if (CountTypeEnum.YEAR.equals(countTypeEnum)) {
                // 本年
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisYear());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            } else if (CountTypeEnum.WEEK.equals(countTypeEnum)) {
                // 本周
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisWeek());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            }else {
                throw exception("统计维度异常");
            }
        }
        while (beginDate.isBeforeOrEquals(endDate)) {
            countTimeList.add(generatorStartAndEndDateMap(beginDate, countType));
            beginDate = beginDate.offset(hourOfDay, offset);
        }
    }


    /**
     *
     * @param type 统计维度
     * @param changeType 1本月、周、年   0近七天 30天 12月   2按照时间范围生成
     * @return {@link Map< String, String>}
     * @author ZHH
     */
    public static List<Map<String, String>> getDateListByType(String type, int changeType, String beginDate, String endDate){
        List<Map<String, String>> countTimeList = null;
        Date currentDate = new Date();
        DateTime begin = DateTime.now();
        DateTime end = DateTime.now();
        begin = DateUtil.parse(beginDate);
        end =DateUtil.parse(endDate);
        countTimeList = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", type);
        if (ObjectUtil.isNull(countType)) {
            throw new IllegalArgumentException("非法统计类型");
        }
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 近七天(7天)
            if (changeType == 0) {
                DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            //本周
            if (changeType == 1) {
                DateOrderUtils.generateThisDimensionList(null, null,CountTypeEnum.WEEK,DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            if (changeType == 2) {
                DateOrderUtils.generateThisDimensionList(begin, end,CountTypeEnum.WEEK,DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            if (changeType == 3) {
                DateOrderUtils.generateThisDimensionListTS(begin, end,CountTypeEnum.WEEK,DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            // 近一个月(近30天)
            if (changeType == 0) {
                DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            //本月
            if (changeType == 1) {
                DateOrderUtils.generateThisDimensionList(null, null,CountTypeEnum.MONTH, DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            if (changeType == 2) {
                DateOrderUtils.generateThisDimensionList(begin, end,CountTypeEnum.MONTH, DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.HOUR_OF_DAY, countType, 24);
            }
            if (changeType == 3) {
                DateOrderUtils.generateThisDimensionListTS(begin, end,CountTypeEnum.MONTH, DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.MONTH, countType, 1);
            }
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            if (changeType == 0) {
                // 近一年(近12个月)
                DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                        countTimeList, DateField.MONTH, countType, 1);
            }
            //本年
            if (changeType == 1) {
                DateOrderUtils.generateThisDimensionList(null, null,CountTypeEnum.YEAR, DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                        countTimeList, DateField.MONTH, countType, 1);
            }
            if (changeType == 2) {
                DateOrderUtils.generateThisDimensionList(begin, end,CountTypeEnum.YEAR, DateUtil.offsetMonth(currentDate, 1),
                        countTimeList, DateField.MONTH, countType, 1);
            }
            //月
            if (changeType == 3) {
                DateOrderUtils.generateThisDimensionListTS(begin, end,CountTypeEnum.YEAR, DateUtil.offsetMonth(currentDate, 1),
                        countTimeList, DateField.YEAR, countType, 1);
            }
        } else if (DateTypeEnum.DAY.equals(countType)) {
            if (changeType == 2) {
                DateOrderUtils.generateThisDimensionList(begin, end, CountTypeEnum.DAY, DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.HOUR, countType, 24);
            }
            //日
            if (changeType == 3) {
                DateOrderUtils.generateThisDimensionListTS(begin, end, CountTypeEnum.DAY, DateUtil.offsetDay(currentDate, 1),
                        countTimeList, DateField.HOUR, countType, 24);
            }
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            if (changeType == 2) {
                DateOrderUtils.generateThisDimensionList(begin, end,CountTypeEnum.MINUTE, DateUtil.offsetHour(currentDate, 1),
                        countTimeList, DateField.MINUTE, countType, 60);
            }
            //年
            if (changeType == 3) {
                DateOrderUtils.generateThisDimensionListTS(begin, end,CountTypeEnum.MINUTE, DateUtil.offsetHour(currentDate, 1),
                        countTimeList, DateField.MINUTE, countType, 60);
            }
        }
        return countTimeList;
    }

    public static long betweenStringByType(String type, String beginDate, String dateFormat){
        SimpleDateFormat parse = new SimpleDateFormat(dateFormat);
        Date begin;
        Date end;
        try {
            Date time = parse.parse(beginDate);
            if(CountTypeEnum.MONTH.getValue().equals(type)) {
                begin = DateUtil.beginOfMonth(time);
                end = DateUtil.endOfMonth(time);
            }else if (CountTypeEnum.YEAR.getValue().equals(type)) {
                begin = DateUtil.beginOfYear(time);
                end = DateUtil.endOfYear(time);
            }else if (CountTypeEnum.HOUR.getValue().equals(type)) {
                begin = DateUtil.beginOfHour(time);
                end = DateUtil.endOfHour(time);
            }else if (CountTypeEnum.DAY.getValue().equals(type)) {
                begin = DateUtil.beginOfDay(time);
                end = DateUtil.endOfDay(time);
            } else {
                throw exception("统计维度异常");
            }
            long beginChange = begin.getTime();
            long endChange = end.getTime();
            long diff = (beginChange < endChange) ? (endChange - beginChange) : (beginChange - endChange);
            DateTypeEnum countType = DateTypeEnum.of("DATE", type);
            if (ObjectUtil.isNull(countType)) {
                throw new IllegalArgumentException("非法统计类型");
            }
            long day = diff / (24 * 60 * 60 * 1000);
            if (diff / (60 * 60 * 1000) - day * 24 == 0) {
                return 1;
            }
            return diff / (60 * 60 * 1000) - day * 24;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @NotNull
    private static HashMap<String, String> generatorStartAndEndDateMapTS(DateTime beginDate, DateTypeEnum countType) {
        HashMap<String, String> map = new HashMap<>(2);
        String startTime =DateTypeEnum.YEAR.equals(countType)
                ? DateUtil.beginOfMonth(beginDate.toJdkDate()).toString():DateUtil.beginOfDay(beginDate.toJdkDate()).toString();
        String endTime = DateTypeEnum.YEAR.equals(countType)
                ? DateUtil.endOfMonth(beginDate.toJdkDate()).toString()
                : DateUtil.endOfDay(beginDate.toJdkDate()).toString();
        if (DateTypeEnum.DAY.equals(countType) ){
            startTime=DateUtil.beginOfDay(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfDay(beginDate.toJdkDate()).toString();
        }
        if (DateTypeEnum.HOUR.equals(countType)){
            startTime=DateUtil.beginOfHour(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfHour(beginDate.toJdkDate()).toString();
        }
        if (DateTypeEnum.YEAR.equals(countType)){
            startTime=DateUtil.beginOfYear(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfYear(beginDate.toJdkDate()).toString();
        }
        if (DateTypeEnum.MONTH.equals(countType)){
            startTime=DateUtil.beginOfMonth(beginDate.toJdkDate()).toString();
            endTime=DateUtil.endOfMonth(beginDate.toJdkDate()).toString();
        }
        map.put(DataTypeConstants.KEY_START_TIME, startTime);
        map.put(DataTypeConstants.KEY_END_TIME, endTime);
        return map;
    }

    /**
     * 生成本月周年维时间维度集合
     * @param currentDate 当前日期
     * @param countTimeList 统计时间列表
     * @param hourOfDay 日期间隔
     * @param countType 统计类型枚举
     * @param offset 偏移量(正数代表未来日期，负数代表过去的日期)
     * @author ZHH
     */
    public static void generateThisDimensionListTS(DateTime beginDate, DateTime endDate,CountTypeEnum countTypeEnum,DateTime currentDate,
                                                 List<Map<String, String>> countTimeList,
                                                 DateField hourOfDay,
                                                 DateTypeEnum countType,
                                                 int offset) {
        if (beginDate == null) {
            if(CountTypeEnum.MONTH.equals(countTypeEnum)) {
                // 本月
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisMonth());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            } else if (CountTypeEnum.YEAR.equals(countTypeEnum)) {
                // 本年
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisYear());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            } else if (CountTypeEnum.WEEK.equals(countTypeEnum)) {
                // 本周
                beginDate = DateUtil.parse(DateStrUtil.beginOfThisWeek());
                endDate = DateUtil.parse(DateStrUtil.endOfToday());
            }else {
                throw exception("统计维度异常");
            }
        }
        while (beginDate.isBeforeOrEquals(endDate)) {
            countTimeList.add(generatorStartAndEndDateMapTS(beginDate, countType));
            beginDate = beginDate.offset(hourOfDay, offset);
        }
    }

}
