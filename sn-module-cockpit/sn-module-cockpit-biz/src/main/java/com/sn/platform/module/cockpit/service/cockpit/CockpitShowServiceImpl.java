package com.sn.platform.module.cockpit.service.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCategoryRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountQueryDTO;
import com.sn.platform.module.security.api.security.dto.SecurityAlarmCountRespDTO;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * 驾驶舱 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class CockpitShowServiceImpl implements CockpitShowService {

    @Resource
    private DeviceApi deviceApi;
    @Resource
    private SecurityApi securityApi;
    @Override
    public List<DeviceProductCategoryRespDTO> analysisSecuritySituation(String productCategory) {
        CommonResult<List<DeviceProductCategoryRespDTO>> re = deviceApi.analysisSecuritySituation(productCategory);
        if (re.isSuccess()) {
            return re.getData();
        }else {
            return Collections.emptyList();
        }
    }

    @Override
    public List<SecurityAlarmCountRespDTO> analysisSecurityAlarmCount(SecurityAlarmCountQueryDTO queryDTO) {
        CommonResult<List<SecurityAlarmCountRespDTO>> re = securityApi.analysisSecurityAlarmCount(queryDTO);
        if (re.isSuccess()) {
            return re.getData();
        }else {
            return Collections.emptyList();
        }
    }
}
