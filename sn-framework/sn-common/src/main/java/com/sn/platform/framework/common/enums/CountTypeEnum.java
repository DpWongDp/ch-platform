package com.sn.platform.framework.common.enums;

import lombok.Getter;
import org.springframework.util.ObjectUtils;

/**
 * <h1>分析统计类型</h1>
 *
 * 推荐使用 DateIntervalEnum
 * @see com.sn.platform.framework.common.enums.DateIntervalEnum
 * @author laona
 * @since 2023/5/6
 */
@Deprecated(since = "2024年10月30日")     // 可以使用
@Getter
public enum CountTypeEnum {

    /**
     * 按年统计
     */
    YEAR(1, "year"),
    /**
     * 按月统计
     */
    MONTH(2, "month"),
    /**
     * 按天统计
     */
    DAY(3, "day"),
    /**
     * 按小时统计
     */
    HOUR(4, "hour"),
    /**
     * 按分钟统计
     */
    MINUTE(5, "minute"),

    WEEK(6, "week");

    /**
     * 唯一编码
     */
    private final Integer code;
    /**
     * 属性值
     */
    private final String value;

    CountTypeEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }

    /**
     * <h2>通过 code 唯一编码转换成 {@link CountTypeEnum} 分析统计类型枚举类 </h2>
     * @param code 唯一编码
     * @return {@link CountTypeEnum} 分析统计类型枚举类
     */
    public static CountTypeEnum valueOf(Integer code) {
        for (CountTypeEnum ast : CountTypeEnum.values()) {
            if (ObjectUtils.nullSafeEquals(ast.getCode(), code)) {
                return ast;
            }
        }
        return null;
    }

    /**
     * <h2>通过 code 唯一编码转换成 {@link CountTypeEnum} 分析统计类型枚举类 </h2>
     * @param value 唯一编码
     * @return {@link CountTypeEnum} 分析统计类型枚举类
     */
    public static CountTypeEnum of(String value) {
        for (CountTypeEnum ast : CountTypeEnum.values()) {
            if (ObjectUtils.nullSafeEquals(ast.getValue(), value)) {
                return ast;
            }
        }
        return null;
    }

}
