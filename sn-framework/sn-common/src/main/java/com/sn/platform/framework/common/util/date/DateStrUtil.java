package com.sn.platform.framework.common.util.date;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import com.sn.platform.framework.common.enums.CountTypeEnum;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 使用 DateUtils
 * @author ZHH
 * @description 工具类
 * @date 2023/11/14 9:20
 */
@Deprecated
public class DateStrUtil {
	/**
	 * 开始时间key
	 */
	public static final String START_TIME_STR = "startTime";
	/**
	 * 结束时间key
	 */
	public static final String END_TIME_STR = "endTime";

    public static final String FORMAT_YEAR_MONTH_DAY_HOUR = "yyyy-MM-dd HH";

    public static final String FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND = "yyyy-MM-dd HH-mm-ss";

    public static final String FORMAT_YEAR_MONTH_DAY = "yyyy-MM-dd";

    public static final String FORMAT_YEAR_MONTH = "yyyy-MM";

    public static final String FORMAT_YEAR = "yyyy";
	
	/**
	 * <h2>获取统计维度轴坐标</h2>
	 * @param dimensionType 统计维度
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @return 统计维度列表
	 */
	public static List<Map<String, Object>> generateDimensionByTypeAndDate(Integer dimensionType, String startTime,
            String endTime, LocalDateTime startTimeTemp, LocalDateTime endTimeTemp, boolean format) {
		List<Map<String, Object>> result = new LinkedList<>();
        Date start;
        Date end;
        if (startTimeTemp != null) {
             start = DateUtil.parse(startTimeTemp.toString()).toJdkDate();
             end = DateUtil.parse(endTimeTemp.toString()).toJdkDate();
        }else {
             start = DateUtil.parse(startTime).toJdkDate();
             end = DateUtil.parse(endTime).toJdkDate();
        }
		Map<String, Object> dimensionMap;
		if (CountTypeEnum.HOUR.getCode().equals(dimensionType)) {
			// 小时：按小时为维度
			while (start.before(end)) {
				dimensionMap = new HashMap<>(2);
				dimensionMap.put(START_TIME_STR, DateUtil.beginOfHour(start).toString());
				dimensionMap.put(END_TIME_STR, DateUtil.endOfHour(start).toString());
				result.add(dimensionMap);
				// 后移一个小时
				start = DateUtil.offset(start, DateField.HOUR, 1);
			}
		} else if(CountTypeEnum.DAY.getCode().equals(dimensionType)) {
			// 天：按天为维度
			while (start.before(end)) {
				dimensionMap = new HashMap<>(2);
				dimensionMap.put(START_TIME_STR, DateUtil.beginOfDay(start).toString());
				dimensionMap.put(END_TIME_STR, DateUtil.endOfDay(start).toString());
				result.add(dimensionMap);
				// 后移24小时
				start = DateUtil.offset(start, DateField.HOUR, 24);
			}
		} else if (CountTypeEnum.MONTH.getCode().equals(dimensionType)) {
			// 月：按月为维度
			while (start.before(end)) {
				dimensionMap = new HashMap<>(2);
				dimensionMap.put(START_TIME_STR, DateUtil.beginOfMonth(start).toString());
				dimensionMap.put(END_TIME_STR, DateUtil.endOfMonth(start).toString());
				result.add(dimensionMap);
				// 后移24小时
				start = DateUtil.offset(start, DateField.MONTH, 1);
			}
		} else {
			throw new IllegalArgumentException(String.format("非法统计维度:[%s]", dimensionType));
		}
		return result;
	}
	
	/**
	 * <h2>开始时间多少个天前/后的此时此刻</h2>
	 * @param day 前移为负数
	 */
	public static String beginOfOffsetDay(int day) {
		return DateUtil.offsetDay(new Date(), day).toString();
	}

    /**
     * <h2>开始时间多少个天前/后的此时此刻</h2>
     * @param day 前移为负数
     */
    public static String endOfOffsetDay(int day) {
        return DateUtil.endOfDay(DateUtil.offsetDay(new Date(), day)).toString();
    }
	
	/**
	 * <h2>开始时间多少个月前/后的此时此刻</h2>
	 * @param month 前移为负数
	 */
	public static String beginOfOffsetMonth(int month) {
		return DateUtil.offsetMonth(new Date(), month).toString();
	}
	
	public static String beginOfThisYear() {
		return DateUtil.beginOfYear(new Date()).toString();
	}
	
	public static String endOfThisYear() {
		return DateUtil.endOfYear(new Date()).toString();
	}
	
	public static String endOfThisMonth() {
		return DateUtil.endOfMonth(new Date()).toString();
	}
	
	public static String beginOfThisMonth() {
		return DateUtil.beginOfMonth(new Date()).toString();
	}
	
