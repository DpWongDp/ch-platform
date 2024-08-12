package com.sn.platform.module.energy.service.efficiencyconfig;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.product.ProductApi;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigPageReqVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.*;
import com.sn.platform.module.energy.convert.efficiencyconfig.EfficiencyConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.divisionconfig.DivisionConfigMapper;
import com.sn.platform.module.energy.dal.mysql.efficiencyconfig.EfficiencyConfigMapper;
import com.sn.platform.module.energy.dal.mysql.metering.MeteringMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.EFFICIENCY_CONFIG_NOT_EXISTS;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.TARGET_MANAGE_EXISTS;

/**
 * 能效目标管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class EfficiencyConfigServiceImpl implements EfficiencyConfigService {

    @Resource
    private EfficiencyConfigMapper efficiencyConfigMapper;
    @Resource
    private SpaceApi spaceApi;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private DivisionConfigMapper divisionConfigMapper;
    @Resource
    private EsUtils esUtils;
    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private ProductDeviceRelationService productDeviceRelationService;
    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM");
    @Resource
    private ProductApi productApi;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEfficiencyConfig(EfficiencyConfigCreateReqVO createReqVO) {
        // 插入
        String[] split = createReqVO.getConfigId().split(",");
        if (split.length>0){
            for (String configId :split) {
                LambdaQueryWrapper<EfficiencyConfigDO> lqw= Wrappers.lambdaQuery();
                lqw.eq(true,EfficiencyConfigDO::getConvertTime,createReqVO.getStatisticsTime().format(dateTimeFormatter));
                lqw.like(true,EfficiencyConfigDO::getConfigId,configId);
                lqw.eq(true,EfficiencyConfigDO::getConfigTypeId,createReqVO.getConfigTypeId());
                lqw.eq(true,EfficiencyConfigDO::getType,createReqVO.getType());
                Long aLong = efficiencyConfigMapper.selectCount(lqw);
                if (aLong>0){
                    throw exception(TARGET_MANAGE_EXISTS);
                }
            }
        }
        //查询当前碳排因子
        LambdaQueryWrapper<CarbonDataConfigurationDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,CarbonDataConfigurationDO::getType,createReqVO.getType());
        CarbonDataConfigurationDO configurationDO = carbonDataConfigurationMapper.selectOne(lqw);
        if (ObjectUtil.isNotEmpty(configurationDO)){
            createReqVO.setCarbonDioxide(new BigDecimal(configurationDO.getCarbonDioxide()));
        }
        createReqVO.setConvertTime(createReqVO.getStatisticsTime().format(dateTimeFormatter));
        EfficiencyConfigDO efficiencyConfig = EfficiencyConfigConvert.INSTANCE.convert(createReqVO);
        efficiencyConfigMapper.insert(efficiencyConfig);
        // 返回
        return efficiencyConfig.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEfficiencyConfig(EfficiencyConfigUpdateReqVO updateReqVO) {
        // 校验存在
        validateEfficiencyOnlyExists(updateReqVO);
        // 更新
        updateReqVO.setConvertTime(updateReqVO.getStatisticsTime().format(dateTimeFormatter));
        EfficiencyConfigDO updateObj = EfficiencyConfigConvert.INSTANCE.convert(updateReqVO);
        efficiencyConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteEfficiencyConfig(Long id) {
        // 校验存在
        validateEfficiencyConfigExists(id);
        // 删除
        efficiencyConfigMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private EfficiencyConfigDO validateEfficiencyConfigExists(Long id) {
        EfficiencyConfigDO result = efficiencyConfigMapper.selectById(id);
        if (result == null) {
            throw exception(EFFICIENCY_CONFIG_NOT_EXISTS);
        }
        return result;
    }
    @SuppressWarnings("ALL")
    private EfficiencyConfigDO validateEfficiencyOnlyExists(EfficiencyConfigUpdateReqVO updateReqVO) {
        EfficiencyConfigDO result = efficiencyConfigMapper.selectById(updateReqVO.getId());
        if (result == null) {
            throw exception(EFFICIENCY_CONFIG_NOT_EXISTS);
        }
        String[] split = updateReqVO.getConfigId().split(",");
        if (split.length>0){
            for (String configId :split) {
                LambdaQueryWrapper<EfficiencyConfigDO> lqw= Wrappers.lambdaQuery();
                lqw.eq(true,EfficiencyConfigDO::getConvertTime,updateReqVO.getStatisticsTime().format(dateTimeFormatter));
                lqw.like(true,EfficiencyConfigDO::getConfigId,configId);
                lqw.eq(true,EfficiencyConfigDO::getConfigTypeId,updateReqVO.getConfigTypeId());
                lqw.eq(true,EfficiencyConfigDO::getType,updateReqVO.getType());
                lqw.ne(true,EfficiencyConfigDO::getId,updateReqVO.getId());
                Long aLong = efficiencyConfigMapper.selectCount(lqw);
                if (aLong>0){
                    throw exception(TARGET_MANAGE_EXISTS);
                }
            }
        }
        return result;
    }
    @Override
    public void deleteBatchEfficiencyConfig(Set<Long> ids) {
        // 校验存在
        validateEfficiencyConfigExists(ids);
        // 删除
        efficiencyConfigMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<EfficiencyConfigDO> validateEfficiencyConfigExists(Set<Long> ids) {
        List<EfficiencyConfigDO> resultList = efficiencyConfigMapper
            .selectList(EfficiencyConfigDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(EfficiencyConfigDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            EFFICIENCY_CONFIG_NOT_EXISTS.getCode(),
            EFFICIENCY_CONFIG_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public EfficiencyConfigDO getEfficiencyConfig(Long id) {
        return efficiencyConfigMapper.selectById(id);
    }

    @Override
    public List<EfficiencyConfigDO> getEfficiencyConfigList(Collection<Long> ids) {
        return efficiencyConfigMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<EfficiencyConfigRespVO> getEfficiencyConfigPage(EfficiencyConfigPageReqVO pageReqVO) {
        PageResult<EfficiencyConfigDO> result = efficiencyConfigMapper.selectPage(pageReqVO);
        PageResult<EfficiencyConfigRespVO> pageResult = EfficiencyConfigConvert.INSTANCE.convertPage(result);
        if (pageResult.getList()!=null&&pageResult.getList().size()>0){
            pageResult.getList().forEach(e->{
                if (DataTypeConstants.ENERGY_DEVICE_TYPE== pageReqVO.getConfigTypeId()){
                    String[] split = e.getConfigId().split(",");
                    DeviceRespDTO deviceRespDTO=new DeviceRespDTO();
                    StringBuffer stringBuffer=new StringBuffer();
                    for (String deviceId:split) {
                        CommonResult<DeviceRespDTO> device = deviceApi.getDevice(Long.valueOf(deviceId));
                        if (ObjectUtil.isNotEmpty(device.getData())){
                            if (stringBuffer.length() > 0) { // 检查StringBuffer是否为空
                                stringBuffer.append(","); // 如果不为空，添加逗号
                            }
                            if (StringUtils.isNotEmpty(device.getData().getDeviceName())){
                                stringBuffer.append(device.getData().getDeviceName());
                            }
                        }
                    }
                    deviceRespDTO.setDeviceName(stringBuffer.toString());
                    e.setDeviceInfo(deviceRespDTO);
                }else{
                    CommonResult<SpaceRespDTO> space = spaceApi.getSpaceById(Long.valueOf(e.getConfigId()));
                    if (ObjectUtil.isNotEmpty(space)){
                        e.setSpaceInfo(space.getCheckedData());
                    }
                }
            });
        }
        return pageResult;
    }

    @Override
    public List<EfficiencyConfigDO> getEfficiencyConfigList(EfficiencyConfigExportReqVO exportReqVO) {
        return efficiencyConfigMapper.selectList(exportReqVO);
    }

    @Override
    public List<EfficiencyConfigDO> getAllEfficiencyConfigList() {
        return efficiencyConfigMapper.selectList(new EfficiencyConfigExportReqVO());
    }

    @Override
    public PageResult<EfficiencyConfigAnalysisRespVO> getEfficiencyAnalysisPage(EfficiencyConfigPageReqVO pageVO) {
        PageResult<EfficiencyConfigAnalysisRespVO> pageResult=new PageResult<>();
        pageVO.setConfigTypeId(DataTypeConstants.ENERGY_OUTPUT_VALUE_TYPE);
        IPage<EfficiencyConfigDO> page=new Page<>();
        page.setCurrent(pageVO.getPageNo());
        page.setSize(pageVO.getPageSize());
        IPage<EfficiencyConfigDO> efficiencyConfigDOIPage = efficiencyConfigMapper.selectEfficiencyInfoByDate(page, pageVO);
        List<EfficiencyConfigAnalysisRespVO> respVOList = EfficiencyConfigConvert.INSTANCE.convertList06(efficiencyConfigDOIPage.getRecords());
        List<EfficiencyConfigAnalysisRespVO> convertAnalysisList = this.getConvertAnalysisList(respVOList, pageVO);
        pageResult.setList(convertAnalysisList);
        pageResult.setTotal(efficiencyConfigDOIPage.getTotal());
        return pageResult;
    }

    @Override
    public List<EfficiencyConfigAnalysisRespVO> getEfficiencyAnalysisList(EfficiencyConfigPageReqVO pageVO) {
        pageVO.setConfigTypeId(DataTypeConstants.ENERGY_OUTPUT_VALUE_TYPE);
        List<EfficiencyConfigDO> list = efficiencyConfigMapper.selectEfficiencyInfoByList(pageVO);
        List<EfficiencyConfigAnalysisRespVO> respVOList = EfficiencyConfigConvert.INSTANCE.convertList06(list);
        List<EfficiencyConfigAnalysisRespVO> convertAnalysisList = this.getConvertAnalysisList(respVOList, pageVO);
        return convertAnalysisList;
    }
    @Override
    public PageResult<EfficiencyDeviceAnalysisRespVO> getEfficiencyDeviceAnalysisPage(EfficiencyConfigPageReqVO pageVO) {
        PageResult<EfficiencyDeviceAnalysisRespVO> pageResult=new PageResult<>();
        pageVO.setConfigTypeId(DataTypeConstants.ENERGY_DEVICE_TYPE);
        PageResult<EfficiencyConfigDO> result = efficiencyConfigMapper.selectPage(pageVO);
        List<EfficiencyDeviceAnalysisRespVO> respVOList = EfficiencyConfigConvert.INSTANCE.convertList05(result.getList());
        respVOList=getConvertDeviceList(respVOList,pageVO);
        pageResult.setTotal(result.getTotal());
        pageResult.setList(respVOList);
        return pageResult;
    }

    @Override
    public List<EfficiencyDeviceAnalysisRespVO> getEfficiencyDeviceAnalysisList(EfficiencyConfigPageReqVO pageVO) {
        //获取设备类型
        EfficiencyConfigExportReqVO configExportReqVO=new EfficiencyConfigExportReqVO();
        configExportReqVO.setConfigTypeId(DataTypeConstants.ENERGY_DEVICE_TYPE);
        configExportReqVO.setPlanName(pageVO.getPlanName());
        configExportReqVO.setConvertTime(pageVO.getConvertTime());
        List<EfficiencyConfigDO> result=efficiencyConfigMapper.selectList(configExportReqVO);
        List<EfficiencyDeviceAnalysisRespVO> respVOList = EfficiencyConfigConvert.INSTANCE.convertList05(result);
        //查询设备实际能耗,能耗差值
        respVOList=getConvertDeviceList(respVOList,pageVO);
        return respVOList;
    }

    public BigDecimal convertActualTotal(LocalDateTime dateTime){
        //获取全部实际产值
        DivisionConfigPageReqVO configVO = new DivisionConfigPageReqVO();
        configVO.setConvertTime(dateTime.format(dateTimeFormatter));
        DivisionConfigDO configByDate = divisionConfigMapper.selectDivisionConfigByDate(configVO);
        CommonResult<ProductRespDTO> productByCode = productApi.getProductByCode(DataTypeConstants.ELECTRICITY__METER);
        ProductRespDTO checkedData = productByCode.getCheckedData();
        Long id=0L;
        if (ObjectUtil.isNotEmpty(checkedData)){
            id =checkedData.getId();
        }
        //获取实际能耗,查询全部用电量
        BigDecimal decimal= this.getEnergyTotal(dateTime,dateTime.plusMonths(1),id.toString(),null);
        //计算实际单耗
        BigDecimal bigDecimal=BigDecimal.ZERO;
        if (ObjectUtil.isNotEmpty(configByDate)){
                bigDecimal=decimal.divide(configByDate.getDivisionValue(),2, RoundingMode.HALF_UP);
        }

        return bigDecimal;
    }

    public List<EfficiencyConfigAnalysisRespVO> getConvertAnalysisList(List<EfficiencyConfigAnalysisRespVO> respVOList,EfficiencyConfigPageReqVO pageVO) {
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1).toFormatter();
        //根据产品code获取信息
        CommonResult<ProductRespDTO> productByCode = productApi.getProductByCode(DataTypeConstants.ELECTRICITY__METER);
        if (respVOList!=null&&respVOList.size()>0){
            respVOList.stream().forEach(e->{
                //获取能源类型
                CommonResult<DictDataRespDTO> energyType = dictDataApi.getDictData(DataTypeConstants.ENERGY_TYPE, e.getType().toString());
                if (ObjectUtil.isNotEmpty(energyType.getData())){
                    e.setTypeName(energyType.getData().getLabel());
                }
                //获取实际产值
                DivisionConfigPageReqVO reqVO=new DivisionConfigPageReqVO();
                reqVO.setConvertTime(e.getConvertTime());
                DivisionConfigDO divisionConfigDO = divisionConfigMapper.selectDivisionConfigByDate(reqVO);
                if (ObjectUtil.isNotEmpty(divisionConfigDO)){
                    e.setActualValue(divisionConfigDO.getDivisionValue());
                }else {
                    e.setActualValue(BigDecimal.ZERO);
                }
                //获取实际能耗
                LocalDate startDate = LocalDate.parse(e.getConvertTime(), fmt);
                LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(startDate.atTime(0,0).with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(startDate.atTime(0,0).with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                Long  productId=0L;
                if (productByCode.isSuccess()){
                    productId=productByCode.getCheckedData().getId();
                }
                BigDecimal bigDecimal=getEnergyTotal(firstDayOfMonth,lastDayOfMonth,productId.toString(),null);
                e.setActualPlanTotal(bigDecimal);
                //如果是能耗需要×碳排放因子
                if (DataTypeConstants.ENERGY_CONSUMPTION_TYPE_1.equals(pageVO.getSwitchType())) {
                    if (e.getCarbonDioxide()!=null){
                        e.setPlanTotal(e.getCarbonDioxide().multiply(e.getPlanTotal()).setScale(2, RoundingMode.HALF_UP));
                    }
                    LambdaQueryWrapper<CarbonDataConfigurationDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, CarbonDataConfigurationDO::getType, e.getType());
                    CarbonDataConfigurationDO carbonDO = carbonDataConfigurationMapper.selectOne(lqw);
                    BigDecimal carbonDioxide = new BigDecimal(carbonDO.getCarbonDioxide());
                    if (carbonDioxide!=null){
                        if (ObjectUtil.isNotEmpty(e.getActualPlanTotal())){
                            e.setActualPlanTotal(carbonDioxide.multiply(e.getActualPlanTotal()).setScale(2, RoundingMode.HALF_UP));
                        }else {
                            e.setActualPlanTotal(BigDecimal.ZERO);
                        }

                    }
                }
                //计算实际单耗
                BigDecimal bigDecimalTotal=BigDecimal.ZERO;
                if (ObjectUtil.isNotEmpty(e.getActualValue())&&e.getActualValue().compareTo(BigDecimal.ZERO)>0){
                    bigDecimalTotal=e.getActualPlanTotal().divide(e.getActualValue(),2, RoundingMode.HALF_UP);
                }
                e.setActualplanUnitValue(bigDecimalTotal);
                //获取计划单耗
                e.setPlanUnitValue(e.getPlanValue().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                        : ((e.getPlanTotal()).divide(e.getPlanValue(), 4, RoundingMode.HALF_UP)));
                //环比上月or月环比=（本月-上月）/上月
                LocalDateTime lastMonth = firstDayOfMonth.minusMonths(1);
                //上月实际单耗
                BigDecimal lastMonthTotal = convertActualTotal(lastMonth);
                //计算实际单耗环比
                e.setActualChainValue(lastMonthTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                        : ((e.getActualplanUnitValue().subtract(lastMonthTotal)).divide(lastMonthTotal, 4, RoundingMode.HALF_UP))
                        .multiply(BigDecimal.valueOf(100)));
                //同比上月or月同比=（今年本月-去年本月）/去年本月
                LocalDateTime lastyearMonth = firstDayOfMonth.minusYears(1);
                //去年本月能耗
                BigDecimal lastyearMonthTotal = convertActualTotal(lastyearMonth);
                e.setActualComparedValue(lastyearMonthTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                        : ((e.getActualplanUnitValue().subtract(lastyearMonthTotal)).divide(lastyearMonthTotal, 4, RoundingMode.HALF_UP))
                        .multiply(BigDecimal.valueOf(100)));
            });
        }
        return respVOList;
    }
    public  List<EfficiencyDeviceAnalysisRespVO> getConvertDeviceList( List<EfficiencyDeviceAnalysisRespVO> respVOList,EfficiencyConfigPageReqVO pageVO) {
        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1).toFormatter();
        //查询设备实际能耗,能耗差值
        if (respVOList != null && respVOList.size() > 0) {
            respVOList.stream().forEach(e -> {
                e.setActualChainValue(BigDecimal.ZERO);
                e.setActualComparedValue(BigDecimal.ZERO);
                e.setActualPlanTotal(BigDecimal.ZERO);
                e.setActualplanUnitValue(BigDecimal.ZERO);
                LocalDate startDate = LocalDate.parse(e.getConvertTime(), fmt);
                LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(startDate.atTime(0, 0).with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(startDate.atTime(0, 0).with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                //查出设备所关联的电表
                //获取能源类型
                CommonResult<DictDataRespDTO> energyType = dictDataApi.getDictData(DataTypeConstants.ENERGY_TYPE, e.getType().toString());
                if (ObjectUtil.isNotEmpty(energyType.getData())) {
                    e.setTypeName(energyType.getData().getLabel());
                }
                if (DataTypeConstants.ENERGY_CONSUMPTION_TYPE_1.equals(pageVO.getSwitchType())) {
                    if (DataTypeConstants.ENERGY_CONSUMPTION_TYPE_1.equals(pageVO.getSwitchType())) {
                        if (e.getCarbonDioxide() != null) {
                            e.setPlanTotal(e.getCarbonDioxide().multiply(e.getPlanTotal()).setScale(2, RoundingMode.HALF_UP));
                        }
                    }
                }
                Set<Long> deviceIds = getDeviceIdList(e.getConfigId());
                if (deviceIds.size() > 0) {
                    CommonResult<DeviceRespDTO> device = deviceApi.getDevice(Long.valueOf(deviceIds.toArray()[0].toString()));
                    if (device.isSuccess()) {
                        BigDecimal energyTotal = this.getEnergyTotal(firstDayOfMonth, lastDayOfMonth, device.getCheckedData().getProductId(), deviceIds);
                        e.setActualPlanTotal(energyTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO : energyTotal);
                        //上个月
                        LambdaQueryWrapper<EfficiencyConfigDO> lqws=Wrappers.lambdaQuery();
                        lqws.eq(true,EfficiencyConfigDO::getConvertTime,firstDayOfMonth.minusMonths(1).format(dateTimeFormatter));
                        lqws.eq(true,EfficiencyConfigDO::getConfigTypeId,DataTypeConstants.ENERGY_DEVICE_TYPE);
                        lqws.eq(true,EfficiencyConfigDO::getType,e.getType());
                        lqws.eq(true,EfficiencyConfigDO::getPlanName,e.getPlanName());
                        EfficiencyConfigDO efficiencyConfigDO=efficiencyConfigMapper.selectOne(lqws);
                        BigDecimal lastEnergyTotal=BigDecimal.ZERO;
                        if (ObjectUtil.isNotEmpty(efficiencyConfigDO)){
                            Set<Long> deviceIdsOfMonth = getDeviceIdList(efficiencyConfigDO.getConfigId());
                            lastEnergyTotal= this.getEnergyTotal(firstDayOfMonth.minusMonths(1), lastDayOfMonth.minusMonths(1), device.getCheckedData().getProductId(), deviceIdsOfMonth);
                        }

                        //环比
                        e.setActualChainValue(lastEnergyTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                                : ((e.getActualPlanTotal().subtract(lastEnergyTotal)).divide(lastEnergyTotal, 4, RoundingMode.HALF_UP))
                                .multiply(BigDecimal.valueOf(100)));
                        //上一年
                        LambdaQueryWrapper<EfficiencyConfigDO> wrapper=Wrappers.lambdaQuery();
                        wrapper.eq(true,EfficiencyConfigDO::getConvertTime,firstDayOfMonth.minusYears(1).format(dateTimeFormatter));
                        wrapper.eq(true,EfficiencyConfigDO::getConfigTypeId,DataTypeConstants.ENERGY_DEVICE_TYPE);
                        wrapper.eq(true,EfficiencyConfigDO::getType,e.getType());
                        wrapper.eq(true,EfficiencyConfigDO::getPlanName,e.getPlanName());
                        EfficiencyConfigDO configDO=efficiencyConfigMapper.selectOne(wrapper);
                        BigDecimal lastYearEnergyTotal=BigDecimal.ZERO;
                        if (ObjectUtil.isNotEmpty(configDO)){
                            Set<Long> deviceIdsOfYear = getDeviceIdList(configDO.getConfigId());
                            lastYearEnergyTotal = this.getEnergyTotal(firstDayOfMonth.minusYears(1), lastDayOfMonth.minusYears(1), device.getCheckedData().getProductId(), deviceIdsOfYear);
                        }

                        //同比
                        e.setActualComparedValue(lastYearEnergyTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                                : ((e.getActualPlanTotal().subtract(lastYearEnergyTotal)).divide(lastYearEnergyTotal, 4, RoundingMode.HALF_UP))
                                .multiply(BigDecimal.valueOf(100)));
                        //如果是能耗需要×碳排放因子
                        if (DataTypeConstants.ENERGY_CONSUMPTION_TYPE_1.equals(pageVO.getSwitchType())) {
                            LambdaQueryWrapper<CarbonDataConfigurationDO> lqw = Wrappers.lambdaQuery();
                            lqw.eq(true, CarbonDataConfigurationDO::getType, e.getType());
                            CarbonDataConfigurationDO carbonDO = carbonDataConfigurationMapper.selectOne(lqw);
                            BigDecimal carbonDioxide = new BigDecimal(carbonDO.getCarbonDioxide());
                            if (carbonDioxide!=null) {
                                e.setActualPlanTotal(carbonDioxide.multiply(e.getActualPlanTotal()).setScale(2, RoundingMode.HALF_UP));
                            }
                        }

                    }
                }
                e.setActualplanUnitValue(e.getPlanTotal().subtract(e.getActualPlanTotal()));

            });
        }
        return respVOList;
    }
    public Set<Long> getDeviceIdList(String deviceIds){
        Set<Long> list=new HashSet<>();
        String[] split = deviceIds.split(",");
        if (split.length>0){
            for (String deviceId: split) {
                List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService.getBaseMapper()
                        .selectList(
                                Wrappers.<ProductDeviceRelationDO>lambdaQuery().in(ProductDeviceRelationDO::getProductId, deviceId)
                        );
                list.addAll(productDeviceRelationDOList.stream()
                        .map(ProductDeviceRelationDO::getDeviceId)
                        .collect(Collectors.toSet()));
            }
        }
        return list;
    }
    public BigDecimal getEnergyTotal(LocalDateTime startTime,LocalDateTime endTime,String productId,Set<Long> deviceIds){
        Set<String> productIds = new HashSet<>();
        productIds.add(productId);
        Set<String> indexName = esUtils.indexNames(productIds,ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        if(indexName == null || indexName.size() <= 0){
            return BigDecimal.ZERO;
        }
        LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
        //获取设备电表id
        allValueQueryWrapper.indexName(indexName.toArray(new String[0]));
        if (deviceIds!=null &&deviceIds.size()>0){
            allValueQueryWrapper.in(ElectricMeterDocument::getDeviceId, deviceIds);
        }
        allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                        LocalDateTimeUtils.getTimestamp(startTime),
                        LocalDateTimeUtils.getTimestamp(endTime))
                .sum(FieldUtils.val(ElectricMeterDocument::getValue));
        SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
        BigDecimal allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue());
        return allValue;
    }
}
