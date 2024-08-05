package com.sn.platform.framework.common.enums;

public interface DataTypeConstants {
    /**
     * 近24小时(按小时算)
     */
    int BEFORE_ONE_WEEK_BY_HOUR = 24;
    /**
     * 近七天(按天算)
     */
    int BEFORE_ONE_WEEK_BY_DAY = 7;
    /**
     * 近一个月(按天算)
     */
    int BEFORE_ONE_MONTH_BY_DAY = 30;
    /**
     * 近一年(按月算)
     */
    int BEFORE_ONE_YEAR_BY_MONTH = 12;
    /**
     * 开始时间 key
     */
    String KEY_START_TIME = "startTime";
    /**
     * 结束时间 key
     */
    String KEY_END_TIME = "endTime";
}
