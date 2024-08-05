package com.sn.platform.module.cockpit.service.bim;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimDimensionVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LLD
 * @date 2024/1/11
 */
public interface BimSecurityPostureService {

    /**
     * 风险管控
     * @return
     */
    List<Long> getRiskControl();

    JSONObject getTrafficRecord();



    /**
     * 安全态势
     *         [
     *             {"name":"风险对象","unit":"个","value":"56"},
     *             {"name":"检查任务","unit":"个","value":"56"},
     *             {"name":"AI告警","unit":"次","value":"56"},
     *             {"name":"排查隐患","unit":"个","value":"14"}
     *         ]
     */
    List<BimDimensionVO> getSecuritySituation();

    /**
     * 排查隐患类型(右1)
     *         [
     *             {"value":10,"name":"用电安全"},
     *             {"value":20,"name":"交通用电"},
     *             {"value":20,"name":"高空作业安全"},
     *             {"value":10,"name":"起重运输安全"},
     *             {"value":20,"name":"治安"}
     *         ]
     */
    List<BimDimensionVO> getVulnerabilityRecordByType();

    /**
     * 隐患整改情况(右2)
     * [70,50,75,60,75,60,70]
     */
    List<BigDecimal> getVulnerabilityHanding();

    /**
     * 近一年隐患趋势(右3)
     *         {
     *             "xData":["1月","2月","3月","4月","5月","6月","8月","9月","10月","11月","12月"],
     *             "chartdata":{
     *                 "随手拍":[154,15,20,45,14,21,51,30,15,21,41,10],
     *                 "安全检查":[54,50,160,50,54,24,20,54,67,64,51,170]
     *             }
     *         }
     */
    BimMultiDimensionVO getVulnerabilityTrendByPastYear();


    /**
     *[
     *     [
     *         "张三",
     *         "生产部",
     *         13142154125
     *     ],
     *     [
     *         "李三",
     *         "安全管理部",
     *         13142154125
     *     ],
     *     [
     *         "李四",
     *         "生产部",
     *         13142154125
     *     ],
     *     [
     *         "吴五",
     *         "生产部",
     *         13142154125
     *     ]
     * ]
     */
    List<List<String>> getDutyData();

    /**
     * 隐患整改情况(右2)
     * {
     *     "xData": [
     *         "待整改",
     *         "待验收",
     *         "待复查",
     *         "已整改",
     *         "待再整改"
     *     ],
     *     "chartdata": {
     *         "隐患数": [
     *             200,
     *             50,
     *             160,
     *             500,
     *             170
     *         ]
     *     }
     * }
     */
    BimMultiDimensionVO getVulnerabilityHandingStatus();
}
