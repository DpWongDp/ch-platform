package com.sn.platform.module.cockpit.service.convenientPassage;

import com.sn.platform.module.security.api.personnelaccess.dto.ComeGoStatisticsDTO;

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
    ComeGoStatisticsDTO countComeGoStatistics(String deviceLocationCode);
}
