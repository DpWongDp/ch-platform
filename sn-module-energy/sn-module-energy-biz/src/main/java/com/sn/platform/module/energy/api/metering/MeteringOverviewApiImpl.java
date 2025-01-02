package com.sn.platform.module.energy.api.metering;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyGroupCountReqDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyUsageOverViewDTO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.service.cockpit.CockpitReportOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 能耗概览API
 * @author LLD
 * @date 2024/1/12
 */
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeteringOverviewApiImpl implements MeteringOverviewApi{

    private final LocationMapper locationMapper;
    private final LocationDeviceRelationMapper locationDeviceRelationMapper;
    private final DeviceApi deviceApi;
    private final CockpitReportOperator cockpitReportOperator;

    public MeteringOverviewApiImpl(LocationMapper locationMapper, LocationDeviceRelationMapper locationDeviceRelationMapper,
                                   DeviceApi deviceApi, CockpitReportOperator cockpitReportOperator) {
        this.locationMapper = locationMapper;
        this.locationDeviceRelationMapper = locationDeviceRelationMapper;
        this.deviceApi = deviceApi;
        this.cockpitReportOperator = cockpitReportOperator;
    }

    @Override
    @TenantIgnore
    public CommonResult<List<EnergyUsageOverViewDTO>> getBuildingEnergyUsage(EnergyGroupCountReqDTO reqDTO) {
        //1. 根据当前租户Id 获取到园区下的父级区域List
        List<LocationDO> parentLocations = locationMapper.selectList(
                new LambdaQueryWrapper<LocationDO>()
                        .eq(LocationDO::getParentId, 0L)
        );

        // 2. 遍历园区下计算用量
        List<EnergyUsageOverViewDTO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;


        for (LocationDO parentLocation : parentLocations) {
            // 2.1 获取该园区下的区域用能配置关联关系
            List<LocationDeviceRelationDO> devices = locationDeviceRelationMapper.selectList(
                    new LambdaQueryWrapper<LocationDeviceRelationDO>()
                            .eq(LocationDeviceRelationDO::getType, reqDTO.getEnergyType())
                            .eq(LocationDeviceRelationDO::getLocationId, parentLocation.getId())
            );


            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            List<String> deviceIds = devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(deviceIds)) {
                log.warn("没有找到需要查询的设备ID");
                return CommonResult.success(Collections.emptyList());
            }

            List<DeviceRespDTO> deviceRespList = deviceApi.getDeviceListByIds(deviceIds).getCheckedData();

            // 转换为设备编码
            List<String> deviceCodes = CollUtil.isEmpty(deviceRespList) ? Collections.emptyList() :
                    deviceRespList.stream()
                            .map(DeviceRespDTO::getDeviceCode)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());
            String firstDeviceCode = deviceCodes.stream().filter(StrUtil::isNotBlank).findFirst().orElse(null);

            // 2.2 获取索引名称
            String indexName = cockpitReportOperator.getEsIndexName(firstDeviceCode, reqDTO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(deviceCodes, indexName,
                    LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                    LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime()), reqDTO.getEnergyType());

            result.add(new EnergyUsageOverViewDTO()
                    .setName(parentLocation.getName())
                    .setUsage(usage));

            totalUsage = totalUsage.add(usage);
        }

        return CommonResult.success(result);
    }


}
