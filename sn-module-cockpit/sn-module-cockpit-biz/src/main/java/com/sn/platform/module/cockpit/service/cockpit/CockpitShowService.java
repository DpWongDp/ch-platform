package com.sn.platform.module.cockpit.service.cockpit;

import com.sn.platform.module.assets.api.device.dto.DeviceProductCategoryRespDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountQueryDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountRespDTO;

import java.util.List;
import java.util.Map;

/**
 * 驾驶舱 Service 接口
 *
 * @author ZhangHH
 */
public interface CockpitShowService {
    /**
    * 统计各类设备在离线设备数
    * @param productCategory 产品品类编码逗号分隔一个或多个
    * @return {@link Map<String,Object>}
    * @author ZHH
    */
     List<DeviceProductCategoryRespDTO> analysisSecuritySituation(String productCategory);

     /**
    * 统计各类设备在离线设备数
    * @param securityAlarmCountQueryDTO 查询参数
    * @return {@link Map<String,Object>}
    * @author ZHH
    */
     List<SecurityAlarmCountRespDTO> analysisSecurityAlarmCount(SecurityAlarmCountQueryDTO securityAlarmCountQueryDTO);
}
