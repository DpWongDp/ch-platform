package com.sn.platform.module.security.service.personnelaccess;

import com.sn.platform.module.security.api.personnelaccess.dto.ComeGoStatisticsDTO;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行报表api Service接口
 * @date 2025/1/3
 */
public interface PersonnelAccessReportApiService {

    ComeGoStatisticsDTO getComeGoStatisticsByDeviceIdList(List<String> deviceIdList);
}
