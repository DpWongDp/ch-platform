package com.sn.platform.module.energy.api.metering;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.energy.api.metering.dto.DeviceElectricityReqDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyLocationDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringReqDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringStatisticsRespDTO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringStatisticsRespVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelExportReqVO;
import com.sn.platform.module.energy.convert.metering.MeteringConvert;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.metering.MeteringMapper;
import com.sn.platform.module.energy.dal.mysql.productdevicerelation.ProductDeviceRelationMapper;
import com.sn.platform.module.energy.dal.mysql.subitemlevel.SubitemLevelMapper;
import com.sn.platform.module.energy.service.metering.MeteringService;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
import jakarta.annotation.Resource;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author LG
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeteringApiImpl implements MeteringApi{
   @Resource
   private ProductDeviceRelationMapper productDeviceRelationMapper;
   @Resource
   private DeviceApi deviceApi;
   @Resource
   private MeteringMapper meteringMapper;
   @Resource
   private DeviceLevelMapper deviceLevelMapper;

   @Resource
   private MeteringService meteringService;
   @Resource
   private ProductDeviceRelationService productDeviceRelationService;
   @Resource
   private ElectricMeterMapper electricMeterMapper;

   @Resource
   private LocationMapper locationMapper;

   @Resource
   private SubitemLevelMapper subitemLevelMapper;

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Override
    public CommonResult<Double> getDeviceElectricity(DeviceElectricityReqDTO deviceElectricityReqDTO) {
        Set<String> list=new HashSet<>();
        //查询全部关联的设备
        List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService.getBaseMapper()
                .selectList(
                        Wrappers.<ProductDeviceRelationDO>lambdaQuery().in(ProductDeviceRelationDO::getProductId, deviceElectricityReqDTO.getProductOrDeviceId())
                );
        list.addAll(productDeviceRelationDOList.stream()
                .map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet()));
        BigDecimal allValue=BigDecimal.ZERO;
        if (list!=null&&list.size()>0){
            CommonResult<DeviceRespDTO> device = deviceApi.getDevice(list.toArray()[0].toString());
            if (ObjectUtil.isNotEmpty(device.getData())){
                String indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get(device.getData().getProductId());
                LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
                //获取设备电表id
                allValueQueryWrapper.indexName(indexName);
                allValueQueryWrapper.in(ElectricMeterDocument::getDeviceId, list);
                allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                                LocalDateTimeUtils.getTimestamp(deviceElectricityReqDTO.getStartTime()),
                                LocalDateTimeUtils.getTimestamp(deviceElectricityReqDTO.getEndTime()))
                        .sum(FieldUtils.val(ElectricMeterDocument::getValue));
                SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
                allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue());
            }
        }
        return CommonResult.success(allValue.doubleValue());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CommonResult<Boolean> insertMettering(List<MeteringReqDTO> createMeteringReqDTO) {
       List<MeteringDO> list= MeteringConvert.INSTANCE.convertList03(createMeteringReqDTO);
       //数据处理
       meteringMapper.insertBatch(list);
        return CommonResult.success(true);
    }

    @Override
    public CommonResult<List<MeteringStatisticsRespDTO>> overviewEnergy(String deviceCode) {
        List<MeteringStatisticsRespVO> result = meteringService.meteringStatistics(deviceCode);
        return CommonResult.success(MeteringConvert.INSTANCE.convertListStaticDTO(result));
    }

    @Override
    public CommonResult<List<EnergyLocationDTO>> levelConfig() {
        Long tenantId = TenantContextHolder.getTenantId();
        List<EnergyLocationDTO> resultList = new ArrayList<>();
        List<LocationDO> locationDOS = locationMapper.selectByParentId("0", tenantId);
        for (LocationDO locationDO : locationDOS) {
            EnergyLocationDTO energyLocationDTO = new EnergyLocationDTO();
            energyLocationDTO.setLocationId(locationDO.getId());
            energyLocationDTO.setLocationName(locationDO.getName());
            resultList.add(energyLocationDTO);
        }
        return CommonResult.success(resultList);
    }

    @Override
    public CommonResult<List<EnergyLocationDTO>> usageConfig() {
        List<EnergyLocationDTO> resultList = new ArrayList<>();
        SubitemLevelExportReqVO reqVO = new SubitemLevelExportReqVO();
        reqVO.setParentId(1L);
        List<SubitemLevelDO> subItemLevelDOS = subitemLevelMapper.selectList(reqVO);
        for (SubitemLevelDO subitemLevelDO : subItemLevelDOS) {
            EnergyLocationDTO energyLocationDTO = new EnergyLocationDTO();
            energyLocationDTO.setLocationId(String.valueOf(subitemLevelDO.getId()));
            energyLocationDTO.setLocationName(subitemLevelDO.getName());
            resultList.add(energyLocationDTO);
        }
        return CommonResult.success(resultList);
    }
}

