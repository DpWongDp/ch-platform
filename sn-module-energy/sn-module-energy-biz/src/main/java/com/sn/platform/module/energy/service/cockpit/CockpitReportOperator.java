package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.nacos.client.naming.utils.CollectionUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.ElectricityPeriodAnalysisRespVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.service.carbondataconfiguration.CarbonDataConfigurationService;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class CockpitReportOperator {

    //运算精度
    static final int CALCULATION_SCALE = 4;
    //显示精度
    static final int DISPLAY_SCALE = 2;
    private final ElectricMeterMapper electricMeterMapper;
    private final WaterMeterMapper waterMeterMapper;
    private final GasMeterMapper gasMeterMapper;
    private final DeviceApi deviceApi;
    private final PropertyDocumentMapper propertyDocumentMapper;
    private final UnitPriceService unitPriceService;
    private final CarbonDataConfigurationService carbonDataConfigurationService;
    private final DeviceLevelMapper deviceLevelMapper;
    /**
     * 获取ES产品的索引名
     *
     * @param deviceCode 设备编码
     * @param energyType 能源类型
     * @return ES索引名
     */
    public String getEsIndexName(String deviceCode, Integer energyType) {
        if (StrUtil.isBlank(deviceCode)) {
            log.warn("设备编码为空");
            return null;
        }

        try {
            // 获取设备信息
            DeviceRespDTO device = deviceApi.getByDeviceCode(DeviceQueryRespDTO.of()
                            .setDeviceCode(deviceCode))
                    .getCheckedData();

            if (Objects.isNull(device) || StrUtil.isBlank(device.getProductId())) {
                log.warn("未找到设备信息或产品ID为空, deviceCode: {}", deviceCode);
                return null;
            }

            // 根据设备类型直接获取对应索引名
            String indexName = switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT -> {
                    String index = ElectricMeterMapper.getAndFormatIndexNameAlias.get(device.getProductId());
                    yield electricMeterMapper.existsIndex(index) ? index : null;
                }
                case WATER -> {
                    String index = WaterMeterMapper.getAndFormatIndexNameAlias.get(device.getProductId());
                    yield waterMeterMapper.existsIndex(index) ? index : null;
                }
                case GAS -> {
                    String index = GasMeterMapper.getAndFormatIndexNameAlias.get(device.getProductId());
                    yield gasMeterMapper.existsIndex(index) ? index : null;
                }
            };

            if (StrUtil.isBlank(indexName)) {
                log.warn("未找到有效的索引名称, deviceCode: {}, deviceType: {}",
                        deviceCode, device.getDeviceType());
            }
            return indexName;

        } catch (Exception e) {
            log.error("获取索引名称失败, deviceCode: {}", deviceCode, e);
            return null;
        }
    }

    /**
     * 能源ES历史数据-价格-指定的起始日期区间(Long timeStamp)内计算对应能源类型下的价格 去ES筛符合时间的数据 最好转成timeStamp 否则有暂时解决不了的问题
     *
     * @param indexName
     * @param startTime
     * @param deviceCodes 设备编号列表
     * @param endTime
     * @param price
     * @return
     */
    public BigDecimal calculatePeriodCost(List<String> deviceCodes, String indexName, Long startTime,
                                          Long endTime, BigDecimal price, Integer energyType) {
        try {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(indexName);
            if(ObjectUtil.isNotNull(startTime) && ObjectUtil.isNotNull(endTime)){
                queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);
            }
            queryWrapper.in(ElectricMeterDocument::getDeviceCode, deviceCodes);


            List<ElectricMeterDocument> documents = switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT -> electricMeterMapper.selectList(queryWrapper);
                case WATER -> waterMeterMapper.selectList(queryWrapper);
                case GAS -> gasMeterMapper.selectList(queryWrapper);
                default -> throw new IllegalArgumentException();
            };
            return documents.stream()
                    .map(ElectricMeterDocument::getCost)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
        } catch (Exception e) {
            log.error("计算时间段成本失败, 时间范围: {} - {}", startTime, endTime, e);
            return BigDecimal.ZERO;
        }
    }


    /**
     * 能源ES历史数据-使用量-计算指定时间区间内对应能源类型的用量
     *
     * @param indexName   ES索引名称
     * @param deviceCodes 设备编号列表
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param energyType  能源类型
     * @return 时间区间内的用能总量
     */
    public BigDecimal calculatePeriodUsage(List<String> deviceCodes, String indexName, Long startTime,
                                           Long endTime, Integer energyType) {
        try {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(indexName);
            if(ObjectUtil.isNotNull(startTime) && ObjectUtil.isNotNull(endTime)){
                queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);
            }
            queryWrapper.in(ElectricMeterDocument::getDeviceCode, deviceCodes);

            List<ElectricMeterDocument> documents = switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT -> electricMeterMapper.selectList(queryWrapper);
                case WATER -> waterMeterMapper.selectList(queryWrapper);
                case GAS -> gasMeterMapper.selectList(queryWrapper);
                default -> throw new IllegalArgumentException("不支持的能源类型: " + energyType);
            };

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


    /**
     * 通用物模型ES历史数据-计算指定时间区间内的物模型属性值
     *
     * @param deviceIds 设备ID列表
     * @param indexName ES索引名称
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param attrCode  物模型属性code
     * @return 时间区间内的属性值总和
     */
    //TODO 后续会往物模型ES历史数据 PropertyDocument 加入deviceCode字段 统一查询路径 做个标记 后续再做优化
    public BigDecimal calculatePropPeriodUsage(List<String> deviceIds, String indexName, Long startTime,
                                               Long endTime, String attrCode) {
        try {
            LambdaEsQueryWrapper<PropertyDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(indexName);
            queryWrapper.between(PropertyDocument::getTimestamp, startTime, endTime);
            queryWrapper.in(PropertyDocument::getDeviceId, deviceIds);
            queryWrapper.eq(PropertyDocument::getProperty, attrCode);

            List<PropertyDocument> documents = propertyDocumentMapper.selectList(queryWrapper);

            return documents.stream()
                    .map(PropertyDocument::getNumberValue)
                    .filter(ObjectUtil::isNotEmpty)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .setScale(CALCULATION_SCALE, RoundingMode.HALF_UP);
        } catch (Exception e) {
            log.error("计算时间段属性值失败, 时间范围: {} - {}, 属性: {}",
                    startTime, endTime, attrCode, e);
            return BigDecimal.ZERO;
        }
    }


    /**
     * 通用物模型ES历史数据-对应产品物模型的索引名
     *
     * @param deviceId 设备Id
     * @return ES索引名
     */
    public String getPropEsIndexName(String deviceId) {
        return Optional.ofNullable(deviceId)
                .map(id -> deviceApi.getDevice(id).getCheckedData())
                .map(DeviceRespDTO::getProductId)
                .filter(StrUtil::isNotBlank)
                .map(productId -> {
                    String indexName = PropertyDocumentMapper.getAndFormatIndexNameAlias.get(productId);
                    if (StrUtil.isBlank(indexName)) {
                        log.warn("未找到有效的索引名称, productId: {}", productId);
                        return null;
                    }
                    if (!propertyDocumentMapper.existsIndex(indexName)) {
                        log.warn("索引不存在, productId: {}, indexName: {}", productId, indexName);
                        return null;
                    }
                    return indexName;
                })
                .orElseGet(() -> {
                    log.warn("获取索引名称失败, deviceId: {}", deviceId);
                    return null;
                });
    }


    /**
     * 获取单价并转换为BigDecimal
     * todo unitPriceService 应该增加个startTime endTime获取单价的方法 有时候取的是一个时间范围 这里的单价按当前时间算 还是按全局入参选中的时间选有待考究
     */
    public BigDecimal getUnitPrice(LocalDateTime endTime, Integer energyType) {
        try {
            return Optional.ofNullable(unitPriceService.getEffectUnitPrice(endTime, energyType))
                    .map(UnitPriceDO::getUnitPrice)
                    .filter(StrUtil::isNotBlank)
                    .map(BigDecimal::new)
                    .orElseGet(() -> {
                        log.warn("未找到有效单价, endTime: {}, energyType: {}", endTime, energyType);
                        return BigDecimal.ZERO;
                    });
        } catch (Exception e) {
            log.error("获取单价失败, endTime: {}, energyType: {}", endTime, energyType, e);
            return BigDecimal.ZERO;
        }
    }


    /**
     * 获取碳排放因子
     *
     * @param energyType 能源类型
     * @return 碳排放因子，如果未配置则返回0
     */
    public BigDecimal getCarbonFactor(Integer energyType) {
        try {
            return carbonDataConfigurationService.getAllCarbonDataConfigurationList().stream()
                    .filter(config -> Objects.equals(config.getType(), energyType))
                    .findFirst()
                    .map(config -> {
                        if (StrUtil.isBlank(config.getCarbonDioxide())) {
                            log.warn("碳排放因子值为空, energyType: {}", energyType);
                            return BigDecimal.ZERO;
                        }
                        return new BigDecimal(config.getCarbonDioxide());
                    })
                    .orElseGet(() -> {
                        log.warn("未找到碳排放因子配置, energyType: {}", energyType);
                        return BigDecimal.ZERO;
                    })
                    .setScale(CockpitReportOperator.CALCULATION_SCALE, RoundingMode.HALF_UP);
        } catch (Exception e) {
            log.error("获取碳排放因子失败, energyType: {}", energyType, e);
            return BigDecimal.ZERO;
        }
    }

    /**
     * 统计指定设备在时间段内的尖峰平谷使用量
     *
     * @param deviceCodes    设备编号列表
     * @param indexName      ES索引名
     * @param priceStartTime 开始时间戳
     * @param priceEndTime   结束时间戳
     * @param energyType     能源类型
     * @return 尖峰平谷使用量
     */
    public ElectricityPeriodAnalysisRespVO peakValleyTimeStats(List<String> deviceCodes, String indexName,
                                                               Long priceStartTime, Long priceEndTime, Integer energyType) {
        if (CollectionUtils.isEmpty(deviceCodes) || StringUtils.isBlank(indexName)) {
            return new ElectricityPeriodAnalysisRespVO();
        }

        try {
            LambdaEsQueryWrapper<ElectricMeterDocument> wrapper = new LambdaEsQueryWrapper<>();
            wrapper.indexName(indexName)
                    .in(ElectricMeterDocument::getDeviceCode, deviceCodes)
                    .between(ElectricMeterDocument::getTimestamp, priceStartTime, priceEndTime)
                    .eq(ElectricMeterDocument::getType, energyType);

            ElectricityPeriodAnalysisRespVO result = new ElectricityPeriodAnalysisRespVO();
            List<ElectricMeterDocument> documents = switch (EnergyTypeConstants.ofKey(energyType)) {
                case ELECT -> electricMeterMapper.selectList(wrapper);
                case WATER -> waterMeterMapper.selectList(wrapper);
                case GAS -> gasMeterMapper.selectList(wrapper);
                default -> Collections.emptyList();
            };

            // 累加对应尖峰平谷用电量
            documents.forEach(doc -> {
                result.setPeakUsage(NumberUtil.add(result.getPeakUsage(), doc.getSharpTotal()));
                result.setHighUsage(NumberUtil.add(result.getHighUsage(), doc.getPeakTotal()));
                result.setNormalUsage(NumberUtil.add(result.getNormalUsage(), doc.getFlatTotal()));
                result.setValleyUsage(NumberUtil.add(result.getValleyUsage(), doc.getValleyTotal()));
            });

            return result;

        } catch (Exception e) {
            log.error("统计尖峰平谷使用量失败: deviceCodes={}, timeRange={}-{}",
                    deviceCodes, priceStartTime, priceEndTime, e);
            return new ElectricityPeriodAnalysisRespVO();

        }
    }



    /**
     * 获取父级设备编号列表
     *
     * @param energyType 能源类型
     * @return 设备编号列表，无数据返回空列表
     */
    public List<String> getParentDeviceCodes(Integer energyType) {
        // 获取能源设备父级数据
        List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                new LambdaQueryWrapper<DeviceLevelDO>()
                        .eq(DeviceLevelDO::getType, energyType)
                        .eq(DeviceLevelDO::getParentId, 0L)
        );

        if (CollUtil.isEmpty(devices)) {
            return Collections.emptyList();
        }

        // 获取设备编号列表
        return devices.stream()
                .map(DeviceLevelDO::getDeviceCode)
                .collect(Collectors.toList());
    }
}