	public static String beginOfToday() {
		return DateUtil.beginOfDay(new Date()).toString();
	}
	
	public static String endOfToday() {
		return DateUtil.endOfDay(new Date()).toString();
	}
	
	public static String longLongAgo() {
		return DateUtil.beginOfDay(
				DateUtil.parse("1970-01-01")).toString();
	}
	
	public static String beginOfLastMonth() {
		return DateUtil.beginOfMonth(DateUtil.lastMonth()).toString();
	}
    public static String beginOfLastYear() {
        return DateUtil.beginOfYear(new Date()).offset(DateField.YEAR, -1).toString();
    }

    public static String endOfLastYear() {
        return DateUtil.endOfYear(DateUtil.beginOfYear(new Date()).offset(DateField.YEAR, -1)).toString();
    }
	public static String endOfLastMonth() {
		return DateUtil.endOfMonth(DateUtil.lastMonth()).toString();
	}
	
	public static String beginOfOffsetHour(int hour) {
		return DateUtil.offsetHour(new Date(), hour).toString();
	}
	
	public static String beginOfPrevMonth() {
		return DateUtil.beginOfMonth(DateUtil.offsetMonth(new Date(), -1).toJdkDate()).toString();
	}
	
	public static String beginOfPrevYear() {
		return DateUtil.beginOfYear(DateUtil.offset(new Date(), DateField.YEAR,-1).toJdkDate()).toString();
	}
	
	public static String beginOfMonthAtPrevYear() {
		return DateUtil.beginOfMonth(DateUtil.offset(new Date(), DateField.YEAR,-1).toJdkDate()).toString();
	}

	public static String endOfPrevYear() {
			return DateUtil.endOfYear(DateUtil.offset(new Date(), DateField.YEAR,-1).toJdkDate()).toString();
	}
    public static String beginOfThisWeek() {
        return DateUtil.beginOfWeek(new Date()).toString();
    }

    public static String beginOfLastWeek() {
        return DateUtil.beginOfWeek(DateUtil.lastWeek()).toString();
    }

    public static String endOfLastWeek() {
        return DateUtil.endOfWeek(DateUtil.lastWeek()).toString();
    }

