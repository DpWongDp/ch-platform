package com.sn.platform.module.energy.service.metering;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONException;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.collection.CollectionUtils;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.enums.EnergyTypeEnum;
import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import com.sn.platform.framework.es.utils.EsUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.*;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.convert.devicelevel.DeviceLevelConvert;
import com.sn.platform.module.energy.convert.metering.MeteringConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.module.energy.dal.mysql.locationdevicerelation.LocationDeviceRelationMapper;
import com.sn.platform.module.energy.dal.mysql.metering.MeteringMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import com.sn.platform.module.energy.service.location.LocationService;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationService;
import com.sn.platform.module.energy.service.unitprice.UnitPriceService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.dromara.easyes.common.constants.BaseEsConstants;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.aggregations.bucket.terms.TermsAggregationBuilder;
import org.elasticsearch.search.aggregations.metrics.*;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.FieldSortBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static cn.hutool.core.date.LocalDateTimeUtil.format;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.getTimestamp;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.*;

/**
 * 电表,水表,气表用能 Service 实现类
 *
 * @author tester11
 */
@Service
@Validated
@Slf4j
public class MeteringServiceImpl implements MeteringService {

    @Resource
    private MeteringMapper meteringMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private SpaceApi spaceApi;
    @Resource
    private DeviceLevelMapper deviceLevelMapper;
    @Resource
    private LocationDeviceRelationMapper locationDeviceRelationMapper;
    @Resource
    private LocationMapper locationMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private ProductCategoryApi productCategoryApi;
    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private WaterMeterMapper waterMeterMapper;
    @Resource
    private GasMeterMapper gasMeterMapper;
    @Resource
    private ProductDeviceRelationService productDeviceRelationService;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private EsUtils esUtils;
    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;
    @Resource
    private UnitPriceService unitPriceService;
    @Resource
    @Lazy
    private LocationService locationService;

    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final String PROPERTIES_KEY_PREFIX = "device:properties";

    @Override
    public Long createMetering(MeteringCreateReqVO createReqVO) {
        // 插入
        MeteringDO metering = MeteringConvert.INSTANCE.convert(createReqVO);
        meteringMapper.insert(metering);
        // 返回
        return metering.getId();
    }

    @Override
    public void updateMetering(MeteringUpdateReqVO updateReqVO) {
        // 校验存在
        validateMeteringExists(updateReqVO.getId());
        // 更新
        MeteringDO updateObj = MeteringConvert.INSTANCE.convert(updateReqVO);
        meteringMapper.updateById(updateObj);
    }

    @Override
    public void updateBatchMetering(List<MeteringUpdateReqVO> updateReqVOList) {
        List<MeteringDO> updateObj = MeteringConvert.INSTANCE.convertUpdateReqVOByList(updateReqVOList);
        meteringMapper.saveOrUpdateBatch(updateObj);
    }

