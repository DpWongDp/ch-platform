package com.sn.platform.module.event.controller.admin.centerorder.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author ZHH
 * @description 事件中心查询待处理事件统计
 * @date 2023/11/13 11:27
 */
@Data
public class CenterOrderCounterVO implements Serializable {

    /**
     * 总值
     */
    private String total;
    /**
     * 日环比
     * 环比是与上一个相邻统计周期相比较，表明统计指标逐期的发展变化 , 可以理解为第 n 月与第 n-1 月的比较。
     * 计算公式：环比增长率 =（本期数－上期数）／上期数 ×100%
     */
    private String dayOverRate;
    /**
     * 周环比
     * 环比是与上一个相邻统计周期相比较，表明统计指标逐期的发展变化 , 可以理解为第 n 月与第 n-1 月的比较。
     * 计算公式：环比增长率 =（本期数－上期数）／上期数 ×100%
     */
    private String weekOverRate;

    /**
     * 日均处理数
     */
    private String avgCount;

}
