package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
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

            log.info("类型转换{}", EnergyTypeConstants.ofKey(energyType));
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
                default -> {
                    log.warn("不支持的设备类型: {}, deviceCode: {}", device.getDeviceType(), deviceCode);
                    yield null;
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
     * 指定的起始日期区间(Long timeStamp)内计算对应能源类型下的价格 去ES筛符合时间的数据 最好转成timeStamp 否则有暂时解决不了的问题
     * 导入抄表数据时 虽然价格已经算好进去了 但随着时间的推移 价格会变，导致计算出来的费用也变，所以这里需要把价格也传过来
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
            queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);
            queryWrapper.in(ElectricMeterDocument::getDeviceCode, deviceCodes);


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
            queryWrapper.between(ElectricMeterDocument::getCollectionTime, startTime, endTime);
            queryWrapper.in(ElectricMeterDocument::getDeviceCode, deviceCodes);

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