    @Override
    public void deleteMetering(Long id) {
        // 校验存在
        validateMeteringExists(id);
        // 删除
        meteringMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private MeteringDO validateMeteringExists(Long id) {
        MeteringDO result = meteringMapper.selectById(id);
        if (result == null) {
            throw exception(METERING_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchMetering(Set<Long> ids) {
        // 校验存在
        validateMeteringExists(ids);
        // 删除
        meteringMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<MeteringDO> validateMeteringExists(Set<Long> ids) {
        List<MeteringDO> resultList = meteringMapper
                .selectList(MeteringDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(MeteringDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    METERING_NOT_EXISTS.getCode(),
                    METERING_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public MeteringDO getMetering(Long id) {
        return meteringMapper.selectById(id);
    }

    @Override
    public List<MeteringDO> getMeteringList(Collection<Long> ids) {
        return meteringMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<MeteringDO> getMeteringPage(MeteringPageReqVO pageReqVO) {
        return meteringMapper.selectPage(pageReqVO);
    }

    @Override
    public List<MeteringDO> getMeteringList(MeteringExportReqVO exportReqVO) {
        return meteringMapper.selectList(exportReqVO);
    }

    @Override
    public List<MeteringDO> getAllMeteringList() {
        return meteringMapper.selectList(new MeteringExportReqVO());
    }

    @Override
    public List<MeteringStatisticsRespVO> meteringStatistics(String deviceCode) {

        List<MeteringStatisticsRespVO> mapList = new ArrayList<>();
        // 查找设备信息根据点位查找相关的电表
        List<String> list = this.data();
        for (String dateType : list) {
            LocalDateTime now = LocalDateTime.now();
            Map map = new HashMap();
            LocalDateTime firstDate = null;
            LocalDateTime lastDate = null;
            LocalDateTime firstYesterDate = null;
            LocalDateTime lastYesterDate = null;
            if (DateTypeEnum.DAY.getValue().equals(dateType)) {
                // 获取当前月第一天及最后一天
                firstDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
                lastDate = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
                firstYesterDate = firstDate.minusDays(1);
                lastYesterDate = lastDate.minusDays(1);
            } else if (DateTypeEnum.WEEK.getValue().equals(dateType)) {
                // 周一
                LocalDate monday = LocalDate.from(now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
                firstDate = LocalDateTime.of(monday, LocalTime.MIN);
                // 周日
                LocalDate sunday = LocalDate.from(now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
                lastDate = LocalDateTime.of(sunday, LocalTime.MAX);
                firstYesterDate = firstDate.minusWeeks(1);
                lastYesterDate = lastDate.minusWeeks(1);
            } else if (DateTypeEnum.MONTH.getValue().equals(dateType)) {
                // 获取当前月第一天及最后一天
                firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
                lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
                firstYesterDate = firstDate.minusMonths(1);
                lastYesterDate = lastDate.minusMonths(1);
            } else if (DateTypeEnum.YEAR.getValue().equals(dateType)) {
                // 获取今年第一天及最后一天
                firstDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
                lastDate = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
                firstYesterDate = firstDate.minusYears(1);
                lastYesterDate = lastDate.minusYears(1);
            }
            MeteringStatisticsRespVO respVO = new MeteringStatisticsRespVO();
            respVO.setType(dateType);
            // 统计电表
            DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
            dto.setDeviceCode(deviceCode);
            DeviceRespDTO data = this.deviceApi.getByDeviceCode(dto).getData();
            respVO.setTotal(convent(data.getId(), firstDate, lastDate));
            respVO.setYesterTotal(convent(data.getId(), firstYesterDate, lastYesterDate));
            mapList.add(respVO);

        }
        // 统计电表电量值
        return mapList;
    }

    @Override
    public List<MeteringDeviceRespVO> meteringConsumptionAnalysis(String dateType, String deviceCode) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", dateType);
        if (ObjectUtil.isNull(countType)) {
            log.error("统计类型不能为空: [{}]", countType);
            throw new IllegalArgumentException("非法统计类型");
        }

        List<MeteringDeviceRespVO> resultList = null;
        List<Map<String, String>> countTimeList = null;
        int capacity;
        Date currentDate = new Date();
        LocalDateTime firstTime = null;
        LocalDateTime lastTime = null;
        LocalDateTime now = LocalDateTime.now();
        if (DateTypeEnum.WEEK.equals(countType)) {
            // 周一
            LocalDate monday = LocalDate.from(now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
            firstTime = LocalDateTime.of(monday, LocalTime.MIN);
            // 周日
            LocalDate sunday = LocalDate.from(now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
            lastTime = LocalDateTime.of(sunday, LocalTime.MIN);
            // 近七天(7天)
            capacity = 7;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_WEEK_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.MONTH.equals(countType)) {
            firstTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
            lastTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
            // 近一个月(近30天)
            capacity = 30;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                    countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        } else if (DateTypeEnum.YEAR.equals(countType)) {
            firstTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
            lastTime = LocalDateTime.of(LocalDate.from(now.with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
            // 近一年(近12个月)
            capacity = 12;
            countTimeList = new ArrayList<>(capacity);
            resultList = new ArrayList<>(capacity);
            DateOrderUtils.generateDimensionList(DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH),
                    countTimeList, DateField.MONTH, countType, 1);
        }
        Duration duration = Duration.between(firstTime, lastTime); // 获取两个时间点之间的持续时间
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toHours() - 1; // 转换为天数
        } else if (DateTypeEnum.WEEK.equals(countType) || DateTypeEnum.MONTH.equals(countType)) {
            daysBetween = duration.toDays() + 1; // 转换为天数
        } else {
            daysBetween = 12;
        }
        if (CollUtil.isEmpty(countTimeList)) {
            log.error("非法统计类型: [{}]]", JSONUtil.toJsonStr(countTimeList));
            throw new IllegalArgumentException("非法统计类型");
        }
        DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
        dto.setDeviceCode(deviceCode);
        DeviceRespDTO data = this.deviceApi.getByDeviceCode(dto).getData();
        // 获取统计数据
        String start = null;
        String end = null;
        BigDecimal total;
        for (int d = 0; d < daysBetween; d++) {
            if (DateTypeEnum.WEEK.equals(countType) || DateTypeEnum.MONTH.equals(countType)) {
                start = dateTimeFormatter.format(firstTime.plusDays(d));
                end = dateTimeFormatter.format(firstTime.plusDays(d + 1));
                total = convent(data.getId(), firstTime.plusDays(d), firstTime.plusDays(d + 1));
            } else {
                start = dateTimeFormatter.format(firstTime.plusMonths(d));
                end = dateTimeFormatter.format(firstTime.plusMonths(d + 1));
                total = convent(data.getId(), firstTime.plusMonths(d), firstTime.plusMonths(d + 1));
            }
            // 统计电表
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO.setDimension(DateUtil.parse(start).toDateStr());
            maintenanceDeviceVO.setSpaceName(start);
            maintenanceDeviceVO.setEndTime(end);
            maintenanceDeviceVO.setValue(total);
            // 统计维度是年的，则返回到月份即可 2023-05
            if (DateTypeEnum.YEAR.equals(countType)) {
                maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 7));
            } else {
                maintenanceDeviceVO.setDimension(maintenanceDeviceVO.getDimension().substring(0, 10));
            }
            maintenanceDeviceVO.setStartTime(start);
            maintenanceDeviceVO.setEndTime(end);
            resultList.add(maintenanceDeviceVO);
        }
        return resultList;
    }

    @Override
    public PageResult<DeviceLevelRespVO> meteringDeviceReport(DeviceLevelPageReqVO reqVO) {
        // 根据传进的父节点id拿到当前父节点下的所有设备信息
        PageResult<DeviceLevelDO> listPageResult = deviceLevelMapper.selectPage1(reqVO);
        // 转换成响应对象
        PageResult<DeviceLevelRespVO> deviceLevelRespVOPageResult = DeviceLevelConvert.INSTANCE.convertPage(listPageResult);
        if (!deviceLevelRespVOPageResult.getList().isEmpty()) {
            // 拿到所有设备的产品id
            Set<String> deviceIdSet = deviceLevelRespVOPageResult.getList()
                    .stream().map(DeviceLevelRespVO::getDeviceId)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
            if (CollUtil.isEmpty(deviceIdSet)){
                // 设备不存在
                return deviceLevelRespVOPageResult;
            }
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdSet).getCheckedData();
            if (CollUtil.isEmpty(productList)) {
                // 产品不存在
                return deviceLevelRespVOPageResult;
            }
            Set<String> indexNameSet;
            // 组装index
            if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                // 电
                indexNameSet = esUtils.indexNamesToElectric(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                // 水
                indexNameSet = esUtils.indexNamesToWater(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            } else {
                // 气
                indexNameSet = esUtils.indexNamesToGas(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }
            if (CollUtil.isNotEmpty(indexNameSet)) {
                SearchResponse searchResponse = null;
                String deviceIdAggregationName = "deviceIdAggregation";
                String realTimeTopHitsName = "realTimeTopHits";
                try {
                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNameSet.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, deviceIdSet);
                    SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);
                    TermsAggregationBuilder deviceIdTermAggregation = AggregationBuilders.terms(deviceIdAggregationName)
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)) + BaseEsConstants.KEYWORD_SUFFIX)
                            .size(10000);
                    TopHitsAggregationBuilder newestTotalAggregation = AggregationBuilders.topHits(realTimeTopHitsName)
                            .fetchSource(true)
                            .sort(new FieldSortBuilder(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime))).order(SortOrder.DESC))
                            .size(1);
                    deviceIdTermAggregation.subAggregation(newestTotalAggregation);
                    searchSourceBuilder.aggregation(deviceIdTermAggregation);
                    queryWrapper.setSearchSourceBuilder(searchSourceBuilder);
                    searchResponse = electricMeterMapper.search(queryWrapper);
                } catch (Exception e) {
                    // 聚合查询异常
                    log.error("设备实时抄表失败！", e);
                    throw exception("设备实时抄表失败");
                }
                Map<String, Aggregation> aggregationMap = searchResponse.getAggregations().asMap();
                Terms deviceIdTerm = (Terms) aggregationMap.get(deviceIdAggregationName);
                // 拿到所有查询结果
                List<ElectricMeterDocument> electricMeterDocumentList = deviceIdTerm.getBuckets().stream()
                        .filter(bucket -> bucket.getDocCount() > 0)
                        .map(bucket -> {
                            TopHits newestHits = bucket.getAggregations().get(realTimeTopHitsName);
                            if (ObjectUtil.isNotEmpty(newestHits)) {
                                SearchHits hits = newestHits.getHits();
                                return JSON.parseObject(hits.getAt(0).getSourceAsString(), ElectricMeterDocument.class);
                            }
                            return null;
                        })
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                // 匹配并填入
                if (CollUtil.isNotEmpty(electricMeterDocumentList)) {
                    for (DeviceLevelRespVO deviceLevelResp : deviceLevelRespVOPageResult.getList()) {
                        // 遍历并找到deviceId相同的
                        for (ElectricMeterDocument currentElectric : electricMeterDocumentList) {
                            if (!StrUtil.equals(deviceLevelResp.getDeviceId(), currentElectric.getDeviceId())) {
                                continue;
                            }
                            deviceLevelResp.setRespVO(currentElectric);
                        }
                        DeviceRespDTO deviceRespDTO = deviceApi.getDevice(deviceLevelResp.getDeviceId()).getData();
                        if (ObjectUtil.isNotEmpty(deviceRespDTO)) {
                            // 查询父节点的信息
                            DeviceLevelDO deviceLevelDO = deviceLevelMapper.selectById(deviceLevelResp.getParentId());
                            if (ObjectUtil.isNotEmpty(deviceLevelDO)) {
                                deviceLevelResp.setParentName(deviceLevelDO.getDeviceName());
                            }
                            deviceLevelResp.setThirdId(deviceRespDTO.getThirdId());
                            deviceLevelResp.setSpaceName(deviceRespDTO.getSpaceName());
                        }
                    }
                }
            }
        }
        return deviceLevelRespVOPageResult;
    }

    @Override
    public PageResult<DeviceLevelRespVO> meteringDeviceReportFromRedis(DeviceLevelPageReqVO reqVO) {
        // 根据传进的父节点id拿到当前父节点下的所有设备信息
        PageResult<DeviceLevelDO> listPageResult = deviceLevelMapper.selectPage1(reqVO);
        // 转换成响应对象
        PageResult<DeviceLevelRespVO> deviceLevelRespVOPageResult = DeviceLevelConvert.INSTANCE.convertPage(listPageResult);

        if (!deviceLevelRespVOPageResult.getList().isEmpty()) {
            // 拿到所有设备的产品id
            Set<String> deviceIdSet = deviceLevelRespVOPageResult.getList()
                    .stream().map(DeviceLevelRespVO::getDeviceId)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
            if (CollUtil.isEmpty(deviceIdSet)) {
                // 设备不存在
                return deviceLevelRespVOPageResult;
            }

            List<DeviceRespDTO> deviceRespDTOList = deviceApi.getDeviceListByIds(deviceIdSet).getCheckedData();
            if (CollUtil.isEmpty(deviceRespDTOList)) {
                // 设备不存在
                return deviceLevelRespVOPageResult;
            }

            List<ElectricMeterDocument> electricMeterDocumentList = new ArrayList<>();
            for (DeviceRespDTO respDTO : deviceRespDTOList) {
                String redisKey = String.format("%s:%s:%s",
                        PROPERTIES_KEY_PREFIX,
                        respDTO.getProductId(),
                        respDTO.getDeviceCode());
                Map<Object, Object> propertiesMap = redisUtil.hmget(redisKey);
                try {
                    Map<String, Object> map = this.extractMeterReading(propertiesMap);
                    // 将value属性赋值给ElectricMeterDocument对象
                    ElectricMeterDocument electricMeterDocument = new ElectricMeterDocument();
                    electricMeterDocument.setDeviceId(respDTO.getId());
                    electricMeterDocument.setDeviceCode(respDTO.getDeviceCode());
                    electricMeterDocument.setTotal((BigDecimal) map.get("value"));
                    Object timeObj = map.get("timeStamp");

                    if (ObjectUtil.isNotNull(timeObj)){
                        LocalDateTime collectionTime = Instant.ofEpochMilli(((Number) timeObj).longValue())
                                .atZone(ZoneId.systemDefault())
                                .toLocalDateTime();
                        electricMeterDocument.setCollectionTime(collectionTime);
                    }

                    electricMeterDocumentList.add(electricMeterDocument);
                } catch (Exception e){
                    log.error("物模型属性解析失败，异常原因：{}", e.getMessage());
                    return deviceLevelRespVOPageResult;
                }
            }

            List<DeviceLevelRespVO> respVOPageResultList = deviceLevelRespVOPageResult.getList();
            respVOPageResultList.forEach(deviceLevelResp -> {
                // 遍历并找到deviceId相同的
                for (ElectricMeterDocument currentElectric : electricMeterDocumentList) {
                    if (!StrUtil.equals(deviceLevelResp.getDeviceId(), currentElectric.getDeviceId())) {
                        continue;
                    }
                    deviceLevelResp.setRespVO(currentElectric);
                }

                for (DeviceRespDTO respDTO : deviceRespDTOList) {
                    if (!StrUtil.equals(deviceLevelResp.getDeviceId(), respDTO.getId())) {
                        continue;
                    }
                    deviceLevelResp.setSpaceName(respDTO.getSpaceName());
                    deviceLevelResp.setThirdId(respDTO.getThirdId());
                }
            });
        }

        return deviceLevelRespVOPageResult;
    }

    @Override
    public PageResult<DeviceLevelRespVO> mixEnergyList(DeviceLevelPageReqVO reqVO) {
        // 构建分页对象
        Page<DeviceLevelDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());

        // 执行连表分页查询
        IPage<DeviceLevelDO> mpPage = deviceLevelMapper.selectPageWithJoin(page, reqVO);
        PageResult<DeviceLevelDO> listPageResult = new PageResult<>(mpPage.getRecords(), mpPage.getTotal());

        // 转换成响应对象
        PageResult<DeviceLevelRespVO> deviceLevelRespVOPageResult = DeviceLevelConvert.INSTANCE.convertPage(listPageResult);
        if (!deviceLevelRespVOPageResult.getList().isEmpty()) {
            // 拿到所有设备的产品id
            Set<String> deviceIdSet = deviceLevelRespVOPageResult.getList()
                    .stream().map(DeviceLevelRespVO::getDeviceId)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdSet).getCheckedData();
            if (CollUtil.isEmpty(productList)) {
                // 产品不存在
                return deviceLevelRespVOPageResult;
            }
            Set<String> indexNameSet;
            // 组装index
            if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                // 电
                indexNameSet = esUtils.indexNamesToElectric(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                // 水
                indexNameSet = esUtils.indexNamesToWater(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            } else {
                // 气
                indexNameSet = esUtils.indexNamesToGas(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }
            if (CollUtil.isNotEmpty(indexNameSet)) {
                SearchResponse searchResponse = null;
                String deviceIdAggregationName = "deviceIdAggregation";
                String realTimeTopHitsName = "realTimeTopHits";
                try {
                    LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNameSet.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, deviceIdSet);
                    SearchSourceBuilder searchSourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);
                    TermsAggregationBuilder deviceIdTermAggregation = AggregationBuilders.terms(deviceIdAggregationName)
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getDeviceId)) + BaseEsConstants.KEYWORD_SUFFIX);
                    TopHitsAggregationBuilder newestTotalAggregation = AggregationBuilders.topHits(realTimeTopHitsName)
                            .fetchSource(true)
                            .sort(new FieldSortBuilder(StrUtil.toUnderlineCase(FieldUtils.val(ElectricMeterDocument::getCollectionTime))).order(SortOrder.DESC))
                            .size(1);
                    deviceIdTermAggregation.subAggregation(newestTotalAggregation);
                    searchSourceBuilder.aggregation(deviceIdTermAggregation);
                    queryWrapper.setSearchSourceBuilder(searchSourceBuilder);
                    searchResponse = electricMeterMapper.search(queryWrapper);
                } catch (Exception e) {
                    // 聚合查询异常
                    log.error("设备实时抄表失败！", e);
                    throw exception("设备实时抄表失败");
                }
                Map<String, Aggregation> aggregationMap = searchResponse.getAggregations().asMap();
                Terms deviceIdTerm = (Terms) aggregationMap.get(deviceIdAggregationName);
                // 拿到所有查询结果
                List<ElectricMeterDocument> electricMeterDocumentList = deviceIdTerm.getBuckets().stream()
                        .filter(bucket -> bucket.getDocCount() > 0)
                        .map(bucket -> {
                            TopHits newestHits = bucket.getAggregations().get(realTimeTopHitsName);
                            if (ObjectUtil.isNotEmpty(newestHits)) {
                                SearchHits hits = newestHits.getHits();
                                return JSON.parseObject(hits.getAt(0).getSourceAsString(), ElectricMeterDocument.class);
                            }
                            return null;
                        })
                        .filter(Objects::nonNull)
                        .collect(Collectors.toList());
                // 匹配并填入
                if (CollUtil.isNotEmpty(electricMeterDocumentList)) {
                    for (DeviceLevelRespVO deviceLevelResp : deviceLevelRespVOPageResult.getList()) {
                        // 遍历并找到deviceId相同的
                        for (ElectricMeterDocument currentElectric : electricMeterDocumentList) {
                            if (!StrUtil.equals(deviceLevelResp.getDeviceId(), currentElectric.getDeviceId())) {
                                continue;
                            }
                            deviceLevelResp.setRespVO(currentElectric);
                            deviceLevelResp.setCreateTime(currentElectric.getCollectionTime());
                            break;
                        }
                        deviceLevelResp.setSpaceName(deviceLevelResp.getParentName());
                    }
                }
            }
        }
        return deviceLevelRespVOPageResult;
    }

    @Override
    public List<MeteringTypeOrderlyRespVO> meteringTypeComparisonOrderly(MeteringComparisonReqVO reqVO) {
        List<MeteringTypeOrderlyRespVO> mapList = new ArrayList<>();
        // 没有数据不处理
        if (null == reqVO.getLocalIds()) {
            return mapList;
        }
        for (List<String> ids : reqVO.getLocalIds()) {
            if (ids.size() == 0) {
                log.error("非法区域IDS: [{}}", JSONUtil.toJsonStr(reqVO));
                throw exception(METERING_COMPARISON_ILLEGAL_AREA);
            }
            if (ids.size() > 10) {
                throw exception("最多支持10个查询");
            }
            StringBuilder stringBuffer = new StringBuilder();
            for (int i = 0; i < ids.size(); i++) {
                SpaceRespDTO result = spaceApi.getSpaceById(ids.get(i)).getCheckedData();
                if (ObjectUtils.isNotNull(result) && StringUtils.isNotBlank(result.getSpaceName())) {
                    stringBuffer.append(result.getSpaceName());
                    if (i < ids.size() - 1) {
                        stringBuffer.append("+");
                    }
                }
            }
            // 最终赋值
            MeteringTypeOrderlyRespVO respVO = new MeteringTypeOrderlyRespVO();
            BigDecimal value = BigDecimal.ZERO;
            List<LocationDeviceRelationDO> list = locationDeviceRelationMapper.selectList(
                    Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                            .in(LocationDeviceRelationDO::getLocationId, ids)
                            .eq(LocationDeviceRelationDO::getType, reqVO.getType())
            );
            Set<String> deviceIds = CollectionUtils.convertSet(list, LocationDeviceRelationDO::getDeviceId);
            respVO.setName(stringBuffer.toString());
            respVO.setValue(value);
            // 没有设备则赋值0
            if (deviceIds.size() <= 0) {
                respVO.setList(List.of());
                mapList.add(respVO);
                continue;
            }
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIds).getCheckedData();
            Set<String> indexNames;
            if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                // 电
                indexNames = esUtils.indexNamesToElectric(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                // 水
                indexNames = esUtils.indexNamesToWater(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            } else {
                // 气
                indexNames = esUtils.indexNamesToGas(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }
            // 如果没有索引则全部赋0
            if (CollUtil.isNotEmpty(indexNames)) {
                SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceId, deviceIds)
                        .between(ElectricMeterDocument::getTimestamp,
                                getTimestamp(DateUtil.parse(reqVO.getStartTime(), "yyyy-MM-dd HH:mm:ss")),
                                getTimestamp(DateUtil.parse(reqVO.getEndTime(), "yyyy-MM-dd HH:mm:ss")))
                        .sum(ElectricMeterDocument::getValue));
                value = BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);

            }
            respVO.setValue(value);
            mapList.add(respVO);
        }
        return mapList;
    }

    @Override
    public List<MeteringTypeOrderlyRespVO> meteringTypeComparisonTrend(MeteringComparisonReqVO reqVO) {
        List<MeteringTypeOrderlyRespVO> mapList = new ArrayList<>();
        // 没有数据不处理
        if (null == reqVO.getLocalIds()) {
            return mapList;
        }
        // 查询区域信息
        List<LocationDO> locationList = locationMapper.selectList();

        // 遍历对比项
        for (List<String> ids : reqVO.getLocalIds()) {
            if (CollUtil.isEmpty(ids)) {
                log.error("非法区域IDS: [{}}", JSONUtil.toJsonStr(reqVO));
                throw exception(METERING_COMPARISON_ILLEGAL_AREA);
            }
            if (ids.size() > 10) {
                throw exception("最多支持10个查询");
            }
            // 查询当前区域下绑定的所有关系
            List<LocationDeviceRelationDO> locationDeviceRelationDOS = locationDeviceRelationMapper.selectList(
                    Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                            .in(LocationDeviceRelationDO::getLocationId, ids)
                            .eq(LocationDeviceRelationDO::getType, reqVO.getType())
            );
            String dimensionName = "";
            if (CollUtil.isEmpty(locationDeviceRelationDOS) && CollUtil.isNotEmpty(locationList)) {
                // 没有关联设备的情况，直接查询区域名称
                dimensionName = locationList.stream()
                        .filter(location -> ids.contains(String.valueOf(location.getId())))
                        .map(LocationDO::getName)
                        .filter(Objects::nonNull)
                        .collect(Collectors.joining("+"));
            } else {
                // 区域信息
                Set<LocationDO> locationDOSet = locationDeviceRelationDOS.stream()
                        .mapToLong(el -> Long.parseLong(el.getLocationId()))
                        .boxed()
                        .map(locationService::getById)
                        .collect(Collectors.toSet());
                // 组装维度名称
                dimensionName = CollUtil.join(CollectionUtils.convertSet(locationDOSet, LocationDO::getName), "+");
            }
            MeteringTypeOrderlyRespVO respVO = new MeteringTypeOrderlyRespVO();
            BigDecimal value = BigDecimal.ZERO;
            // 获取设备信息
            List<LocationDeviceRelationDO> list = locationDeviceRelationMapper.selectList(Wrappers.<LocationDeviceRelationDO>lambdaQuery()
                    .in(LocationDeviceRelationDO::getLocationId, ids));
            Set<String> deviceIds = list.stream().map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toSet());
            // 拼接es索引（拼接时确定索引是否存在，只有索引存在才会被存入indexNames）
            Set<String> indexNames = null;
            if (CollUtil.isNotEmpty(deviceIds)) {
                List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIds).getCheckedData();
                if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                    // 电
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
                } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                    // 水
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
                } else {
                    // 气
                    indexNames = esUtils.indexNames(productList.stream()
                            .map(dto -> String.valueOf(dto.getId()))
                            .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
                }
            }
            List<MeteringDeviceRespVO> resultList = new ArrayList<>();
            // 日期处理（区分天和时）
            DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
            Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
            long daysBetween = 1;
            if (DateTypeEnum.DAY.equals(countType)) {
                daysBetween = duration.toDays();
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                daysBetween = duration.toHours();
            }
            for (int i = 0; i < daysBetween + 1; i++) {
                LocalDateTime startTime = null;
                LocalDateTime endTime = null;
                if (DateTypeEnum.DAY.equals(countType)) {
                    LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                    startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
                    endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
                } else if (DateTypeEnum.HOUR.equals(countType)) {
                    startTime = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                    endTime = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                }
                // 初始化MeteringDeviceRespVO
                MeteringDeviceRespVO meteringDeviceRespVO = new MeteringDeviceRespVO();
                if (DateTypeEnum.DAY.equals(countType)) {
                    // 如果维度是天，只要前10位
                    meteringDeviceRespVO.setDimension(dateTimeFormatter.format(startTime).substring(0, 10));
                } else {
                    meteringDeviceRespVO.setDimension(dateTimeFormatter.format(startTime));
                }
                meteringDeviceRespVO.setStartTime(dateTimeFormatter.format(startTime));
                meteringDeviceRespVO.setEndTime(dateTimeFormatter.format(endTime));
                meteringDeviceRespVO.setValue(value);
                if (CollUtil.isNotEmpty(indexNames)) {
                    SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNames.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, deviceIds)
                            .between(ElectricMeterDocument::getTimestamp,
                                    getTimestamp(startTime),
                                    getTimestamp(endTime))
                            .sum(ElectricMeterDocument::getValue));
                    value = BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                            .setScale(2, RoundingMode.HALF_UP);
                    // 准备MeteringDeviceRespVO 的集合
                    meteringDeviceRespVO.setValue(value);
                }
                resultList.add(meteringDeviceRespVO);
            }
            respVO.setName(dimensionName);
            respVO.setList(resultList);
            mapList.add(respVO);
        }
        return mapList;
    }

    @Override
    public List<DeviceLevelRespVO> meteringDeviceReportHistory(DeviceReportHistoryReqVO reqVO) {
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

        if (ObjectUtil.isNull(reqVO)) {
            log.error("[{}] 请求参数不能为空", methodName);
            throw ServiceExceptionUtil.exception("请求参数不能为空");
        }
        // 获取所有设备 ID
        Set<String> deviceIdSet;
        // 如果没有 deviceIds 或者包含根目录 0，则都需要查询所有参数
        if (ObjectUtil.isNull(reqVO.getDeviceIds()) || CollUtil.contains(reqVO.getDeviceIds(), 0L)
            || CollUtil.isEmpty(reqVO.getDeviceIds())) {
            // 首次进入页面(没有选择具体设备)，默认加载所有数据
            deviceIdSet = deviceLevelMapper.selectList(DeviceLevelDO::getType, reqVO.getType())
                    .stream()
                    .map(DeviceLevelDO::getDeviceId)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
        } else {
            deviceIdSet = reqVO.getDeviceIds()
                    .stream()
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
        }
        if(CollUtil.isEmpty(deviceIdSet)){
            return ListUtil.empty();
        }
        // 提前查每个设备对应的spaceName
        List<DeviceRespDTO> deviceRespDTOList = deviceApi.getDeviceListByIds(deviceIdSet).getCheckedData();
        if (CollUtil.isEmpty(deviceRespDTOList)) {
            // 当前父节点下没有设备，不处理
            log.warn("[{}] 当前父节点没有设备,{}", methodName, reqVO);
            return null;
        }
        Map<String, DeviceRespDTO> deviceRespDTOMap = CollectionUtils.convertMap(deviceRespDTOList, DeviceRespDTO::getId);
        // 拿到所有设备的产品id
        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdSet).getCheckedData();
        if (CollUtil.isEmpty(productList)) {
            // 当前父节点下没有设备，不处理
            log.warn("[{}] 当前父节点设备产品ID不存在: {}", methodName, deviceIdSet);
            return null;
        }

        Set<String> indexNameSet;
        // 组装index
        if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
            // 电
            indexNameSet = esUtils.indexNamesToElectric(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
            // 水
            indexNameSet = esUtils.indexNamesToWater(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        } else {
            // 气
            indexNameSet = esUtils.indexNamesToGas(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }
        List<DeviceLevelRespVO> result = new ArrayList<>();
        // 1.开始查询赋值
        if (CollUtil.isNotEmpty(indexNameSet)) {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNameSet.toArray(new String[0]))
                    .in(ElectricMeterDocument::getDeviceId, deviceIdSet)
                    .between(ElectricMeterDocument::getCollectionTime,
                            reqVO.getStartTime(),reqVO.getEndTime());
            // 构建查询条件
            SearchSourceBuilder sourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

            // 按device_id分组，并获取每个组的第一个和最后一个total
            TermsAggregationBuilder termsAgg = AggregationBuilders.terms("by_device")
                    .field("device_id.keyword")
                    // 根据实际调整大小
                    .size(10000);
            // 第一个记录的聚合
            TopHitsAggregationBuilder firstTotalAgg = AggregationBuilders.topHits("first_total")
                    .size(1)
                    .sort("collection_time", SortOrder.ASC);
            termsAgg.subAggregation(firstTotalAgg);
            // 最后一个记录的聚合
            TopHitsAggregationBuilder lastTotalAgg = AggregationBuilders.topHits("last_total")
                    .size(1)
                    .sort("collection_time", SortOrder.DESC);
            termsAgg.subAggregation(lastTotalAgg);
            sourceBuilder.aggregation(termsAgg);
            queryWrapper.setSearchSourceBuilder(sourceBuilder);

            // 执行查询
            SearchResponse response = electricMeterMapper.search(queryWrapper);

            // 解析结果
            Terms terms = response.getAggregations().get("by_device");
            for (Terms.Bucket bucket : terms.getBuckets()) {
                String deviceId = bucket.getKeyAsString();
                DeviceRespDTO deviceRespDTO = deviceRespDTOMap.get(deviceId);

                // 提取第一个total
                TopHits firstHitsAgg = bucket.getAggregations().get("first_total");
                BigDecimal firstTotal = extractTotalFromHits(firstHitsAgg, true).setScale(2,RoundingMode.HALF_UP);

                // 提取最后一个total
                TopHits lastHitsAgg = bucket.getAggregations().get("last_total");
                BigDecimal lastTotal = extractTotalFromHits(lastHitsAgg, false).setScale(2,RoundingMode.HALF_UP);

                DeviceLevelRespVO deviceLevelRespVO = new DeviceLevelRespVO();
                // 获取 id
                DeviceLevelDO deviceLevel = deviceLevelMapper.selectOne(
                        Wrappers.<DeviceLevelDO>lambdaQuery()
                                .eq(DeviceLevelDO::getDeviceId, deviceId)
                                .eq(DeviceLevelDO::getType, reqVO.getType())
                                .last("limit 1")
                );
                BeanUtil.copyProperties(deviceLevel, deviceLevelRespVO);
                Optional.ofNullable(deviceRespDTO)
                        .map(DeviceRespDTO::getThirdId)
                        .ifPresent(deviceLevelRespVO::setThirdId);
                Optional.ofNullable(deviceRespDTO)
                        .map(DeviceRespDTO::getSpaceName)
                        .ifPresent(deviceLevelRespVO::setSpaceName);
                deviceLevelRespVO.setStartTime(reqVO.getStartTime());
                deviceLevelRespVO.setStartTotal(firstTotal);
                deviceLevelRespVO.setEndTime(reqVO.getEndTime());
                deviceLevelRespVO.setEndTotal(lastTotal);
                deviceLevelRespVO.setValue(lastTotal.subtract(firstTotal));
                result.add(deviceLevelRespVO);
            }
        }
        // 2. 空值填充
        for(String deviceId: deviceIdSet){
            if(result.stream().map(DeviceLevelRespVO::getDeviceId).anyMatch(deviceId::equals)){
                continue;
            }
            DeviceRespDTO deviceRespDTO = deviceRespDTOMap.get(deviceId);
            DeviceLevelRespVO deviceLevelRespVO = new DeviceLevelRespVO();
            // 获取 id
            DeviceLevelDO deviceLevel = deviceLevelMapper.selectOne(
                    Wrappers.<DeviceLevelDO>lambdaQuery()
                            .eq(DeviceLevelDO::getDeviceId, deviceId)
                            .eq(DeviceLevelDO::getType, reqVO.getType())
                            .last("limit 1")
            );
            BeanUtil.copyProperties(deviceLevel, deviceLevelRespVO);
            Optional.ofNullable(deviceRespDTO)
                    .map(DeviceRespDTO::getThirdId)
                    .ifPresent(deviceLevelRespVO::setThirdId);
            Optional.ofNullable(deviceRespDTO)
                    .map(DeviceRespDTO::getSpaceName)
                    .ifPresent(deviceLevelRespVO::setSpaceName);
            deviceLevelRespVO.setStartTime(reqVO.getStartTime());
            deviceLevelRespVO.setStartTotal(BigDecimal.ZERO);
            deviceLevelRespVO.setEndTime(reqVO.getEndTime());
            deviceLevelRespVO.setEndTotal(BigDecimal.ZERO);
            deviceLevelRespVO.setValue(BigDecimal.ZERO);
            result.add(deviceLevelRespVO);
        }
        return result;
    }

    /**
     * 历史抄表
     * 与上面历史抄表接口meteringDeviceReportHistory()的区别是用量统计的不同
     * @param reqVO 请求参数
     * @return
     */
    @Override
    public List<DeviceLevelRespVO> meteringDeviceUsageReportHistory(DeviceReportHistoryReqVO reqVO) {
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();

        if (ObjectUtil.isNull(reqVO)) {
            log.error("[{}] 请求参数不能为空", methodName);
            throw ServiceExceptionUtil.exception("请求参数不能为空");
        }
        // 获取所有设备 ID
        Set<String> deviceIdSet;
        // 如果没有 deviceIds 或者包含根目录 0，则都需要查询所有参数
        if (ObjectUtil.isNull(reqVO.getDeviceIds()) || CollUtil.contains(reqVO.getDeviceIds(), 0L)
                || CollUtil.isEmpty(reqVO.getDeviceIds())) {
            // 首次进入页面(没有选择具体设备)，默认加载所有数据
            deviceIdSet = deviceLevelMapper.selectList(DeviceLevelDO::getType, reqVO.getType())
                    .stream()
                    .map(DeviceLevelDO::getDeviceId)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
        } else {
            deviceIdSet = reqVO.getDeviceIds()
                    .stream()
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());
        }
        if(CollUtil.isEmpty(deviceIdSet)){
            return ListUtil.empty();
        }
        // 提前查每个设备对应的spaceName
        List<DeviceRespDTO> deviceRespDTOList = deviceApi.getDeviceListByIds(deviceIdSet).getCheckedData();
        if (CollUtil.isEmpty(deviceRespDTOList)) {
            // 当前父节点下没有设备，不处理
            log.warn("[{}] 当前父节点没有设备,{}", methodName, reqVO);
            return null;
        }
        Map<String, DeviceRespDTO> deviceRespDTOMap = CollectionUtils.convertMap(deviceRespDTOList, DeviceRespDTO::getId);
        // 拿到所有设备的产品id
        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdSet).getCheckedData();
        if (CollUtil.isEmpty(productList)) {
            // 当前父节点下没有设备，不处理
            log.warn("[{}] 当前父节点设备产品ID不存在: {}", methodName, deviceIdSet);
            return null;
        }

        Set<String> indexNameSet;
        // 组装index
        if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
            // 电
            indexNameSet = esUtils.indexNamesToElectric(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
            // 水
            indexNameSet = esUtils.indexNamesToWater(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        } else {
            // 气
            indexNameSet = esUtils.indexNamesToGas(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }
        List<DeviceLevelRespVO> result = new ArrayList<>();
        // 1.开始查询赋值
        if (CollUtil.isNotEmpty(indexNameSet)) {
            LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = new LambdaEsQueryWrapper<ElectricMeterDocument>()
                    .indexName(indexNameSet.toArray(new String[0]))
                    .in(ElectricMeterDocument::getDeviceId, deviceIdSet)
                    .between(ElectricMeterDocument::getCollectionTime,
                            reqVO.getStartTime(),reqVO.getEndTime());
            // 构建查询条件
            SearchSourceBuilder sourceBuilder = electricMeterMapper.getSearchSourceBuilder(queryWrapper);

            // 按device_id分组，并获取每个组的第一个和最后一个total，同时计算value总和
            TermsAggregationBuilder termsAgg = AggregationBuilders.terms("by_device")
                    .field("device_id.keyword")
                    // 根据实际调整大小
                    .size(10000);
            // 第一个记录的聚合
            TopHitsAggregationBuilder firstTotalAgg = AggregationBuilders.topHits("first_total")
                    .size(1)
                    .sort("collection_time", SortOrder.ASC);
            termsAgg.subAggregation(firstTotalAgg);
            // 最后一个记录的聚合
            TopHitsAggregationBuilder lastTotalAgg = AggregationBuilders.topHits("last_total")
                    .size(1)
                    .sort("collection_time", SortOrder.DESC);
            termsAgg.subAggregation(lastTotalAgg);

            // 对value字段求和 - 计算时间段内用量总和
            SumAggregationBuilder sumAgg = AggregationBuilders.sum("total_value").field("value");
            termsAgg.subAggregation(sumAgg);

            sourceBuilder.aggregation(termsAgg);
            queryWrapper.setSearchSourceBuilder(sourceBuilder);

            // 执行查询
            SearchResponse response = electricMeterMapper.search(queryWrapper);

            // 解析结果
            Terms terms = response.getAggregations().get("by_device");
            for (Terms.Bucket bucket : terms.getBuckets()) {
                String deviceId = bucket.getKeyAsString();
                DeviceRespDTO deviceRespDTO = deviceRespDTOMap.get(deviceId);

                // 提取第一个total - 起始读数
                TopHits firstHitsAgg = bucket.getAggregations().get("first_total");
                BigDecimal firstTotal = BigDecimal.ZERO;
                try {
                    firstTotal = extractTotalFromHits(firstHitsAgg, true).setScale(2, RoundingMode.HALF_UP);
                } catch (Exception e) {
                    log.warn("[{}] 设备{}起始读数解析失败，使用默认值0: {}", methodName, deviceId, e.getMessage());
                    firstTotal = BigDecimal.ZERO;
                }
                // 提取最后一个total - 结束读数
                TopHits lastHitsAgg = bucket.getAggregations().get("last_total");
                BigDecimal lastTotal = BigDecimal.ZERO;
                try {
                    lastTotal = extractTotalFromHits(lastHitsAgg, false).setScale(2, RoundingMode.HALF_UP);
                } catch (Exception e) {
                    log.warn("[{}] 设备{}结束读数解析失败，使用默认值0: {}", methodName, deviceId, e.getMessage());
                    lastTotal = BigDecimal.ZERO;
                }
                // 获取value字段的总和 - 时间段内用量
                Sum sumAggregation = bucket.getAggregations().get("total_value");
                BigDecimal totalValue = BigDecimal.valueOf(sumAggregation.getValue()).setScale(2, RoundingMode.HALF_UP);

                DeviceLevelRespVO deviceLevelRespVO = new DeviceLevelRespVO();
                // 获取 id
                DeviceLevelDO deviceLevel = deviceLevelMapper.selectOne(
                        Wrappers.<DeviceLevelDO>lambdaQuery()
                                .eq(DeviceLevelDO::getDeviceId, deviceId)
                                .eq(DeviceLevelDO::getType, reqVO.getType())
                                .last("limit 1")
                );
                BeanUtil.copyProperties(deviceLevel, deviceLevelRespVO);
                Optional.ofNullable(deviceRespDTO)
                        .map(DeviceRespDTO::getThirdId)
                        .ifPresent(deviceLevelRespVO::setThirdId);
                Optional.ofNullable(deviceRespDTO)
                        .map(DeviceRespDTO::getSpaceName)
                        .ifPresent(deviceLevelRespVO::setSpaceName);
                deviceLevelRespVO.setStartTime(reqVO.getStartTime());
                deviceLevelRespVO.setStartTotal(firstTotal);
                deviceLevelRespVO.setEndTime(reqVO.getEndTime());
                deviceLevelRespVO.setEndTotal(lastTotal);
                deviceLevelRespVO.setValue(totalValue); // 使用时间段内的value总和作为用量
                result.add(deviceLevelRespVO);
            }
        }
        // 2. 空值填充
        for(String deviceId: deviceIdSet){
            if(result.stream().map(DeviceLevelRespVO::getDeviceId).anyMatch(deviceId::equals)){
                continue;
            }
            DeviceRespDTO deviceRespDTO = deviceRespDTOMap.get(deviceId);
            DeviceLevelRespVO deviceLevelRespVO = new DeviceLevelRespVO();
            // 获取 id
            DeviceLevelDO deviceLevel = deviceLevelMapper.selectOne(
                    Wrappers.<DeviceLevelDO>lambdaQuery()
                            .eq(DeviceLevelDO::getDeviceId, deviceId)
                            .eq(DeviceLevelDO::getType, reqVO.getType())
                            .last("limit 1")
            );
            BeanUtil.copyProperties(deviceLevel, deviceLevelRespVO);
            Optional.ofNullable(deviceRespDTO)
                    .map(DeviceRespDTO::getThirdId)
                    .ifPresent(deviceLevelRespVO::setThirdId);
            Optional.ofNullable(deviceRespDTO)
                    .map(DeviceRespDTO::getSpaceName)
                    .ifPresent(deviceLevelRespVO::setSpaceName);
            deviceLevelRespVO.setStartTime(reqVO.getStartTime());
            deviceLevelRespVO.setStartTotal(BigDecimal.ZERO);
            deviceLevelRespVO.setEndTime(reqVO.getEndTime());
            deviceLevelRespVO.setEndTotal(BigDecimal.ZERO);
            deviceLevelRespVO.setValue(BigDecimal.ZERO);
            result.add(deviceLevelRespVO);
        }
        return result;
    }

    private BigDecimal extractTotalFromHits(TopHits hitsAgg, Boolean isFirstTotal) {
        if (hitsAgg.getHits().getHits().length == 0) {
            return BigDecimal.ZERO; // 无数据时返回零或根据需求处理
        }

        // 获取 total 和 value 字段的值
        Map<String, Object> source = hitsAgg.getHits().getHits()[0].getSourceAsMap();
        Object totalValue = source.get("total");
        Object usedValue = source.get("value");

        // 统一转换为 BigDecimal 并计算
        try {
            BigDecimal total = convertToBigDecimal(totalValue);
            BigDecimal used = convertToBigDecimal(usedValue);

            // 根据 isLastTotal 决定是否减去 usedValue
            return isFirstTotal ? total.subtract(used) : total;

        } catch (Exception e) {
            throw new RuntimeException("[extractTotalFromHits] 数据解析失败: " + e.getMessage());
        }
    }

    /**
     * 统一转换数值为 BigDecimal（支持 Integer、Long、Double、String 等类型）
     */
    private BigDecimal convertToBigDecimal(Object value) {
        if (value instanceof Integer) {
            return BigDecimal.valueOf((Integer) value);
        } else if (value instanceof Long) {
            return BigDecimal.valueOf((Long) value);
        } else if (value instanceof Double) {
            return BigDecimal.valueOf((Double) value);
        } else if (value instanceof String) {
            return new BigDecimal((String) value);
        } else {
            throw new IllegalArgumentException("不支持的数据类型: " + value.getClass().getName());
        }
    }

    @Override
    public MeteringDeviceRegionRespVO meteringDeviceRegion(MeteringDeviceRegionReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        List<Map<String, Object>> objectResult = new ArrayList<>();
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours() - 1; // 转换为天数

        }
        MeteringDeviceRespVO totalRespVO = new MeteringDeviceRespVO();
        MeteringEnergyReqVO meteringEnergyReqVO = new MeteringEnergyReqVO();
        if (reqVO.getLocalIds() != null) {
            meteringEnergyReqVO.setLocalId(reqVO.getLocalIds());
        }
        meteringEnergyReqVO.setEndStringTime(reqVO.getEndTime());
        meteringEnergyReqVO.setStartStringTime(reqVO.getStartTime());
        meteringEnergyReqVO.setRelationType(reqVO.getType());
        if (reqVO.getType() != null) {
            meteringEnergyReqVO.setType(reqVO.getType());
        }
        totalRespVO = meteringMapper.getStatisticsLocalCounts(meteringEnergyReqVO);

        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        int j = (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        int k = reqVO.getPageNo() * reqVO.getPageSize() > daysBetween + 1 ? (int) daysBetween + 1 : reqVO.getPageNo() * reqVO.getPageSize();
        for (int i = j; i < k; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            MeteringEnergyReqVO meteringEnergyVO = new MeteringEnergyReqVO();
            if (reqVO.getLocalIds() != null) {
                meteringEnergyVO.setLocalId(reqVO.getLocalIds());
            }
            meteringEnergyVO.setEndStringTime(endTime);
            meteringEnergyVO.setStartStringTime(startTime);
            meteringEnergyVO.setRelationType(reqVO.getType());
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO = meteringMapper.getStatisticsLocalCounts(meteringEnergyVO);
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(totalRespVO.getValue().longValue());
        respVO.setList(resultList);
        return respVO;
    }

    public MeteringDeviceRegionRespVO meteringDeviceRegionAll(MeteringDeviceRegionReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        List<Map<String, Object>> objectResult = new ArrayList<>();
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours() - 1; // 转换为天数

        }
        MeteringDeviceRespVO totalRespVO = new MeteringDeviceRespVO();
        MeteringEnergyReqVO meteringEnergyReqVO = new MeteringEnergyReqVO();
        String spaceName = "从化文化";
        if (reqVO.getLocalIds() != null) {
            meteringEnergyReqVO.setLocalId(reqVO.getLocalIds());
            spaceName = this.spaceApi.getSpaceById(reqVO.getLocalIds()).getData().getSpaceName();
        }
        meteringEnergyReqVO.setEndStringTime(reqVO.getEndTime());
        meteringEnergyReqVO.setStartStringTime(reqVO.getStartTime());
        meteringEnergyReqVO.setRelationType(reqVO.getType());
        if (reqVO.getType() != null) {
            meteringEnergyReqVO.setType(reqVO.getType());
        }
        totalRespVO = meteringMapper.getStatisticsLocalCounts(meteringEnergyReqVO);

        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        for (int i = 0; i < daysBetween + 1; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            MeteringEnergyReqVO meteringEnergyVO = new MeteringEnergyReqVO();
            if (reqVO.getLocalIds() != null) {
                meteringEnergyVO.setLocalId(reqVO.getLocalIds());
            }
            meteringEnergyVO.setEndStringTime(endTime);
            meteringEnergyVO.setStartStringTime(startTime);
            meteringEnergyVO.setRelationType(reqVO.getType());
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO = meteringMapper.getStatisticsLocalCounts(meteringEnergyVO);
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            if (DateTypeEnum.DAY.equals(countType)) {
                maintenanceDeviceVO.setStartTime(startTime.substring(0, 10));
            }
            maintenanceDeviceVO.setSpaceName(spaceName);
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(totalRespVO.getValue().longValue());
        respVO.setList(resultList);
        return respVO;
    }

    @Override
    public MeteringEnergyRespVO meteringEnergyFlow(MeteringEnergyFlowReqVO reqVO) {
        // 查出每个区域用能总数
        List<LocationRespVO> locationTree = locationService.getLocationTree();
        List<MeteringEnergyFlowRespVO> meteringEnergyFlowResp = new ArrayList<>();
        // 扁平化
        List<String> stringList = new ArrayList<>();
        // 遍历所有区域
        for (LocationRespVO location : locationTree) {
            stringList.add(location.getName());
            // ===========设置二级========
            List<LocationRespVO> children = location.getChildren();
            if (ObjectUtil.isNotNull(children) && !children.isEmpty()) {
                for (LocationRespVO child : children) {
                    BigDecimal value = getEnergyUsage(reqVO.getType(),
                            child.getId(), reqVO.getStartTime(), reqVO.getEndTime());
                    if (BigDecimal.ZERO.compareTo(value) == 0) {
                        continue;
                    }
                    stringList.add(location.getName() + "_" + child.getName());
                    MeteringEnergyFlowRespVO meteringEnergyFlowRespVO = new MeteringEnergyFlowRespVO();
                    // 属性预设
                    meteringEnergyFlowRespVO.setHeadKeys(location.getName());
                    meteringEnergyFlowRespVO.setTailKeys(location.getName() + "_" + child.getName());
                    // 计算用能
                    meteringEnergyFlowRespVO.setValue(value);
                    meteringEnergyFlowResp.add(meteringEnergyFlowRespVO);
                }
            }
        }
        MeteringEnergyRespVO meteringEnergyRespVO = new MeteringEnergyRespVO();
        meteringEnergyRespVO.setData(stringList);
        meteringEnergyRespVO.setLinks(meteringEnergyFlowResp);
        return meteringEnergyRespVO;
    }

    /**
     * 根据能源类型获取能源使用量
     *
     * @param type       类型
     * @param locationId 区域Id
     * @param startTime  开始时间
     * @param endTime    结束时间
     * @return 结果
     */
    private BigDecimal getEnergyUsage(Integer type, String locationId, String startTime, String endTime) {
        // 获取设备信息
        List<LocationDeviceRelationDO> locationDeviceRelationList = locationDeviceRelationMapper
                .selectList(new LambdaQueryWrapper<LocationDeviceRelationDO>()
                        .eq(LocationDeviceRelationDO::getLocationId, locationId)
                        .eq(LocationDeviceRelationDO::getType, type));
        if (CollUtil.isEmpty(locationDeviceRelationList)) {
            log.info("当前区域无有效设备信息，区域id为：{}", locationId);
            return BigDecimal.ZERO;
        }
        List<String> deviceIdList = locationDeviceRelationList.stream().map(LocationDeviceRelationDO::getDeviceId).collect(Collectors.toList());
        // 获取产品信息
        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getCheckedData();
        if (CollUtil.isEmpty(productList)) {
            log.info("当前区域无有效产品信息，区域id为：{}", locationId);
            return BigDecimal.ZERO;
        }

        // 拼接索引
        Set<String> indexNames;
        if (EnergyTypeConstants.ELECT.getKey().equals(type)) {
            // 电
            indexNames = esUtils.indexNamesToElectric(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
        } else if (EnergyTypeConstants.WATER.getKey().equals(type)) {
            // 水
            indexNames = esUtils.indexNamesToWater(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
        } else {
            // 气
            indexNames = esUtils.indexNamesToGas(productList.stream()
                    .map(dto -> String.valueOf(dto.getId()))
                    .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
        }
        // 如果没有索引则全部赋0
        if (null != indexNames && !indexNames.isEmpty()) {
            if (EnergyTypeConstants.ELECT.getKey().equals(type)) {
                // 电
                SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                        .between(ElectricMeterDocument::getTimestamp,
                                // 传入起始时间有可能为null
                                Optional.ofNullable(startTime)
                                        .map(time -> getTimestamp(DateUtil.parse(time, "yyyy-MM-dd HH:mm:ss")))
                                        .orElse(0L),
                                getTimestamp(DateUtil.parse(endTime, "yyyy-MM-dd HH:mm:ss")))
                        .sum(ElectricMeterDocument::getValue));
                return BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            } else if (EnergyTypeConstants.WATER.getKey().equals(type)) {
                // 水
                SearchResponse response = waterMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                        .between(ElectricMeterDocument::getTimestamp,
                                // 传入起始时间有可能为null
                                Optional.ofNullable(startTime)
                                        .map(time -> getTimestamp(DateUtil.parse(time, "yyyy-MM-dd HH:mm:ss")))
                                        .orElse(0L),
                                getTimestamp(DateUtil.parse(endTime, "yyyy-MM-dd HH:mm:ss")))
                        .sum(ElectricMeterDocument::getValue));
                return BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            } else {
                // 气
                SearchResponse response = gasMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                        .between(ElectricMeterDocument::getTimestamp,
                                // 传入起始时间有可能为null
                                Optional.ofNullable(startTime)
                                        .map(time -> getTimestamp(DateUtil.parse(time, "yyyy-MM-dd HH:mm:ss")))
                                        .orElse(0L),
                                getTimestamp(DateUtil.parse(endTime, "yyyy-MM-dd HH:mm:ss")))
                        .sum(ElectricMeterDocument::getValue));
                return BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }
        }
        return BigDecimal.ZERO;
    }

    @Override
    public MeteringEnergyRespVO meteringCarbonDecomposition(MeteringEnergyFlowReqVO reqVO) {
        // 获取区域能耗总量
        MeteringEnergyRespVO meteringEnergyRespVO = meteringEnergyFlow(reqVO);
        // 获取碳排因子(二氧化碳)
        CarbonDataConfigurationDO carbonDataConfigurationDO = carbonDataConfigurationMapper.selectOne(CarbonDataConfigurationDO::getType, reqVO.getType());
        if (ObjectUtil.isEmpty(carbonDataConfigurationDO)) {
            log.info("非法类型，请求对象：{}", reqVO);
            return meteringEnergyRespVO;
        }
        // 数据处理
        meteringEnergyRespVO.getLinks()
                .forEach(m -> {
                    m.setValue(
                            m.getValue().multiply(new BigDecimal(carbonDataConfigurationDO.getCarbonDioxide()))
                                    .divide(new BigDecimal(1000), 2, RoundingMode.HALF_UP)
                    );
                });
        return meteringEnergyRespVO;
    }

    @Override
    public List<MeteringTypeOrderlyRespVO> meteringTypeDeviceOrderly(MeteringComparisonReqVO reqVO) {
        List<MeteringTypeOrderlyRespVO> mapList = new ArrayList<>();
        if (null == reqVO.getLocalIds()) {
            return mapList;
        }
        for (List<String> deviceIdList : reqVO.getLocalIds()) {
            // 每个对比项
            // 实际上是传入deviceId
            if (deviceIdList.isEmpty()) {
                log.info("非法设备IDS: [{}}", JSONUtil.toJsonStr(reqVO));
                throw exception(METERING_DEVICE_ILLEGAL_DEVICE);
            }
            if (deviceIdList.size() > 10) {
                throw exception("最多支持10个查询");
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < deviceIdList.size(); i++) {
                // 即使deviceId是非法的 也不会告知前端
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(deviceIdList.get(i));
                if (ObjectUtil.isNotEmpty(device.getData())) {
                    DeviceRespDTO deviceRespDTO = device.getData();
                    if (StringUtils.isNotBlank(deviceRespDTO.getDeviceName())) {
                        stringBuilder.append(deviceRespDTO.getDeviceName());
                        if (i < deviceIdList.size() - 1) {
                            stringBuilder.append("+");
                        }
                    }
                } else {
                    log.info("当前设备id不存在，deviceId：{}", deviceIdList.get(i));
                }
            }
            // 根据deviceId获取productId
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getCheckedData();
            BigDecimal value = BigDecimal.ZERO;
            Set<String> indexNames;
            if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                // 电
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                // 水
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            } else {
                // 气
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }
            // 如果没有索引则全部赋0
            if (CollUtil.isNotEmpty(indexNames)) {
                SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                        .between(ElectricMeterDocument::getTimestamp,
                                getTimestamp(DateUtil.parse(reqVO.getStartTime(), "yyyy-MM-dd HH:mm:ss")),
                                getTimestamp(DateUtil.parse(reqVO.getEndTime(), "yyyy-MM-dd HH:mm:ss")))
                        .sum(ElectricMeterDocument::getValue));
                value = BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                        .setScale(2, RoundingMode.HALF_UP);
            }
            MeteringTypeOrderlyRespVO respVO = new MeteringTypeOrderlyRespVO();
            respVO.setName(stringBuilder.toString());
            respVO.setValue(value);
            mapList.add(respVO);
        }
        return mapList;
    }

    @Override
    public List<MeteringTypeOrderlyRespVO> meteringTypeDeviceTrend(MeteringComparisonReqVO reqVO) {
        List<MeteringTypeOrderlyRespVO> mapList = new ArrayList<>();
        // 没有数据不处理
        if (null == reqVO.getLocalIds()) {
            return mapList;
        }
        // 实际上是传设备id list
        for (List<String> deviceIdList : reqVO.getLocalIds()) {
            if (deviceIdList.size() == 0) {
                log.info("非法设备IDS: [{}}", JSONUtil.toJsonStr(reqVO));
                throw exception(METERING_DEVICE_ILLEGAL_DEVICE);
            }
            if (deviceIdList.size() > 10) {
                throw exception("最多支持10个查询");
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < deviceIdList.size(); i++) {
                // 即使deviceId是非法的 也不会告知前端
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(deviceIdList.get(i));
                if (ObjectUtil.isNotEmpty(device.getData())) {
                    DeviceRespDTO deviceRespDTO = device.getData();
                    if (StringUtils.isNotBlank(deviceRespDTO.getDeviceName())) {
                        stringBuilder.append(deviceRespDTO.getDeviceName());
                        if (i < deviceIdList.size() - 1) {
                            stringBuilder.append("+");
                        }
                    }
                } else {
                    log.info("当前设备id不存在，deviceId：{}", deviceIdList.get(i));
                }
            }
            // 准备index
            Set<String> indexNames = null;
            MeteringTypeOrderlyRespVO respVO = new MeteringTypeOrderlyRespVO();
            BigDecimal value = BigDecimal.ZERO;
            // 获取产品id
            List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceIdList).getCheckedData();
            if (EnergyTypeConstants.ELECT.getKey().equals(reqVO.getType())) {
                // 电
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), ElectricMeterMapper.getAndFormatIndexNameAlias::get);
            } else if (EnergyTypeConstants.WATER.getKey().equals(reqVO.getType())) {
                // 水
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), WaterMeterMapper.getAndFormatIndexNameAlias::get);
            } else {
                // 气
                indexNames = esUtils.indexNames(productList.stream()
                        .map(dto -> String.valueOf(dto.getId()))
                        .collect(Collectors.toSet()), GasMeterMapper.getAndFormatIndexNameAlias::get);
            }
            // 每个时间需要查一次
            // 时间处理
            List<MeteringDeviceRespVO> resultList = new ArrayList<>();
            DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
            Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter)
                    , LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter));
            long daysBetween = 1;
            if (DateTypeEnum.DAY.equals(countType)) {
                daysBetween = duration.toDays();
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                daysBetween = duration.toHours();
            }

            for (int i = 0; i < daysBetween + 1; i++) {
                LocalDateTime startTime = null;
                LocalDateTime endTime = null;
                if (DateTypeEnum.DAY.equals(countType)) {
                    LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                    startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
                    endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
                } else if (DateTypeEnum.HOUR.equals(countType)) {
                    startTime = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                    endTime = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                    // 如果是最后一个时间点，则让结束时间等于开始时间，否则会出现，统计多一个小时数据的情况
                    if (i >= daysBetween){
                        endTime = startTime;
                    }
                }
                // 初始化MeteringDeviceRespVO
                MeteringDeviceRespVO meteringDeviceRespVO = new MeteringDeviceRespVO();
                if (DateTypeEnum.DAY.equals(countType)) {
                    // 如果维度是天，只要前10位
                    meteringDeviceRespVO.setDimension(dateTimeFormatter.format(startTime).substring(0, 10));
                } else {
                    meteringDeviceRespVO.setDimension(dateTimeFormatter.format(startTime));
                }
                meteringDeviceRespVO.setStartTime(dateTimeFormatter.format(startTime));
                meteringDeviceRespVO.setEndTime(dateTimeFormatter.format(endTime));
                meteringDeviceRespVO.setValue(value);
                if (null != indexNames && indexNames.size() > 0) {
                    SearchResponse response = electricMeterMapper.search(new LambdaEsQueryWrapper<ElectricMeterDocument>()
                            .indexName(indexNames.toArray(new String[0]))
                            .in(ElectricMeterDocument::getDeviceId, deviceIdList)
                            .between(ElectricMeterDocument::getTimestamp,
                                    getTimestamp(startTime),
                                    getTimestamp(endTime))
                            .sum(ElectricMeterDocument::getValue));
                    value = BigDecimal.valueOf(((ParsedSum) response.getAggregations().get("valueSum")).getValue())
                            .setScale(2, RoundingMode.HALF_UP);
                    // 准备MeteringDeviceRespVO 的集合
                    meteringDeviceRespVO.setValue(value);
                }
                resultList.add(meteringDeviceRespVO);
            }
            respVO.setName(stringBuilder.toString());
            respVO.setList(resultList);
            mapList.add(respVO);
        }

        return mapList;
    }

    @Override
    public MeteringDeviceRegionRespVO meteringDeviceKeynote(MeteringDeviceReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours() - 1; // 转换为天数

        }
        MeteringEnergyReqVO meteringEnergyReqVO = new MeteringEnergyReqVO();
        LambdaQueryWrapper<ProductDeviceRelationDO> lqw = Wrappers.lambdaQuery();
        // 查找产品或者设备底下关联的电表
        if (StringUtils.isNotBlank(reqVO.getProductCode())) {
            lqw.eq(true, ProductDeviceRelationDO::getProductId, reqVO.getProductCode());
            lqw.eq(true, ProductDeviceRelationDO::getType, DataTypeConstants.PRODUCT_TYPE);
            ProductCategoryRespDTO data = this.productCategoryApi.getProductCategoryByCode(reqVO.getProductCode()).getData();
            meteringEnergyReqVO.setRelationType(DataTypeConstants.ELECTRICITY_METER);
            meteringEnergyReqVO.setDeviceId(data.getId());
        }
        if (StringUtils.isNotBlank(reqVO.getDeviceCode())) {
            DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
            dto.setDeviceCode(reqVO.getDeviceCode());
            DeviceRespDTO data = this.deviceApi.getByDeviceCode(dto).getData();
            meteringEnergyReqVO.setRelationType(DataTypeConstants.ELECTRICITY_METER);
            meteringEnergyReqVO.setDeviceId(data.getId());
        }
        MeteringDeviceRespVO totalRespVO = new MeteringDeviceRespVO();

        meteringEnergyReqVO.setStartStringTime(reqVO.getStartTime());
        meteringEnergyReqVO.setEndStringTime(reqVO.getEndTime());
        meteringEnergyReqVO.setType(DataTypeConstants.ELECTRICITY_METER);
        totalRespVO = meteringMapper.getStatisticsDeviceByCount(meteringEnergyReqVO);
        // 获取总类
        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        int j = (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        int k = reqVO.getPageNo() * reqVO.getPageSize() > daysBetween + 1 ? (int) daysBetween + 1 : reqVO.getPageNo() * reqVO.getPageSize();
        for (int i = j; i < k; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            if (StringUtils.isNotBlank(reqVO.getProductCode())) {
                meteringEnergyReqVO.setRelationType(DataTypeConstants.PRODUCT_TYPE);
            } else {
                meteringEnergyReqVO.setRelationType(DataTypeConstants.PRODUCT_TYPE);
            }
            meteringEnergyReqVO.setStartStringTime(startTime);
            meteringEnergyReqVO.setEndStringTime(endTime);
            meteringEnergyReqVO.setType(DataTypeConstants.ELECTRICITY_METER);
            MeteringDeviceRespVO maintenanceDeviceVO = meteringMapper.getStatisticsDeviceByCount(meteringEnergyReqVO);
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(totalRespVO.getValue().longValue());
        respVO.setList(resultList);
        return respVO;
    }

    public MeteringDeviceRegionRespVO meteringDeviceKeynoteAll(MeteringDeviceReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours() - 1; // 转换为天数

        }
        MeteringEnergyReqVO meteringEnergyReqVO = new MeteringEnergyReqVO();
        LambdaQueryWrapper<ProductDeviceRelationDO> lqw = Wrappers.lambdaQuery();
        // 查找产品或者设备底下关联的电表
        ProductCategoryRespDTO data = new ProductCategoryRespDTO();
        DeviceRespDTO deviceRespDTO = new DeviceRespDTO();
        if (StringUtils.isNotBlank(reqVO.getProductCode())) {
            lqw.eq(true, ProductDeviceRelationDO::getProductId, reqVO.getProductCode());
            lqw.eq(true, ProductDeviceRelationDO::getType, DataTypeConstants.PRODUCT_TYPE);
            data = this.productCategoryApi.getProductCategoryByCode(reqVO.getProductCode()).getData();
            meteringEnergyReqVO.setRelationType(DataTypeConstants.ELECTRICITY_METER);
            meteringEnergyReqVO.setDeviceId(data.getId());
        }
        if (StringUtils.isNotBlank(reqVO.getDeviceCode())) {
            DeviceQueryRespDTO dto = new DeviceQueryRespDTO();
            dto.setDeviceCode(reqVO.getDeviceCode());
            deviceRespDTO = this.deviceApi.getByDeviceCode(dto).getData();
            meteringEnergyReqVO.setRelationType(DataTypeConstants.ELECTRICITY_METER);
            meteringEnergyReqVO.setDeviceId(deviceRespDTO.getId());
        }
        MeteringDeviceRespVO totalRespVO = new MeteringDeviceRespVO();

        meteringEnergyReqVO.setStartStringTime(reqVO.getStartTime());
        meteringEnergyReqVO.setEndStringTime(reqVO.getEndTime());
        meteringEnergyReqVO.setType(DataTypeConstants.ELECTRICITY_METER);
        totalRespVO = meteringMapper.getStatisticsDeviceByCount(meteringEnergyReqVO);
        // 获取总类
        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        for (int i = 0; i < daysBetween + 1; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            if (StringUtils.isNotBlank(reqVO.getProductCode())) {
                meteringEnergyReqVO.setRelationType(DataTypeConstants.PRODUCT_TYPE);
            } else {
                meteringEnergyReqVO.setRelationType(DataTypeConstants.PRODUCT_TYPE);
            }
            meteringEnergyReqVO.setStartStringTime(startTime);
            meteringEnergyReqVO.setEndStringTime(endTime);
            meteringEnergyReqVO.setType(DataTypeConstants.ELECTRICITY_METER);
            MeteringDeviceRespVO maintenanceDeviceVO = meteringMapper.getStatisticsDeviceByCount(meteringEnergyReqVO);
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            if (DateTypeEnum.DAY.equals(countType)) {
                maintenanceDeviceVO.setStartTime(startTime.substring(0, 10));
                maintenanceDeviceVO.setDimension(startTime.substring(0, 10));
            }
            if (StringUtils.isNotBlank(reqVO.getProductCode())) {
                maintenanceDeviceVO.setDeviceName(data.getCategoryName());
            }
            if (StringUtils.isNotBlank(reqVO.getDeviceCode())) {
                maintenanceDeviceVO.setDeviceName(deviceRespDTO.getDeviceName());
            }
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(totalRespVO.getValue().longValue());
        respVO.setList(resultList);
        return respVO;
    }

    @Override
    public MeteringDeviceRegionRespVO meteringDeviceTechnology(MeteringDeviceReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        List<Map<String, Object>> objectResult = new ArrayList<>();
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours(); // 转换为天数
        }
        // 需要
        if (reqVO.getProcessId() > 0) {
            DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
            dictDataReqDTO.setDictType(DictTypeConstants.PROCESS_TYPE);
            CommonResult<List<DictDataRespDTO>> result = dictDataApi.getDictList(dictDataReqDTO);
        }
        // 根据工艺信息去查询关联所对应的设备
        // 根据设备code去查询电量
        // MeteringDeviceRespVO totalRespVO = meteringMapper.statisticsDevicesCounts(reqVO.getStartTime(), reqVO.getEndTime(),DataTypeConstants.ELECTRICITY_METER, stringLists);
        // 获取总类
        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        int j = (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        int k = reqVO.getPageNo() * reqVO.getPageSize() > daysBetween + 1 ? (int) daysBetween + 1 : reqVO.getPageNo() * reqVO.getPageSize();
        for (int i = j; i < k; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO.setName(Integer.valueOf(reqVO.getProcessId().toString()));
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            maintenanceDeviceVO.setValue(BigDecimal.ZERO);
            maintenanceDeviceVO.setDimension(startTime);
            // MeteringDeviceRespVO maintenanceDeviceVO = meteringMapper.statisticsDevicesCounts(startTime, endTime, DataTypeConstants.ELECTRICITY_METER, stringLists);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(0L);
        respVO.setList(resultList);
        return respVO;
    }

    public MeteringDeviceRegionRespVO meteringDeviceTechnologyAll(MeteringDeviceReqVO reqVO) {
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        Duration duration = Duration.between(LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter), LocalDateTime.parse(reqVO.getEndTime(), dateTimeFormatter)); // 获取两个时间点之间的持续时间
        List<Map<String, Object>> objectResult = new ArrayList<>();
        long daysBetween = 1;
        if (DateTypeEnum.DAY.equals(countType)) {
            daysBetween = duration.toDays(); // 转换为天数
        } else if (DateTypeEnum.HOUR.equals(countType)) {
            daysBetween = duration.toHours(); // 转换为天数
        }
        // 需要
        if (reqVO.getProcessId() > 0) {
            DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
            dictDataReqDTO.setDictType(DictTypeConstants.PROCESS_TYPE);
            CommonResult<List<DictDataRespDTO>> result = dictDataApi.getDictList(dictDataReqDTO);
        }
        // 根据工艺信息去查询关联所对应的设备
        // 根据设备code去查询电量
        // 获取总类
        List<MeteringDeviceRespVO> resultList = new ArrayList<>();
        for (int i = 0; i < daysBetween + 1; i++) {
            String startTime = null;
            String endTime = null;
            if (DateTypeEnum.DAY.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusDays(i);
                startTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                endTime = dateTimeFormatter.format(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
            } else if (DateTypeEnum.HOUR.equals(countType)) {
                LocalDateTime now = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i);
                LocalDateTime endNow = LocalDateTime.parse(reqVO.getStartTime(), dateTimeFormatter).plusHours(i + 1);
                startTime = dateTimeFormatter.format(now);
                endTime = dateTimeFormatter.format(endNow);
            }
            MeteringDeviceRespVO maintenanceDeviceVO = new MeteringDeviceRespVO();
            maintenanceDeviceVO.setName(Integer.valueOf(reqVO.getProcessId().toString()));
            maintenanceDeviceVO.setStartTime(startTime);
            maintenanceDeviceVO.setEndTime(endTime);
            maintenanceDeviceVO.setValue(BigDecimal.ZERO);
            maintenanceDeviceVO.setDimension(startTime);
            // 没有数值则设置默认值
            if (maintenanceDeviceVO == null) {
                maintenanceDeviceVO = new MeteringDeviceRespVO(DateUtil.parse(startTime).toDateStr(), null, null, null, BigDecimal.ZERO, startTime, endTime);
            }
            DictDataRespDTO data = dictDataApi.getDictData(DictTypeConstants.PROCESS_TYPE, maintenanceDeviceVO.getName().toString()).getData();
            maintenanceDeviceVO.setDeviceName(data.getLabel());
            if (DateTypeEnum.DAY.equals(countType)) {
                maintenanceDeviceVO.setStartTime(startTime.substring(0, 10));
                maintenanceDeviceVO.setDimension(startTime.substring(0, 10));
            }
            resultList.add(maintenanceDeviceVO);
        }
        MeteringDeviceRegionRespVO respVO = new MeteringDeviceRegionRespVO();
        respVO.setTotal(daysBetween + 1);
        respVO.setTotalResult(0L);
        respVO.setList(resultList);
        return respVO;
    }

    @Override
    public void meteringDeviceExport(DeviceLevelPageReqVO reqVO, HttpServletResponse response) {
        // 2024年6月26日: fix#1003763 https://www.tapd.cn/35323954/bugtrace/bugs/view?bug_id=1135323954001003763
        reqVO.setPageNo(1);
        // 最大条数 1w 条
        reqVO.setPageSize(10000);
        List<DeviceLevelRespVO> deviceLevelRespVOList = Optional.of(meteringDeviceReport(reqVO))
                .orElse(PageResult.empty())
                .getList();
        List<MeterDeviceExcelVO> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(deviceLevelRespVOList)) {
            list = deviceLevelRespVOList.stream()
                    .map(dl -> {
                        MeterDeviceExcelVO excelVO = new MeterDeviceExcelVO();
                        BeanUtils.copyProperties(dl, excelVO);
                        Optional.ofNullable(dl.getRespVO())
                                .map(ElectricMeterDocument::getCollectionTime)
                                .ifPresent(excelVO::setCollectionTime);
                        Optional.ofNullable(dl.getRespVO())
                                .map(ElectricMeterDocument::getTotal)
                                .ifPresent(excelVO::setTotal);
                        return excelVO;
                    })
                    .collect(Collectors.toList());
        }
        // 获取导出 excel 类型
        Class<?> excelClass = switch (reqVO.getType()) {
            case DataTypeConstants.ELECTRICITY_METER -> MeterDeviceExcelVO.class;
            case DataTypeConstants.WATER_METERS -> MeterDeviceWaterExcelVO.class;
            case DataTypeConstants.THE_GAS_METER -> MeterDeviceGasExcelVO.class;
            default -> {
                log.error("【实时抄表】设备类型不匹配");
                throw exception("【实时抄表】传入父节点类型异常！");
            }
        };

        try (
                ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream(), excelClass)
                        .registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12))
                        .build()
        ) {
            WriteSheet sheet = EasyExcel.writerSheet(0, "实时抄表").build();
            excelWriter.write(list, sheet);
        } catch (Exception e) {
            log.error("[meteringDeviceExport] 导出 excel 失败: [{}]", e.getLocalizedMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void meteringHistoryExportExcel(DeviceReportHistoryReqVO reqVO, HttpServletResponse response) {
        List<DeviceLevelRespVO> deviceLevelRespVOList = Optional.of(meteringDeviceReportHistory(reqVO))
                .orElse(ListUtil.empty());
        // 对象转换
        List<MeterDeviceHistoryExcelVO> excelList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deviceLevelRespVOList)) {
            excelList = deviceLevelRespVOList.stream()
                    .map(dl -> {
                        MeterDeviceHistoryExcelVO historyExcelVO = new MeterDeviceHistoryExcelVO();
                        BeanUtils.copyProperties(dl, historyExcelVO);
                        return historyExcelVO;
                    })
                    .collect(Collectors.toList());
        }
        // 分成三种情况
        Class<?> excelClass = null;
        switch (reqVO.getType()) {
            case DataTypeConstants.ELECTRICITY_METER:
                excelClass = MeterDeviceHistoryExcelVO.class;
                break;
            case DataTypeConstants.WATER_METERS:
                excelClass = MeterWaterHistoryExcelVO.class;
                break;
            case DataTypeConstants.THE_GAS_METER:
                excelClass = MeterGasHistoryExcelVO.class;
                break;
            default:
                log.error("【历史抄表】设备类型不匹配");
                throw exception("【历史抄表】传入父节点类型异常！");
        }
        try (
                ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream(), excelClass)
                        .registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12))
                        .build()
        ) {
            WriteSheet sheet = EasyExcel.writerSheet(0, "历史抄表").build();
            excelWriter.write(excelList, sheet);
        } catch (Exception e) {
            log.error("[meteringHistoryExportExcel] 导出 excel 失败：[{}]", e.getLocalizedMessage(), e);
            throw exception("导出历史抄表数据失败！");
        }
    }

    /**
     * 历史抄表-导出
     * 与上面历史抄表-导出功能接口meteringHistoryExportExcel()的区别是用量统计的不同
     * @param reqVO 请求参数
     * @param response
     */
    @Override
    public void meteringHistoryUsageExportExcel(DeviceReportHistoryReqVO reqVO, HttpServletResponse response) {
        List<DeviceLevelRespVO> deviceLevelRespVOList = Optional.of(meteringDeviceUsageReportHistory(reqVO))
                .orElse(ListUtil.empty());
        // 对象转换
        List<MeterDeviceHistoryExcelVO> excelList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deviceLevelRespVOList)) {
            excelList = deviceLevelRespVOList.stream()
                    .map(dl -> {
                        MeterDeviceHistoryExcelVO historyExcelVO = new MeterDeviceHistoryExcelVO();
                        BeanUtils.copyProperties(dl, historyExcelVO);
                        return historyExcelVO;
                    })
                    .collect(Collectors.toList());
        }
        // 分成三种情况
        Class<?> excelClass = null;
        switch (reqVO.getType()) {
            case DataTypeConstants.ELECTRICITY_METER:
                excelClass = MeterDeviceHistoryExcelVO.class;
                break;
            case DataTypeConstants.WATER_METERS:
                excelClass = MeterWaterHistoryExcelVO.class;
                break;
            case DataTypeConstants.THE_GAS_METER:
                excelClass = MeterGasHistoryExcelVO.class;
                break;
            default:
                log.error("【历史抄表】设备类型不匹配");
                throw exception("【历史抄表】传入父节点类型异常！");
        }
        try (
                ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream(), excelClass)
                        .registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12))
                        .build()
        ) {
            WriteSheet sheet = EasyExcel.writerSheet(0, "历史抄表").build();
            excelWriter.write(excelList, sheet);
        } catch (Exception e) {
            log.error("[meteringHistoryExportExcel] 导出 excel 失败：[{}]", e.getLocalizedMessage(), e);
            throw exception("导出历史抄表数据失败！");
        }
    }

    @Override
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        // 设置下载信息
        response.setContentType("application/vnd.ms-excel");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("历史抄表导入模板", StandardCharsets.UTF_8);
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");

        List<MeterDeviceHistoryImportExcelVO> list = new ArrayList<>();

        // 电表示例
        MeterDeviceHistoryImportExcelVO electric = new MeterDeviceHistoryImportExcelVO();
        electric.setDeviceCode("1f-electric-001");
        electric.setType("1");
        electric.setMeterReading(new BigDecimal("620"));
        electric.setInstallLocation("A1-101-办公区A");
        electric.setCollectionTime(LocalDateTime.of(2025, 1, 1, 0, 0, 0));
        electric.setRemarks("2024/4/31 安装");
        list.add(electric);

        // 水表示例
        MeterDeviceHistoryImportExcelVO water = new MeterDeviceHistoryImportExcelVO();
        water.setDeviceCode("test_water1");
        water.setType("2");
        water.setMeterReading(new BigDecimal("490"));
        water.setInstallLocation("A1-101");
        water.setCollectionTime(LocalDateTime.of(2025, 1, 1, 0, 0, 0));
        water.setRemarks("2024/7/28 安装");
        list.add(water);

        // 气表示例
        MeterDeviceHistoryImportExcelVO gas = new MeterDeviceHistoryImportExcelVO();
        gas.setDeviceCode("test_gas");
        gas.setType("3");
        gas.setMeterReading(new BigDecimal("37"));
        gas.setInstallLocation("A1-101-大区配电房");
        gas.setCollectionTime(LocalDateTime.of(2025, 1, 1, 0, 0, 0));
        gas.setRemarks("2024/10/28 安装");
        list.add(gas);

        // 写入Excel，设置样式
        EasyExcel.write(response.getOutputStream(), MeterDeviceHistoryImportExcelVO.class)
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                .registerWriteHandler(getHorizontalCellStyleStrategy((short) 11))
                .sheet("历史抄表导入")
                .doWrite(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void meteringHistoryImport(MultipartFile file) throws Exception {
        // 检验文件
        if (ObjectUtil.isNull(file)) {
            throw exception("【历史抄表】导入的文件不存在！");
        }
        // 读取Excel文件
        List<MeterDeviceHistoryImportExcelVO> excelDataList = EasyExcel.read(
                        new BufferedInputStream(file.getInputStream()))
                .head(MeterDeviceHistoryImportExcelVO.class)
                .sheet()
                .doReadSync();

        if (CollUtil.isEmpty(excelDataList)) {
            throw exception("【历史抄表】导入的文件内容为空！");
        }
        List<ElectricMeterDocument> documents = processDeviceData(excelDataList);

        // 把处理好的数据批量保存到ES
        if (!documents.isEmpty()) {
            saveToEs(documents);
        }
    }

    /**
     * 处理单个设备的数据
     */
    private List<ElectricMeterDocument> processDeviceData(List<MeterDeviceHistoryImportExcelVO> dataList) {
        List<ElectricMeterDocument> documents = new ArrayList<>();
        dataList.forEach(data -> {
            // 查询设备信息
            DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
            respDTO.setDeviceCode(data.getDeviceCode());
            DeviceRespDTO device = Optional.ofNullable(deviceApi.getByDeviceCode(respDTO))
                    .map(CommonResult::getCheckedData)
                    .orElseThrow(() -> exception("设备不存在：" + data.getDeviceCode()));

            // 查询水电气表对应最新的单价并转换为BigDecimal
            UnitPriceDO unitPrice = unitPriceService.getEffectUnitPrice(
                    LocalDateTime.now(),
                    EnergyUnitPriceTypeEnum.fromType(data.getType()).getType()
            );
            BigDecimal price = Optional.ofNullable(unitPrice)
                    .map(UnitPriceDO::getUnitPrice)
                    .filter(StrUtil::isNotBlank)
                    .map(BigDecimal::new)
                    .orElse(BigDecimal.ZERO);

            // 这里电水气表转换通用
            ElectricMeterDocument document = MeteringConvert.INSTANCE.convertExcelToDocument(data);

            // 设置基础信息
            document.setLogId(IdUtil.fastSimpleUUID())
                    .setDeviceId(String.valueOf(device.getId()))
                    .setCreateTime(LocalDateTime.now())
                    // 抄表时间的时间戳
                    .setTimestamp(getTimestamp(data.getCollectionTime()))
                    .setUnitPrice(price)
                    .setType(data.getType());


            // 第一条数据，查询ES中是否有历史数据
            ElectricMeterDocument lastRecord = getLastRecord(data.getDeviceCode(), data.getType(), data.getCollectionTime());
            if (lastRecord != null) {
                document.setLastTotal(lastRecord.getTotal())
                        // 设置上次的抄表时间
                        .setLastCollectionTime(lastRecord.getCollectionTime());
                BigDecimal value = document.getTotal().subtract(lastRecord.getTotal());
                document.setValue(value)
                        .setCost(value.multiply(price).setScale(4, RoundingMode.HALF_UP));
            } else {
                // 没有历史数据，用量就是当前读数
                document.setValue(document.getTotal())
                        .setCost(document.getTotal().multiply(price).setScale(4, RoundingMode.HALF_UP));
            }

            documents.add(document);
        });
        return documents;
    }

    /**
     * 查询比目前抄表记录早的ES记录 拿到上次抄表记录
     */
    private ElectricMeterDocument getLastRecord(String deviceCode, String type, LocalDateTime beforeTime) {
        EnergyTypeConstants energyTypeConstants = EnergyTypeConstants.ofKey(Integer.parseInt(type));
        // 先获取设备信息
        DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
        respDTO.setDeviceCode(deviceCode);
        DeviceRespDTO device = Optional.ofNullable(deviceApi.getByDeviceCode(respDTO))
                .map(CommonResult::getCheckedData)
                .orElseThrow(() -> exception("设备不存在：" + deviceCode));

        // 获取上个月的时间
        LocalDateTime lastMonthTime = beforeTime.minusMonths(1);

        String indexName = Optional.ofNullable(energyTypeConstants)
                .map(energyType -> switch (energyType) {
                    case ELECT -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(
                            device.getProductId(), lastMonthTime
                    );
                    case WATER -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(
                            device.getProductId(), lastMonthTime
                    );
                    case GAS -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(
                            device.getProductId(), lastMonthTime
                    );
                })
                .orElseThrow(() -> exception("暂不支持该能源类型"));

        // 确保上月的ES indexName有创建 如果没有则创建
        switch (energyTypeConstants) {
            case ELECT -> ElectricMeterMapper.checkAndCreateIndex(
                    () -> indexName,
                    () -> String.valueOf(device.getProductId()),
                    redisUtil::hasKey,
                    electricMeterMapper::existsIndex,
                    redisUtil::set,
                    electricMeterMapper::createIndex
            );
            case WATER -> WaterMeterMapper.checkAndCreateIndex(
                    () -> indexName,
                    () -> String.valueOf(device.getProductId()),
                    redisUtil::hasKey,
                    electricMeterMapper::existsIndex,
                    redisUtil::set,
                    electricMeterMapper::createIndex
            );
            case GAS -> GasMeterMapper.checkAndCreateIndex(
                    () -> indexName,
                    () -> String.valueOf(device.getProductId()),
                    redisUtil::hasKey,
                    electricMeterMapper::existsIndex,
                    redisUtil::set,
                    electricMeterMapper::createIndex
            );
        }

        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                .indexName(indexName)
                .eq(ElectricMeterDocument::getDeviceCode, String.valueOf(device.getDeviceCode()))
                .orderByDesc(ElectricMeterDocument::getTimestamp)
                .limit(1);

        // 根据类型选择对应的Mapper进行查询
        List<ElectricMeterDocument> records = switch (energyTypeConstants) {
            case ELECT -> electricMeterMapper.selectList(queryWrapper);
            case WATER -> waterMeterMapper.selectList(queryWrapper);
            case GAS -> gasMeterMapper.selectList(queryWrapper);
        };

        if (!CollUtil.isEmpty(records)) {
            return records.get(0);  // 返回完整的记录对象
        }
        return null;
    }

    /**
     * 批量保存数据到ES
     */
    private void saveToEs(List<ElectricMeterDocument> documents) {
        if (CollUtil.isEmpty(documents)) {
            return;
        }

        // 先查询所有设备的信息，避免重复查询 不存在的能源设备数据不给录入 避免数据不一致
        Map<String, DeviceRespDTO> deviceMap = documents.stream()
                .map(ElectricMeterDocument::getDeviceCode)
                .distinct()
                .map(deviceCode -> {
                    DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
                    respDTO.setDeviceCode(deviceCode);
                    try {
                        return Optional.ofNullable(deviceApi.getByDeviceCode(respDTO))
                                .map(CommonResult::getCheckedData)
                                .map(device -> new AbstractMap.SimpleEntry<>(deviceCode, device))
                                .orElse(null);
                    } catch (Exception e) {
                        log.info("【历史抄表】导入数据保存至ES时查询到该设备不存在,已跳过:{}", deviceCode, e);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        // 按设备类型和时间分组
        Map<String, Map<String, List<ElectricMeterDocument>>> typeAndDeviceGroup = documents.stream()
                .collect(Collectors.groupingBy(
                        ElectricMeterDocument::getType,
                        Collectors.groupingBy(doc -> {
                            DeviceRespDTO device = deviceMap.get(doc.getDeviceCode());
                            return String.format("%s_%s",
                                    device.getProductId(),
                                    doc.getCollectionTime().format(DateTimeFormatter.ofPattern("yyyyMM")));
                        })
                ));

        // 分别保存到不同的索引
        typeAndDeviceGroup.forEach((type, deviceGroups) -> {
            deviceGroups.forEach((key, docs) -> {
                // 确保按时间顺序处理
                List<ElectricMeterDocument> sortedDocs = docs.stream()
                        .sorted(Comparator.comparing(ElectricMeterDocument::getCollectionTime))
                        .toList();

                try {
                    DeviceRespDTO device = deviceMap.get(sortedDocs.get(0).getDeviceCode());
                    String indexName = getIndexName(type, device, sortedDocs.get(0).getCollectionTime());

                    // 根据类型选择对应的索引创建方法
                    switch (Objects.requireNonNull(EnergyTypeConstants.ofKey(Integer.valueOf(type)))) {
                        case ELECT -> ElectricMeterMapper.checkAndCreateIndex(
                                () -> indexName,
                                () -> String.valueOf(device.getProductId()),
                                redisUtil::hasKey,
                                electricMeterMapper::existsIndex,
                                redisUtil::set,
                                electricMeterMapper::createIndex
                        );
                        case WATER -> WaterMeterMapper.checkAndCreateIndex(
                                () -> indexName,
                                () -> String.valueOf(device.getProductId()),
                                redisUtil::hasKey,
                                waterMeterMapper::existsIndex,
                                redisUtil::set,
                                waterMeterMapper::createIndex
                        );
                        case GAS -> GasMeterMapper.checkAndCreateIndex(
                                () -> indexName,
                                () -> String.valueOf(device.getProductId()),
                                redisUtil::hasKey,
                                gasMeterMapper::existsIndex,
                                redisUtil::set,
                                gasMeterMapper::createIndex
                        );
                    }

                    // 根据类型选择对应的Mapper进行批量插入
                    switch (Objects.requireNonNull(EnergyTypeConstants.ofKey(Integer.valueOf(type)))) {
                        case ELECT -> electricMeterMapper.insertBatch(sortedDocs, indexName);
                        case WATER -> waterMeterMapper.insertBatch(sortedDocs, indexName);
                        case GAS -> gasMeterMapper.insertBatch(sortedDocs, indexName);
                    }

                    log.info("成功导入{}条{}类型数据到索引{}", sortedDocs.size(), type, indexName);
                } catch (Exception e) {
                    log.error("保存{}类型数据失败", type, e);
                    throw new RuntimeException("保存数据失败", e);
                }
            });
        });
    }

    /**
     * 获取索引名称
     */
    private String getIndexName(String type, DeviceRespDTO device, LocalDateTime collectionTime) {
        return Optional.ofNullable(EnergyTypeConstants.ofKey(Integer.parseInt(type)))
                .map(energyType -> switch (energyType) {
                    case ELECT -> ElectricMeterMapper.getAndFormatIndexNameSupplier2.get(
                            String.valueOf(device.getProductId()),
                            collectionTime
                    );
                    case WATER -> WaterMeterMapper.getAndFormatIndexNameSupplier2.get(
                            String.valueOf(device.getProductId()),
                            collectionTime
                    );
                    case GAS -> GasMeterMapper.getAndFormatIndexNameSupplier2.get(
                            String.valueOf(device.getProductId()),
                            collectionTime
                    );
                })
                .orElseGet(() -> {
                    log.warn("不支持的能源类型: {}", type);
                    return null;
                });
    }

    @Override
    public void meteringDeviceRegionExportExcel(MeteringDeviceRegionReqVO reqVO, HttpServletResponse response) {

        MeteringDeviceRegionRespVO result = this.meteringDeviceRegionAll(reqVO);
        ExcelWriter excelWriter = null;
        if (result.getList().size() > 0) {
            DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
            try {
                if (DateTypeEnum.DAY.equals(countType)) {
                    if (DataTypeConstants.ELECTRICITY_METER == reqVO.getType()) {
                        List<MeteringLocalExcelVO> list = MeteringConvert.INSTANCE.convertList05(result.getList());
                        // 测试先写到本地
                        excelWriter = EasyExcel.write(response.getOutputStream(), MeteringLocalExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                        WriteSheet sheet = EasyExcel.writerSheet(0, "区域用能抄表").build();
                        excelWriter.write(list, sheet);

                    } else {
                        List<MeteringLocalExcelOrderVO> list = MeteringConvert.INSTANCE.convertList09(result.getList());
                        // 测试先写到本地
                        excelWriter = EasyExcel.write(response.getOutputStream(), MeteringLocalExcelOrderVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                        WriteSheet sheet = EasyExcel.writerSheet(0, "区域用能抄表").build();
                        excelWriter.write(list, sheet);

                    }

                } else if (DateTypeEnum.HOUR.equals(countType)) {
                    if (DataTypeConstants.ELECTRICITY_METER == reqVO.getType()) {
                        List<MeteringLocalTimeExcelVO> list = MeteringConvert.INSTANCE.convertList07(result.getList());
                        // 测试先写到本地
                        excelWriter = EasyExcel.write(response.getOutputStream(), MeteringLocalTimeExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                        WriteSheet sheet = EasyExcel.writerSheet(0, "区域用能抄表").build();
                        excelWriter.write(list, sheet);
                    } else {
                        List<MeteringLocalTimeExcelOrderVO> list = MeteringConvert.INSTANCE.convertList10(result.getList());
                        // 测试先写到本地
                        excelWriter = EasyExcel.write(response.getOutputStream(), MeteringLocalTimeExcelOrderVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                        WriteSheet sheet = EasyExcel.writerSheet(0, "区域用能抄表").build();
                        excelWriter.write(list, sheet);
                    }

                }

                // 正式response.getOutputStream()

                // 测试发送到本地文件
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                excelWriter.finish();
            }
        }
    }

    @Override
    public void meteringDeviceKeynoteExportExcel(MeteringDeviceReqVO reqVO, HttpServletResponse response) {
        MeteringDeviceRegionRespVO result = this.meteringDeviceKeynoteAll(reqVO);
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        ExcelWriter excelWriter = null;
        if (result.getList().size() > 0) {
            try {
                if (DateTypeEnum.DAY.equals(countType)) {
                    List<MeteringDeviceExcelVO> list = MeteringConvert.INSTANCE.convertList06(result.getList());
                    // 正式response.getOutputStream()
                    // 测试先写到本地
                    excelWriter = EasyExcel.write(response.getOutputStream(), MeteringDeviceExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                    WriteSheet sheet = EasyExcel.writerSheet(0, "重点设备抄表").build();
                    excelWriter.write(list, sheet);
                } else if (DateTypeEnum.HOUR.equals(countType)) {
                    List<MeteringDeviceTimeExcelVO> list = MeteringConvert.INSTANCE.convertList08(result.getList());
                    // 正式response.getOutputStream()
                    // 测试先写到本地
                    excelWriter = EasyExcel.write(response.getOutputStream(), MeteringDeviceTimeExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                    WriteSheet sheet = EasyExcel.writerSheet(0, "重点设备抄表").build();
                    excelWriter.write(list, sheet);

                }

                // 测试发送到本地文件
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                excelWriter.finish();
            }
        }
    }

    @Override
    public void meteringDeviceTechnologyExportExcel(MeteringDeviceReqVO reqVO, HttpServletResponse response) {
        MeteringDeviceRegionRespVO result = this.meteringDeviceTechnologyAll(reqVO);
        DateTypeEnum countType = DateTypeEnum.of("DATE", reqVO.getDateType());
        ExcelWriter excelWriter = null;
        if (result.getList().size() > 0) {
            try {
                if (DateTypeEnum.DAY.equals(countType)) {
                    List<MeteringTechnologyExcelVO> list = MeteringConvert.INSTANCE.convertListTechnology(result.getList());
                    // 正式response.getOutputStream()
                    // 测试先写到本地
                    excelWriter = EasyExcel.write(response.getOutputStream(), MeteringTechnologyExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                    WriteSheet sheet = EasyExcel.writerSheet(0, "重点工艺抄表").build();
                    excelWriter.write(list, sheet);
                } else if (DateTypeEnum.HOUR.equals(countType)) {
                    List<MeteringTechnologyTimeExcelVO> list = MeteringConvert.INSTANCE.convertListTechnologyTime(result.getList());
                    // 正式response.getOutputStream()
                    // 测试先写到本地
                    excelWriter = EasyExcel.write(response.getOutputStream(), MeteringTechnologyTimeExcelVO.class).registerWriteHandler(this.getHorizontalCellStyleStrategy((short) 12)).build();
                    WriteSheet sheet = EasyExcel.writerSheet(0, "重点工艺抄表").build();
                    excelWriter.write(list, sheet);

                }

                // 测试发送到本地文件
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                excelWriter.finish();
            }
        }
    }

    @Override
    public void checkWaterMeteringData(MeteringDO entity) {
        MeteringDO lastRecord = (MeteringDO) this.redisUtil.get(DataTypeConstants.NYXT_DB_DATA + entity.getDeviceCode());
        if (ObjectUtil.isNull(lastRecord)) {
            LambdaQueryWrapper<MeteringDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, MeteringDO::getDeviceCode, entity.getDeviceCode())
                    .orderByAsc(MeteringDO::getCollectionTime)
                    .last("limit 1");
            lastRecord = meteringMapper.selectOne(lqw);
            if (ObjectUtil.isNull(lastRecord)) {
                lastRecord = new MeteringDO();
                lastRecord.setTotal(BigDecimal.ZERO);
                lastRecord.setLastTotal(BigDecimal.ZERO);
                lastRecord.setValue(entity.getTotal());
                lastRecord.setCollectionTime(entity.getCollectionTime());
                lastRecord.setLastCollectionTime(entity.getCollectionTime());
            }
        }
        BigDecimal entityTotal = entity.getTotal();
        BigDecimal lastRecordTotal = lastRecord.getTotal();
        entity.setValue(entityTotal.subtract(lastRecordTotal));
        entity.setLastTotal(lastRecordTotal);
        entity.setLastCollectionTime(lastRecord.getCollectionTime());
    }

    @Override
    public PageResult<MeteringHistoryRespVO> getEnergyMeteringHistoryPage(MeteringHistoryReqVO reqVO) {
        if (StrUtil.isBlank(reqVO.getDeviceCode())) {
            throw ServiceExceptionUtil.exception("deviceCode 不能为空");
        }
        EnergyTypeEnum meterTypeEnum = EnergyTypeEnum.ofType(reqVO.getEnergyType());
        if (ObjectUtil.isNull(meterTypeEnum)) {
            throw ServiceExceptionUtil.exception("energyType 不能为空");
        }
        DeviceRespDTO deviceRespDTO = deviceApi.getByDeviceCode(
                DeviceQueryRespDTO.of().setDeviceCode(reqVO.getDeviceCode())).getCheckedData();
        if (ObjectUtil.isNull(deviceRespDTO) || StrUtil.isBlank(deviceRespDTO.getProductId())) {
            log.error("[getEnergyMeteringHistory] 当前设备不存在");
            throw ServiceExceptionUtil.exception("当前设备不存在");
        }
        String indexName;
        LambdaEsQueryWrapper<ElectricMeterDocument> queryWrapper = EsWrappers.lambdaQuery(ElectricMeterDocument.class)
                .eq(ElectricMeterDocument::getDeviceCode, deviceRespDTO.getDeviceCode())
                .between(ElectricMeterDocument::getCollectionTime,
                        format(reqVO.getStartTime(), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND),
                        format(reqVO.getEndTime(), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND))
                .orderByAsc(ElectricMeterDocument::getCollectionTime);
        switch (meterTypeEnum) {
            case electric -> {
                // 电
                indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get(deviceRespDTO.getProductId());
                // 检查索引是否存在
                Boolean isExists = electricMeterMapper.existsIndex(indexName);
                if (!isExists) {
                    return PageResult.empty();
                }
                queryWrapper.indexName(indexName)
                        .match(ElectricMeterDocument::getType, EnergyTypeEnum.electric.getId());
                EsPageInfo<ElectricMeterDocument> electricMeterDocumentEsPageInfo
                        = electricMeterMapper.pageQuery(queryWrapper, reqVO.getPageNum(), reqVO.getPageSize());
                List<MeteringHistoryRespVO> resultData = electricMeterDocumentEsPageInfo.getList()
                        .stream()
                        .map(doc -> BeanUtil.copyProperties(doc, MeteringHistoryRespVO.class))
                        .toList();
                return new PageResult<>(resultData, electricMeterDocumentEsPageInfo.getTotal());
            }
            case water -> {
                // 水
                indexName = WaterMeterMapper.getAndFormatIndexNameAlias.get(deviceRespDTO.getProductId());
                // 检查索引是否存在
                Boolean isExists = waterMeterMapper.existsIndex(indexName);
                if (!isExists) {
                    return PageResult.empty();
                }
                queryWrapper.indexName(indexName)
                        .match(ElectricMeterDocument::getType, EnergyTypeEnum.water.getId());
                EsPageInfo<ElectricMeterDocument> electricMeterDocumentEsPageInfo
                        = waterMeterMapper.pageQuery(queryWrapper, reqVO.getPageNum(), reqVO.getPageSize());
                List<MeteringHistoryRespVO> resultData = electricMeterDocumentEsPageInfo.getList()
                        .stream()
                        .map(doc -> BeanUtil.copyProperties(doc, MeteringHistoryRespVO.class))
                        .toList();
                return new PageResult<>(resultData, electricMeterDocumentEsPageInfo.getTotal());
            }
            case gas -> {
                //  气
                indexName = GasMeterMapper.getAndFormatIndexNameAlias.get(deviceRespDTO.getProductId());
                // 检查索引是否存在
                Boolean isExists = gasMeterMapper.existsIndex(indexName);
                if (!isExists) {
                    return PageResult.empty();
                }
                queryWrapper.indexName(indexName)
                        .match(ElectricMeterDocument::getType, EnergyTypeEnum.gas.getId());
                EsPageInfo<ElectricMeterDocument> electricMeterDocumentEsPageInfo
                        = gasMeterMapper.pageQuery(queryWrapper, reqVO.getPageNum(), reqVO.getPageSize());
                List<MeteringHistoryRespVO> resultData = electricMeterDocumentEsPageInfo.getList()
                        .stream()
                        .map(doc -> BeanUtil.copyProperties(doc, MeteringHistoryRespVO.class))
                        .toList();
                return new PageResult<>(resultData, electricMeterDocumentEsPageInfo.getTotal());
            }
            default -> {
                throw exception("未知 energyType");
            }
        }
    }

    public List<SpaceRespDTO> flattenLists(List<SpaceRespDTO> treeList) {
        List<SpaceRespDTO> flatList = new ArrayList<>();
        for (SpaceRespDTO node : treeList) {
            flatList.add(node);
            if (node.getChildren() != null) {
                flatList.addAll(flattenLists(node.getChildren()));
            }
        }
        return flatList;
    }

    public List data() {
        List<String> list = new ArrayList<>();
        list.add(DateTypeEnum.DAY.getValue());
        list.add(DateTypeEnum.WEEK.getValue());
        list.add(DateTypeEnum.MONTH.getValue());
        list.add(DateTypeEnum.YEAR.getValue());
        return list;
    }

    /**
     * 单元格样式策略
     */
    public HorizontalCellStyleStrategy getHorizontalCellStyleStrategy(Short fontHeightInPoints) {
        // 内容的策略
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        // 设置边框
        contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
        contentWriteCellStyle.setBorderTop(BorderStyle.NONE);

        // 配置字体
        WriteFont contentWriteFont = new WriteFont();
        // 字体
        contentWriteFont.setFontName("宋体");
        // 字体大小
        contentWriteFont.setFontHeightInPoints(fontHeightInPoints);
        // 设置加粗
        contentWriteFont.setBold(false);
        contentWriteCellStyle.setWriteFont(contentWriteFont);

        // 【水平居中需要使用以下两行】
        // 设置文字左右居中
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        // 设置文字上下居中
        contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 设置 自动换行
        contentWriteCellStyle.setWrapped(true);

        // 样式策略
        return new HorizontalCellStyleStrategy(null, contentWriteCellStyle);
    }

    public BigDecimal convent(String id, LocalDateTime startTime, LocalDateTime endTime) {
        Set<String> list = new HashSet<>();
        // 查询全部关联的设备
        List<ProductDeviceRelationDO> productDeviceRelationDOList = productDeviceRelationService.getBaseMapper()
                .selectList(
                        Wrappers.<ProductDeviceRelationDO>lambdaQuery().in(ProductDeviceRelationDO::getProductId, id)
                );
        list.addAll(productDeviceRelationDOList.stream()
                .map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet()));
        BigDecimal allValue = BigDecimal.ZERO;
        if (list != null && list.size() > 0) {
            CommonResult<DeviceRespDTO> device = deviceApi.getDevice(list.toArray()[0].toString());
            if (ObjectUtil.isNotEmpty(device.getData())) {
                String indexName = ElectricMeterMapper.getAndFormatIndexNameAlias.get(device.getData().getProductId());
                LambdaEsQueryWrapper<ElectricMeterDocument> allValueQueryWrapper = new LambdaEsQueryWrapper<>();
                // 获取设备电表id
                allValueQueryWrapper.indexName(indexName);
                allValueQueryWrapper.in(ElectricMeterDocument::getDeviceId, list);
                allValueQueryWrapper.between(ElectricMeterDocument::getTimestamp,
                                getTimestamp(startTime),
                                getTimestamp(endTime))
                        .sum(FieldUtils.val(ElectricMeterDocument::getValue));
                SearchResponse searchResponseValue = electricMeterMapper.search(allValueQueryWrapper);
                allValue = BigDecimal.valueOf(((ParsedSum) searchResponseValue.getAggregations().get("valueSum")).getValue());
            }
        }
        return allValue;
    }

    private Map<String, Object> extractMeterReading(Object properties) throws Exception {
        try {
            // 解析第一层属性
            Map<?, ?> outerMap = JSONUtil.toBean(JSONUtil.toJsonStr(properties), Map.class);
            Object wpValue = outerMap.get("WP");

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("value", new BigDecimal(0));

            if (ObjectUtil.isNull(wpValue)) {
                log.error("物模型缺少WP属性");
                return resultMap;
            }

            // 解析嵌套的value结构
            Map<?, ?> innerMap = JSONUtil.toBean(wpValue.toString(), Map.class);
            Object realValue = innerMap.get("value");
            Object timeStamp = innerMap.get("timestamp");

            resultMap.put("timeStamp", timeStamp);

            if (ObjectUtil.isNull(realValue)) {
                log.error("WP属性中缺少value字段");
                return resultMap;
            }

            BigDecimal value = new BigDecimal(realValue.toString())
                    .setScale(2, RoundingMode.HALF_UP);
            resultMap.put("value", value);
            resultMap.put("timeStamp", timeStamp);
            return resultMap;

        } catch (JSONException e) {
            throw new Exception("JSON解析失败: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new Exception("数值格式错误: " + e.getMessage());
        }
    }
}

