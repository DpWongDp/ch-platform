package com.sn.platform.module.energy.service.carbonletout;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRepDTO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.convert.carbonletout.CarbonLetOutConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.carbonletout.CarbonLetOutMapper;
import com.sn.platform.module.energy.dal.mysql.standard.StandardMapper;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import com.sn.platform.module.energy.enums.carbondataconfiguration.EnergyDeviceTypeEnum;
import com.sn.platform.module.energy.enums.carbonletout.EmissionTypeEnum;
import com.sn.platform.module.energy.enums.carbonletout.EnergyTypeEnum;
import com.sn.platform.module.energy.enums.carbonletout.ProductionDeviceTypeEnum;
import com.sn.platform.module.energy.enums.carbonletout.RadiusTypeEnum;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.metrics.ParsedSum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_LET_OUT_NOT_EXISTS;

/**
 * 碳排放管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class CarbonLetOutServiceImpl implements CarbonLetOutService {

    @Resource
    private CarbonLetOutMapper carbonLetOutMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private ProductCategoryApi productCategoryApi;
    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;
    @Resource
    private StandardMapper standardMapper;
    @Resource
    private ProductDeviceRelationService productDeviceRelationService;
    @Resource
    @Lazy
    private EsUtils esUtils;

    @Override
    public Long createCarbonLetOut(CarbonLetOutCreateReqVO createReqVO) {
        // 根据统计时间，如果已经存在的则只做更新
        CarbonLetOutDO carbonLetOutDO = carbonLetOutMapper.selectOne(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .eq(CarbonLetOutDO::getCountTime, createReqVO.getCountTime()));
        CarbonLetOutDO convert;
        if(ObjUtil.isEmpty(carbonLetOutDO)){
            convert = CarbonLetOutConvert.INSTANCE.convert(createReqVO);
            carbonLetOutMapper.insert(convert);
        }else {
            convert = CarbonLetOutConvert.INSTANCE.convert(createReqVO);
            convert.setId(carbonLetOutDO.getId());
            carbonLetOutMapper.updateById(convert);
        }
        // 返回
        return convert.getId();
    }

    @Override
    public void updateCarbonLetOut(CarbonLetOutUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonLetOutExists(updateReqVO.getId());
        // 更新
        CarbonLetOutDO updateObj = CarbonLetOutConvert.INSTANCE.convert(updateReqVO);
        carbonLetOutMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonLetOut(Long id) {
        // 校验存在
        validateCarbonLetOutExists(id);
        // 删除
        carbonLetOutMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonLetOutDO validateCarbonLetOutExists(Long id) {
        CarbonLetOutDO result = carbonLetOutMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_LET_OUT_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonLetOut(Set<Long> ids) {
        // 校验存在
        validateCarbonLetOutExists(ids);
        // 删除
        carbonLetOutMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonLetOutDO> validateCarbonLetOutExists(Set<Long> ids) {
        List<CarbonLetOutDO> resultList = carbonLetOutMapper
            .selectList(CarbonLetOutDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonLetOutDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_LET_OUT_NOT_EXISTS.getCode(),
            CARBON_LET_OUT_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonLetOutDO getCarbonLetOut(Long id) {
        return carbonLetOutMapper.selectById(id);
    }

    @Override
    public List<CarbonLetOutDO> getCarbonLetOutList(Collection<Long> ids) {
        return carbonLetOutMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonLetOutDO> getCarbonLetOutPage(CarbonLetOutPageReqVO pageReqVO) {
        Page<CarbonLetOutPageReqVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<CarbonLetOutDO> iPage = carbonLetOutMapper.selectPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<CarbonLetOutDO> getCarbonLetOutList(CarbonLetOutExportReqVO exportReqVO) {
        return carbonLetOutMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonLetOutDO> getAllCarbonLetOutList() {
        return carbonLetOutMapper.selectList(new CarbonLetOutExportReqVO());
    }

    @Override
    public CountToEnergyVO countToEnergyType(CarbonLetOutCountVO vo) {
        CountToEnergyVO countVo = new CountToEnergyVO();
        // 当前时间
        DateTime startTime;
        DateTime endTime;
        // 当前时间 - 1个月
        DateTime monthStartTime;
        DateTime monthEndTime;
        // 当前时间 - 1年
        DateTime yearStartTime;
        DateTime yearEndTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());

            monthStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            monthEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);

            yearStartTime = null;
            yearEndTime = null;
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());

            monthStartTime = DateUtil.offsetMonth(startTime, -1);
            monthEndTime = DateUtil.offsetMonth(endTime, -1);

            yearStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            yearEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);
        }
        List<CarbonLetOutDO> list = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        // 计算
        countVo.setCarbonTotal(list.stream().map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setQoqTotal(BigDecimal.valueOf(carbonLetOutMapper
                .selectCount(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, monthStartTime, monthEndTime))));
        if(null != yearStartTime && null != yearEndTime){
            countVo.setYearYoyTotal(BigDecimal.valueOf(carbonLetOutMapper
                    .selectCount(Wrappers.<CarbonLetOutDO>lambdaQuery()
                            .between(CarbonLetOutDO::getCountTime, yearStartTime, yearEndTime))));
            countVo.setYearYoy(countVo.getYearYoyTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                    : (countVo.getCarbonTotal().subtract(countVo.getYearYoyTotal()).divide(countVo.getYearYoyTotal(), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))));
        }
//        countVo.setWaterCarbon(list.stream().filter(d -> EnergyTypeEnum.WATER.getValue().equals(d.getType()))
//                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setElectricityCarbon(list.stream().filter(d -> EnergyTypeEnum.ELECTRICITY.getValue().equals(d.getEnergyType()))
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setQoq(countVo.getQoqTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : (countVo.getCarbonTotal().subtract(countVo.getQoqTotal()).divide(countVo.getQoqTotal(), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))));
        return countVo;
    }

    @Override
    public CountToRadiusVO countToRadiusType(CarbonLetOutCountVO vo) {
        CountToRadiusVO countVo = new CountToRadiusVO();
        // 当前时间
        DateTime startTime;
        DateTime endTime;
        // 当前时间 - 1个月
        DateTime monthStartTime;
        DateTime monthEndTime;
        // 当前时间 - 1年
        DateTime yearStartTime;
        DateTime yearEndTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());

            monthStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            monthEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);

            yearStartTime = null;
            yearEndTime = null;
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());

            monthStartTime = DateUtil.offsetMonth(startTime, -1);
            monthEndTime = DateUtil.offsetMonth(endTime, -1);

            yearStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            yearEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);
        }
        List<CarbonLetOutDO> list = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        // 计算
        countVo.setDirectCarbon(list.stream().filter(d -> RadiusTypeEnum.DIRECT.getValue().equals(d.getRadiusType()))
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setIndirectCarbon(list.stream().filter(d -> RadiusTypeEnum.INDIRECT.getValue().equals(d.getRadiusType()))
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setCarbonTotal(countVo.getDirectCarbon().add(countVo.getIndirectCarbon()));
        countVo.setQoqTotal(carbonLetOutMapper
                .selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, monthStartTime, monthEndTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countVo.setQoq(countVo.getQoqTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : (countVo.getCarbonTotal().subtract(countVo.getQoqTotal()).divide(countVo.getQoqTotal(), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))));
        if(null != yearStartTime && null != yearEndTime){
            countVo.setYearYoyTotal(carbonLetOutMapper
                    .selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                            .between(CarbonLetOutDO::getCountTime, yearStartTime, yearEndTime)).stream()
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
            countVo.setYearYoy(countVo.getYearYoyTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                    : (countVo.getCarbonTotal().subtract(countVo.getYearYoyTotal()).divide(countVo.getYearYoyTotal(), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))));
        }
        return countVo;
    }

    @Override
    public List<CountDeviceTypeVO> countDeviceDistribute(CarbonLetOutCountVO vo) {
        List<CountDeviceTypeVO> result = new ArrayList<>();
        // 获取字典
        DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
        dictDataReqDTO.setDictType(DictTypeConstants.ENERGY_PRODUCTION_DEVICE_TYPE);
        List<DictDataRespDTO> dictList = dictDataApi.getDictList(dictDataReqDTO).getCheckedData();
        if(ArrayUtil.isEmpty(dictList)){
            // 字典无数据直接返回
            return result;
        }

        // 当前时间
        DateTime startTime;
        DateTime endTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());
        }
        List<CarbonLetOutDO> list = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        // 总碳排量
        BigDecimal total = list.stream().map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add);
        for(DictDataRespDTO dict: dictList){
            CountDeviceTypeVO countDeviceTypeVO = new CountDeviceTypeVO();
            countDeviceTypeVO.setDictValue(dict.getValue());
            countDeviceTypeVO.setDictLabel(dict.getLabel());
            countDeviceTypeVO.setRatioValue(list.stream().filter(e -> Integer.valueOf(dict.getValue()).equals(e.getDeviceType()))
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
            countDeviceTypeVO.setRatio(total.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                    : countDeviceTypeVO.getRatioValue().divide(total, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100)));
            result.add(countDeviceTypeVO);
        }
        return result.stream().sorted(Comparator.comparing(CountDeviceTypeVO::getRatioValue).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<CountDeviceTypeCompareVO> countDeviceCompare(CarbonLetOutCountVO vo) {
        List<CountDeviceTypeCompareVO> result = new ArrayList<>();
        // 获取字典
        DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
        dictDataReqDTO.setDictType(DictTypeConstants.ENERGY_PRODUCTION_DEVICE_TYPE);
        List<DictDataRespDTO> dictList = dictDataApi.getDictList(dictDataReqDTO).getCheckedData();
        if(ArrayUtil.isEmpty(dictList)){
            // 字典无数据直接返回
            return result;
        }
        // 当前时间
        DateTime startTime;
        DateTime endTime;
        // 当前时间 - 1个月
        DateTime lastStartTime;
        DateTime lastEndTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());

            lastStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            lastEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());

            lastStartTime = DateUtil.offsetMonth(startTime, -1);
            lastEndTime = DateUtil.offsetMonth(endTime, -1);
        }
        List<CarbonLetOutDO> thisList = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        List<CarbonLetOutDO> lastList = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, lastStartTime, lastEndTime));

        for(DictDataRespDTO dict: dictList){
            CountDeviceTypeCompareVO countDeviceTypeCompareVO = new CountDeviceTypeCompareVO();
            countDeviceTypeCompareVO.setDictValue(dict.getValue());
            countDeviceTypeCompareVO.setDictLabel(dict.getLabel());
            countDeviceTypeCompareVO.setThisCarbon(thisList.stream().filter(e -> Integer.valueOf(dict.getValue()).equals(e.getDeviceType()))
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
            countDeviceTypeCompareVO.setLastCarbon(lastList.stream().filter(e -> Integer.valueOf(dict.getValue()).equals(e.getDeviceType()))
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
            result.add(countDeviceTypeCompareVO);
        }
        return result;
    }

    @Override
    public List<CountDeviceTypeCompareVO> countEnergyCompare(CarbonLetOutCountVO vo) {
        List<CountDeviceTypeCompareVO> result = new ArrayList<>();
        // 当前时间
        DateTime startTime;
        DateTime endTime;
        // 当前时间 - 1个月
        DateTime lastStartTime;
        DateTime lastEndTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());

            lastStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
            lastEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());

            lastStartTime = DateUtil.offsetMonth(startTime, -1);
            lastEndTime = DateUtil.offsetMonth(endTime, -1);
        }
        List<CarbonLetOutDO> thisList = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        List<CarbonLetOutDO> lastList = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, lastStartTime, lastEndTime));

        CountDeviceTypeCompareVO countDeviceTypeCompareVO = new CountDeviceTypeCompareVO();
        countDeviceTypeCompareVO.setDictValue(String.valueOf(EnergyTypeEnum.ELECTRICITY.getValue()));
        countDeviceTypeCompareVO.setDictLabel(EnergyTypeEnum.ELECTRICITY.getName());
        countDeviceTypeCompareVO.setThisCarbon(thisList.stream().filter(e -> EnergyTypeEnum.ELECTRICITY.getValue().equals(e.getEnergyType()))
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        countDeviceTypeCompareVO.setLastCarbon(lastList.stream().filter(e -> EnergyTypeEnum.ELECTRICITY.getValue().equals(e.getEnergyType()))
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        result.add(countDeviceTypeCompareVO);
        return result;
    }

    @Override
    public void carbonLetOutDeviceJob() {
        // 获取当前配置的碳排因子
        CarbonDataConfigurationDO config = carbonDataConfigurationMapper.selectOne(Wrappers.<CarbonDataConfigurationDO>lambdaQuery()
                .eq(CarbonDataConfigurationDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue())
                .eq(CarbonDataConfigurationDO::getStatus, UseStateEnum.USE.ordinal()));

        // 获取厂区人数配置
        BigDecimal standardValue = standardMapper.selectList(Wrappers.<StandardDO>lambdaQuery().eq(StandardDO::getStandardChildType, 3)
                .eq(StandardDO::getStatus, UseStateEnum.USE.ordinal())).stream().map(StandardDO::getStandardValue).map(BigDecimal::valueOf)
                .findFirst().orElse(BigDecimal.ZERO);

        ProductionDeviceTypeEnum[] stayDevices = ProductionDeviceTypeEnum.values();
        for(ProductionDeviceTypeEnum device: stayDevices){
            // 获取电表产品信息
            ProductCategoryRespDTO productCategoryInfo = productCategoryApi.getProductCategoryByCode(device.getProductCategoryCode()).getCheckedData();
            List<ProductRepDTO> productList = productDeviceRelationService.getProductByCategoryId(productCategoryInfo.getId());
            if(productList == null || productList.size() <= 0){
                // 如果产品信息为空，不往下执行
                continue;
            }

            // 获取数据库最新,没有从当月开始统计
            CarbonLetOutDO letOutInfo = carbonLetOutMapper.selectOne(Wrappers.<CarbonLetOutDO>lambdaQuery()
                    .eq(CarbonLetOutDO::getDeviceType, device.getValue())
                    .orderByDesc(CarbonLetOutDO::getCountTime).last(" LIMIT 1 "));

            DateTime startTime = DateUtil.beginOfDay(DateTime.now());
            DateTime endTime = startTime;
            if(ObjUtil.isNotEmpty(letOutInfo)){
                startTime = DateUtil.beginOfDay(DateTime.from(letOutInfo.getCountTime().atZone(ZoneId.systemDefault()).toInstant()));
            }

            do{
                DateTime dayStartTime = startTime;
                DateTime dayEndTime = DateUtil.endOfDay(startTime);
                Set<String> indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()),
                        e -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(e, dayStartTime.toLocalDateTime())
                        );
                if (CollectionUtil.isEmpty(indexNames)) {
                    log.warn("当前产品不存在电表数据忽略统计: [{}]", JSONUtil.toJsonStr(productList));
                    // 加一天
                    startTime = DateUtil.offsetDay(startTime, 1);
                    continue;
                }

                LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .between(ElectricMeterDocument::getTimestamp, LocalDateTimeUtils.getTimestamp(dayStartTime),
                                LocalDateTimeUtils.getTimestamp(dayEndTime))
                        .sum(ElectricMeterDocument::getValue);
                SearchResponse esResult = electricMeterMapper.search(queryWrapper);

                CarbonLetOutCreateReqVO createReqVO = new CarbonLetOutCreateReqVO();
                createReqVO.setCountTime(startTime.toLocalDateTime());
                createReqVO.setDeviceType(device.getValue());
                createReqVO.setEnergyType(EnergyTypeEnum.ELECTRICITY.getValue());
                createReqVO.setRadiusType(RadiusTypeEnum.INDIRECT.getValue());
                createReqVO.setLetOutType(EmissionTypeEnum.EMISSION_TYPE_1.getValue());
                createReqVO.setThisEnergyExpend(BigDecimal.valueOf(((ParsedSum) esResult.getAggregations().get("valueSum")).getValue()));
                createReqVO.setCarbonDivisor(Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                        .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO));
                createReqVO.setThisCarbon(BigDecimal.valueOf(((ParsedSum) esResult.getAggregations().get("valueSum")).getValue())
                        .multiply(Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                                .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO)));
                createReqVO.setCapitaCarbon(createReqVO.getThisCarbon().divide(standardValue, 2, RoundingMode.HALF_UP));

                this.createCarbonLetOut(createReqVO);
                // 加一天
                startTime = DateUtil.offsetDay(startTime, 1);
            }while (startTime.compareTo(endTime) <= 0);
        }
    }

}
