package com.sn.platform.module.assets.service.device;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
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
    @TenantIgnore
    public List<DeviceStatisticsResultDTO> getStatusTotal(Long tenantId) {
        if(ObjectUtil.isNull(tenantId)){
            //如果入参为null,默认查全部
            TenantContextHolder.setIgnore(true);
        }else {
            //有入参则只查当前租户
            TenantContextHolder.setTenantId(tenantId);
            TenantContextHolder.setIgnore(false);
        }
        return deviceMapper.countStatusTotal();
    }
}
