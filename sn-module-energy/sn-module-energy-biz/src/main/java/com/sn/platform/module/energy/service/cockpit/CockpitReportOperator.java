package com.sn.platform.module.energy.service.cockpit;

import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/**
 *
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class CockpitReportOperator {

    private final ElectricMeterMapper electricMeterMapper;
    private final WaterMeterMapper waterMeterMapper;
    private final GasMeterMapper gasMeterMapper;
    private final DeviceApi deviceApi;

    //运算精度
    static final int CALCULATION_SCALE = 4;

    //显示精度
    static final int DISPLAY_SCALE = 2;

    /**
     * 获取ES 产品的所有索引名
     *
     * @param devices
     * @param energyType
     * @return
     */

    public String getIndexNameByDeviceLevel(List<DeviceLevelDO> devices, Integer energyType) {
        return switch (EnergyTypeConstants.ofKey(energyType)) {
            case ELECT -> devices.stream()
                    .map(device -> String.valueOf(device.getDeviceCode()))
                    .map(devCode -> deviceApi.getByDeviceCode(DeviceQueryRespDTO.of()
                            .setDeviceCode(devCode)
                    ).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(electricMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            case WATER -> devices.stream()
                    .map(device -> String.valueOf(device.getDeviceCode()))
                    .map(devCode -> deviceApi.getByDeviceCode(DeviceQueryRespDTO.of()
                            .setDeviceCode(devCode)
                    ).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(WaterMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(waterMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            case GAS -> devices.stream()
                    .map(device -> String.valueOf(device.getDeviceCode()))
                    .map(devCode -> deviceApi.getByDeviceCode(DeviceQueryRespDTO.of()
                            .setDeviceCode(devCode)
                    ).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(GasMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(gasMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            default -> {
                log.warn("不支持的能源类型: {}", energyType);
                yield null;
            }
        };
    }


    /**
     * 获取ES 产品的所有索引名
     *
     * @param devices
     * @param energyType
     * @return
     */

    public String getIndexNameByLocationDevice(List<LocationDeviceRelationDO> devices, Integer energyType) {
        return switch (EnergyTypeConstants.ofKey(energyType)) {
            case ELECT -> devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .map(deviceId -> deviceApi.getDevice(deviceId).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(ElectricMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(electricMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            case WATER -> devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .map(deviceId -> deviceApi.getDevice(deviceId).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(WaterMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(waterMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            case GAS -> devices.stream()
                    .map(LocationDeviceRelationDO::getDeviceId)
                    .map(deviceId -> deviceApi.getDevice(deviceId).getCheckedData())
                    .map(DeviceRespDTO::getProductId)
                    .map(GasMeterMapper.getAndFormatIndexNameAlias::get)
                    .filter(gasMeterMapper::existsIndex)
                    .findFirst()
                    .orElse(null);
            default -> {
                log.warn("不支持的能源类型: {}", energyType);
                yield null;
            }
        };
    }

    /**
     * 指定的起始日期区间(Long timeStamp)内计算对应能源类型下的价格 去ES筛符合时间的数据 最好转成timeStamp 否则有暂时解决不了的问题
     *
     * @param indexName
     * @param startTime
     * @param endTime
     * @param price
     * @return
     */
    public BigDecimal calculatePeriodCost(String indexName, Long startTime,
                                          Long endTime, BigDecimal price, Integer energyType) {
        try {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(indexName);
            queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);

            List<ElectricMeterDocument> documents;
            switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT:
                    documents = electricMeterMapper.selectList(queryWrapper);
                    break;
                case WATER:
                    documents = waterMeterMapper.selectList(queryWrapper);
                    break;
                case GAS:
                    documents = gasMeterMapper.selectList(queryWrapper);
                    break;
                default:
                    throw new IllegalArgumentException();
            }
            return documents.stream()
                    .map(ElectricMeterDocument::getValue)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .multiply(price)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
        } catch (Exception e) {
            log.error("计算时间段成本失败, 时间范围: {} - {}", startTime, endTime, e);
            return BigDecimal.ZERO;
        }
    }


    /**
     * 计算指定时间区间内对应能源类型的用量
     *
     * @param indexName  ES索引名称
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @param energyType 能源类型
     * @return 时间区间内的用能总量
     */
    public BigDecimal calculatePeriodUsage(String indexName, Long startTime,
                                           Long endTime, Integer energyType) {
        try {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(indexName);
            queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);

            List<ElectricMeterDocument> documents;
            switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT:
                    documents = electricMeterMapper.selectList(queryWrapper);
                    break;
                case WATER:
                    documents = waterMeterMapper.selectList(queryWrapper);
                    break;
                case GAS:
                    documents = gasMeterMapper.selectList(queryWrapper);
                    break;
                default:
                    throw new IllegalArgumentException("不支持的能源类型: " + energyType);
            }

            return documents.stream()
                    .map(ElectricMeterDocument::getValue)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
        } catch (Exception e) {
            log.error("计算时间段用能量失败, 时间范围: {} - {}", startTime, endTime, e);
            return BigDecimal.ZERO;
        }
    }
}
