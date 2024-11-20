package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONObject;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
public interface BimProductService {

    /**
     * [
     *     2,
     *     48,
     *     80
     * ]
     */
    List<BigDecimal> getProcessProgressOverview(Integer processType);

    /**
     *[
     *     [
     *         "管节回圆",
     *         "个数",
     *         100,
     *         20
     *     ],
     *     [
     *         "坡口切割",
     *         "面积",
     *         100,
     *         20
     *     ],
     *     [
     *         "纵缝焊接",
     *         "焊缝",
     *         100,
     *         20
     *     ],
     *     [
     *         "环缝焊接",
     *         "焊缝",
     *         100,
     *         20
     *     ]
     * ]
     */
    List<List<Object>> getProcessPlan(Integer processType);

    /**
     *
     * {
     *     "xData": [
     *         "20231月",
     *         "20232月",
     *         "20233月",
     *         "20234月",
     *         "20235月",
     *         "20236月"
     *     ],
     *     "chartdata": {
     *         "已完成": [
     *             5,
     *             25,
     *             45,
     *             95,
     *             15,
     *             75
     *         ],
     *         "未完成": [
     *             20,
     *             40,
     *             60,
     *             100,
     *             50,
     *             70
     *         ]
     *     }
     * }
     */
    BimMultiDimensionVO getSixMonthProcessPlan(Integer processType);

    /**
     * [
     *     {
     *         "value": 50,
     *         "name": "已完成"
     *     },
     *     {
     *         "value": 50,
     *         "name": "未完成"
     *     }
     * ]
     */
    List<JSONObject> getThisWeekProcessProgress(Integer processType);

    /**
     * [
     *     {
     *         "x": "1月",
     *         "y": 48
     *     },
     *     {
     *         "x": "2月",
     *         "y": 40
     *     },
     *     {
     *         "x": "3月",
     *         "y": 24
     *     },
     *     {
     *         "x": "4月",
     *         "y": 48
     *     },
     *     {
     *         "x": "5月",
     *         "y": 49
     *     },
     *     {
     *         "x": "6月",
     *         "y": 58
     *     }
     * ]
     */
    List<JSONObject> getWeekVolumeRate(Integer processType);

    /**
     * [
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 80,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 90,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 95,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 95,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 60,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 70,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 60,
     *         "column4": "100m"
     *     },
     *     {
     *         "column1": "三航防城港钢管桩",
     *         "column2": "B02-5-切割",
     *         "column3": 55,
     *         "column4": "100m"
     *     }
     * ]
     */
    List<JSONObject> getThisWeekProductPlan(Integer processType);

    /**
     * [
     *     {
     *         "value": 10,
     *         "name": "运行"
     *     },
     *     {
     *         "value": 10,
     *         "name": "工作"
     *     },
     *     {
     *         "value": 1,
     *         "name": "故障"
     *     },
     *     {
     *         "value": 1,
     *         "name": "离线"
     *     }
     * ]
     * @param processType 生产工艺类型
     * @return
     */
    List<JSONObject> getDetailProcessProgress(Integer processType);

    /**
     *n[
     *     {
     *         "name": "计划总数",
     *         "unit": "个",
     *         "value": "100"
     *     },
     *     {
     *         "name": "完成率",
     *         "unit": "%",
     *         "value": "80"
     *     },
     *     {
     *         "name": "已完成",
     *         "unit": "个",
     *         "value": "80"
     *     },
     *     {
     *         "name": "未完成",
     *         "unit": "个",
     *         "value": "20"
     *     }
     * ]
     */
    List<JSONObject>  getThisWeekProductPlanDetail(Integer processType);
}