    /**
     * <h2>获取统计维度轴坐标()</h2>
     * @param dimensionType 统计维度
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计维度列表
     */
    public static List<Map<String, Object>> generateDimensionByTypeAndDateTemp(Integer dimensionType, String startTime,
            String endTime, LocalDateTime startTimeTemp, LocalDateTime endTimeTemp) {
        List<Map<String, Object>> result = new LinkedList<>();
        Date start;
        Date end;
        if (startTimeTemp != null) {
            start = DateUtil.parse(startTimeTemp.toString()).toJdkDate();
            end = DateUtil.parse(endTimeTemp.toString()).toJdkDate();
        }else {
            start = DateUtil.parse(startTime).toJdkDate();
            end = DateUtil.parse(endTime).toJdkDate();
        }
        Map<String, Object> dimensionMap;
        if (CountTypeEnum.HOUR.getCode().equals(dimensionType)) {
            // 小时：按小时为维度
            while (start.before(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.format(DateUtil.beginOfHour(start), FORMAT_YEAR_MONTH_DAY_HOUR));
                dimensionMap.put(END_TIME_STR, DateUtil.format(DateUtil.endOfHour(start), FORMAT_YEAR_MONTH_DAY_HOUR));
                result.add(dimensionMap);
                // 后移一个小时
                start = DateUtil.offset(start, DateField.HOUR, 1);
            }
        } else if(CountTypeEnum.DAY.getCode().equals(dimensionType)) {
            // 天：按天为维度
            while (start.before(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(start), FORMAT_YEAR_MONTH_DAY));
                dimensionMap.put(END_TIME_STR, DateUtil.format(DateUtil.endOfDay(start), FORMAT_YEAR_MONTH_DAY));
                result.add(dimensionMap);
                // 后移24小时
                start = DateUtil.offset(start, DateField.HOUR, 24);
            }
        } else if (CountTypeEnum.MONTH.getCode().equals(dimensionType)) {
            // 月：按月为维度
            while (start.before(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR,  DateUtil.format(DateUtil.beginOfMonth(start), FORMAT_YEAR_MONTH));
                dimensionMap.put(END_TIME_STR,  DateUtil.format(DateUtil.endOfMonth(start), FORMAT_YEAR_MONTH));
                result.add(dimensionMap);
                // 后移24小时
                start = DateUtil.offset(start, DateField.MONTH, 1);
            }
        }else if (CountTypeEnum.YEAR.getCode().equals(dimensionType)) {
            // 年:按年为维度
            while (start.before(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR,  DateUtil.format(DateUtil.beginOfYear(start), FORMAT_YEAR));
                dimensionMap.put(END_TIME_STR,  DateUtil.format(DateUtil.endOfYear(start), FORMAT_YEAR));
                result.add(dimensionMap);
                // 后移1年
                start = DateUtil.offset(start, DateField.YEAR, 1);
            }
        } else {
            throw new IllegalArgumentException(String.format("非法统计维度:[%s]", dimensionType));
        }
        return result;
    }

    /**
     * <h2>获取统计维度轴坐标</h2>
     * @param dimensionType 统计维度
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计维度列表
     */
    public static List<Map<String, Object>> generateDimensionByTypeAndDateType(Integer dimensionType, String startTime,
            String endTime, LocalDateTime startTimeTemp, LocalDateTime endTimeTemp, boolean format) {
        List<Map<String, Object>> result = new LinkedList<>();
        Date start;
        Date end;
        if (startTimeTemp != null) {
            start = DateUtil.parse(startTimeTemp.toString()).toJdkDate();
            end = DateUtil.parse(endTimeTemp.toString()).toJdkDate();
        }else {
            start = DateUtil.parse(startTime).toJdkDate();
            end = DateUtil.parse(endTime).toJdkDate();
        }
        Map<String, Object> dimensionMap;
        if (CountTypeEnum.HOUR.getCode().equals(dimensionType)) {
            // 小时：按小时为维度
            while (start.before(end)|| start.equals(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.beginOfHour(start).toString());
                dimensionMap.put(END_TIME_STR, DateUtil.endOfHour(start).toString());
                result.add(dimensionMap);
                // 后移一个小时
                start = DateUtil.offset(start, DateField.HOUR, 1);
            }
        } else if(CountTypeEnum.DAY.getCode().equals(dimensionType)) {
            // 天：按天为维度
            while (start.before(end) || start.equals(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.beginOfDay(start).toString());
                dimensionMap.put(END_TIME_STR, DateUtil.endOfDay(start).toString());
                if (format) {
                    dimensionMap.put(START_TIME_STR, DateUtil.format(DateUtil.beginOfDay(start), DateStrUtil.FORMAT_YEAR_MONTH_DAY));
                    dimensionMap.put(END_TIME_STR, DateUtil.format(DateUtil.endOfDay(start), DateStrUtil.FORMAT_YEAR_MONTH_DAY));
                }
                result.add(dimensionMap);
                // 后移24小时
                start = DateUtil.offset(start, DateField.HOUR, 24);
            }
        } else if (CountTypeEnum.MONTH.getCode().equals(dimensionType)) {
            // 月：按月为维度
            while (start.before(end)|| start.equals(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.beginOfMonth(start).toString());
                dimensionMap.put(END_TIME_STR, DateUtil.endOfMonth(start).toString());
                if (format) {
                    dimensionMap.put(START_TIME_STR, DateUtil.format(DateUtil.beginOfMonth(start), DateStrUtil.FORMAT_YEAR_MONTH));
                    dimensionMap.put(END_TIME_STR, DateUtil.format(DateUtil.endOfMonth(start), DateStrUtil.FORMAT_YEAR_MONTH));
                }
                result.add(dimensionMap);
                // 后移24小时
                start = DateUtil.offset(start, DateField.MONTH, 1);
            }
        }  else if (CountTypeEnum.YEAR.getCode().equals(dimensionType)) {
            // 年：按年为维度
            while (start.before(end)|| start.equals(end)) {
                dimensionMap = new HashMap<>(2);
                dimensionMap.put(START_TIME_STR, DateUtil.beginOfYear(start).toString());
                dimensionMap.put(END_TIME_STR, DateUtil.endOfYear(start).toString());
                if (format) {
                    dimensionMap.put(START_TIME_STR, DateUtil.format(DateUtil.beginOfYear(start), DateStrUtil.FORMAT_YEAR));
                    dimensionMap.put(END_TIME_STR, DateUtil.format(DateUtil.endOfYear(start), DateStrUtil.FORMAT_YEAR));
                }
                result.add(dimensionMap);
                // 后移12月
                start = DateUtil.offset(start, DateField.MONTH, 12);
            }
        } else {
            throw new IllegalArgumentException(String.format("非法统计维度:[%s]", dimensionType));
        }
        return result;
    }

    public static LocalDateTime changeDataToLocalDateTime(String date){
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return  LocalDateTime.parse(date, dateTimeFormatter);
    }
    public static String endOfThisWeek() {
        return DateUtil.endOfWeek(new Date()).toString();
    }

    public static String beginOfPrevLastWeek() {
        return DateUtil.beginOfWeek(DateUtil.offsetWeek(DateUtil.lastWeek(), -1)).toString();
    }

    public static String endOfPrevLastWeek() {
        return DateUtil.endOfWeek(DateUtil.offsetWeek(DateUtil.lastWeek(), -1)).toString();
    }
}
