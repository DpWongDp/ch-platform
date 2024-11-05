package com.sn.platform.framework.common.util.number;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 数字的工具类，补全 {@link NumberUtil} 的功能
 *
 * @author 芋道源码
 */
public class NumberUtils {

    public static Long parseLong(String str) {
        return StrUtil.isNotEmpty(str) ? Long.valueOf(str) : null;
    }

    public static Integer parseInt(String str) {
        return StrUtil.isNotEmpty(str) ? Integer.valueOf(str) : null;
    }

    /**
     * 通过经纬度获取地球上两点之间的距离
     *
     * 参考 <<a href="https://gitee.com/dromara/hutool/blob/1caabb586b1f95aec66a21d039c5695df5e0f4c1/hutool-core/src/main/java/cn/hutool/core/util/DistanceUtil.java">DistanceUtil</a>> 实现，目前它已经被 hutool 删除
     *
     * @param lat1 经度1
     * @param lng1 纬度1
     * @param lat2 经度2
     * @param lng2 纬度2
     * @return 距离，单位：千米
     */
    public static double getDistance(double lat1, double lng1, double lat2, double lng2) {
        double radLat1 = lat1 * Math.PI / 180.0;
        double radLat2 = lat2 * Math.PI / 180.0;
        double a = radLat1 - radLat2;
        double b = lng1 * Math.PI / 180.0 - lng2 * Math.PI / 180.0;
        double distance = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a / 2), 2)
                + Math.cos(radLat1) * Math.cos(radLat2)
                * Math.pow(Math.sin(b / 2), 2)));
        distance = distance * 6378.137;
        distance = Math.round(distance * 10000d) / 10000d;
        return distance;
    }

    /**
     * 提供精确的乘法运算
     *
     * 和 hutool {@link NumberUtil#mul(BigDecimal...)} 的差别是，如果存在 null，则返回 null
     *
     * @param values 多个被乘值
     * @return 积
     */
    public static BigDecimal mul(BigDecimal... values) {
        for (BigDecimal value : values) {
            if (value == null) {
                return null;
            }
        }
        return NumberUtil.mul(values);
    }
    
    /**
     * <h1>计算环比</h1><br>
     * 环比增长率 =（本期数－上期数）/ 上期数 ×100%
     *
     * @param current  本期数
     * @param previous 上期数
     * @return 没有本期数则为 -100；没有上期数则为 100；如果都有则按照公式计算(结果为百分数，移除'%')
     */
    public static BigDecimal getRingRate(BigDecimal current, BigDecimal previous) {
        if (ObjectUtil.isNull(current) || ObjectUtil.equals(BigDecimal.ZERO, current)) {
            return BigDecimal.valueOf(-100);
        }
        if (ObjectUtil.isNull(previous) || ObjectUtil.equals(BigDecimal.ZERO, previous)) {
            return BigDecimal.valueOf(100);
        }
        return current.subtract(previous)
                .divide(previous, 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
    }
    
    /**
     * <h1>计算同比</h1><br>
     * 同比增长率＝（本期数－同期数）/ 同期数×100%
     *
     * @param current      本期数
     * @param homochronous 同期数
     * @return 没有本期数则为 -100；没有同期数则为 100；如果都有则按照公式计算(结果为百分数，移除'%')
     */
    public static BigDecimal getSameRate(BigDecimal current, BigDecimal homochronous) {
        if (ObjectUtil.isNull(current) || ObjectUtil.equals(BigDecimal.ZERO, current)) {
            return BigDecimal.valueOf(-100);
        }
        if (ObjectUtil.isNull(homochronous) || ObjectUtil.equals(BigDecimal.ZERO, homochronous)) {
            return BigDecimal.valueOf(100);
        }
        return current.subtract(homochronous)
                .divide(homochronous, 2, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
    }
}
