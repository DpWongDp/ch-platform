package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.json.JSONObject;
import com.sn.platform.module.energy.api.metering.dto.MeteringCommonRankResDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAiAlarmDataRespDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author ZHH
 * @description
 * @date 2024/1/16 15:55
 */
public interface BimAlarmService {

    /**
     * 报表-应急资源管理-右侧上面
     * @return
     */
    JSONObject getEmergency();
    /**
     * 报表-应急资源管理-中间
     * @return
     */
    JSONObject getEmergencyMiddle();
    SecurityAiAlarmDataRespDTO getAiAlarm();

    /**
     * 报表-安全教育统计
     * @return 统计结果
     */
    JSONObject getSafetyEducationCount();

    MeteringCommonRankResDTO analysisWeekTopPlace();

    JSONObject analysisPastYearAlarm();

    List<JSONObject> analysisSecurityAlarmCount();

    /**
     *[
     *     "出入告警",
     *     "人员告警",
     *     "作业告警",
     *     "运输告警",
     *     "环境告警"，
     *     "设备告警"
     * ]
     * [
     *     100,
     *     20,
     *     90,
     *     30,
     *     50,
     *     50,
     *     100
     * ]
     */
    List<BigDecimal> analysisSecurityAlarmTypeCount();
}
