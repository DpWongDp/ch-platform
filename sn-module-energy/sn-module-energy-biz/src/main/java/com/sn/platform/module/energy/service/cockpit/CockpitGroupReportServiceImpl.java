package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceRelationService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <h1>能效驾驶舱-集团侧报表</h1>
 * 不需要接口层
 * @author laona
 * @since 2024-10-29
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CockpitGroupReportServiceImpl {
    
    private final TenantApi tenantApi;
    private final ElectricMeterMapper electricMeterMapper;
    private final DeviceApi deviceApi;
    private final LocationDeviceRelationService locationDeviceRelationService;
    
    /**
     * 能耗统计-各园区用电占比
     *
     * @return [{"key":"摩登大厦", "value": "1000"}, {"key":"京广协同中心", "value": "2000"}]
     */
    public List<KeyValue<String, Object>> statisticEachParkElectric() {
        List<KeyValue<String, Object>> resultList = new ArrayList<>();
        // 1. 获取所有租户信息
        List<TenantRespDTO> tenantRespDTOList = tenantApi.getTenantList().getCheckedData();
        // 保存旧的租户信息
        Long oldTenantId = TenantContextHolder.getTenantId();
        for (TenantRespDTO tenantRespDTO : tenantRespDTOList) {
            if (ObjectUtil.isNull(tenantRespDTO) || ObjectUtil.isNull(tenantRespDTO.getId())) {
                continue;
            }
            // mock tenant id
            TenantContextHolder.setTenantId(tenantRespDTO.getId());
            // // 2. 通过租户获取到默认操作人
            // AdminUserRespDTO userRespDTO = userApi.getProcessUser().getCheckedData();
            // locationDeviceRelationService.get
            // 3. 轮询租户的所有设备(电表) FIXME: 通过区域还是仪表层级统计？
            List<DeviceRespDTO> deviceRespDTOList = deviceApi.getDeviceList(DeviceQueryRespDTO.of()).getCheckedData();
            Set<String> indexNames = deviceRespDTOList.stream()
                    .map(pro -> String.valueOf(pro.getId()))
                    .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(electricMeterMapper::existsIndex)
                    .collect(Collectors.toSet());
            if (CollUtil.isEmpty(indexNames)) {
                log.debug("[statisticEachParkElectric] current tenant have not devices log");
                return resultList;
            }
            // 4. 求和填充到 keyValue 中 {key:'', value:''}
            TenantContextHolder.setTenantId(oldTenantId);
        }
        return resultList;
    }
    
    public List<KeyValue<String, Object>> statisticEachParkWater() {
        return null;
    }
}
