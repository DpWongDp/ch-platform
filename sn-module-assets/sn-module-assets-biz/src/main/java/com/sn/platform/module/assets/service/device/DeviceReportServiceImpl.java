package com.sn.platform.module.assets.service.device;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备报表统计 Service 实现类
 * @date 2024/11/1
 */
@Service
public class DeviceReportServiceImpl implements DeviceReportService{

    @Resource
    private DeviceMapper deviceMapper;

    @Override
    public List<DeviceStatisticsResultDTO> getStatusTotal(Long tenantId) {
        //设置当前租户
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);
        return deviceMapper.countStatusTotal();
    }
}
