package com.sn.platform.module.energy.service.locationdevicerelation;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.collection.CollectionUtils;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * <h1>区域用能操作类</h1>
 * @author laona
 * @date 2024/11/27
 */
@Slf4j
@Component
public class LocationDeviceRelationOperator {

    @Resource
    private DeviceApi deviceApi;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private LocationDeviceRelationService locationDeviceRelationService;

    /**
     * 查询所有绑定设备
     *
     * @param locationId 区域 id
     * @return 绑定关系信息
     */
    public List<LocationDeviceRelationDO> getLocationDeviceRelations(@Valid @NotNull String locationId, Integer type) {
        return getLocationDeviceRelations(Collections.singletonList(locationId), type);
    }

    /**
     * 查询所有绑定设备
     *
     * @param ids 区域 ids
     * @return 绑定关系信息
     */
    public List<LocationDeviceRelationDO> getLocationDeviceRelations(@Valid @NotNull Collection<String> ids, Integer type) {
        return locationDeviceRelationService.list(
                Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                        .in(LocationDeviceRelationDO::getLocationId, ids)
                        .eq(LocationDeviceRelationDO::getType, type)
        );
    }

    /**
     * 获取产品信息集合
     *
     * @param deviceIds 设备ids
     * @return {@link DeviceProductInfoDTO} 产品信息
     */
    public List<DeviceProductInfoDTO> getProductInfos(Collection<String> deviceIds) {
        if (org.apache.commons.collections.CollectionUtils.isEmpty(deviceIds)) {
            return Collections.emptyList();
        }
        CommonResult<List<DeviceProductInfoDTO>> commonResult = deviceApi.getProductInfoByDeviceIds(deviceIds);
        return commonResult.getUncheckedData();
    }

    @NotNull
    public Set<String> getIndexNames(List<DeviceProductInfoDTO> productInfoList) {
        return CollectionUtils.convertSet(productInfoList, DeviceProductInfoDTO::getId)
                .stream().map(String::valueOf)
                .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
    }
}
