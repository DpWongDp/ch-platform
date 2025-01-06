package com.sn.platform.module.cockpit.service.convenientPassage;

import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComGoByDayReqVO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;

import java.util.List;
import java.util.Map;

/**
 * @author 94427
 * @version 1.0
 * @description: bim-便捷通行分析 Service 接口
 * @date 2025/1/3
 */
public interface BimConvenientPassageService {

    /**
     * 人员出入统计
     * 入参为null则查所有区域的统计信息
     * 如果不为null，则按指定区域code进行统计
     * @param deviceLocationCode 区域编码
     * @return 统计信息
     */
    ComeGoStatisticsRespDTO countComeGoStatistics(String deviceLocationCode);

    /**
     * 园区访客出入情况(1个月内按日统计)
     * @param reqVO 请求对象
     * @return 统计结果
     */
    List<Map<String,Object>> countComeGoByDay(ComGoByDayReqVO reqVO);
}
