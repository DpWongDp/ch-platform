package com.sn.platform.module.assets.service.device;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.enums.DataTypeConstants;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.framework.es.mapper.PropertyDocumentMapper;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.dto.DeviceCategoryDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceOfflineStatusDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatusBimDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisStatisticRespVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.RunningStateCacheVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmFaultTypeRespVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointRunCountRespVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryRespVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceExportReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceRespVO;
import com.sn.platform.module.assets.convert.device.DeviceBatchConvert;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.deviceruntime.DeviceRunTimeMapper;
import com.sn.platform.module.assets.dal.mysql.devicespacerelation.DeviceSpaceRelationMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductCategoryMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import com.sn.platform.module.assets.dal.redis.RedisKeyConstants;
import com.sn.platform.module.assets.enums.device.DeviceAlarmEnum;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.sn.platform.module.assets.enums.deviceruntime.DeviceRunTimeTypeEnum;
import com.sn.platform.module.assets.enums.product.ItsOwnEnum;
import com.sn.platform.module.assets.enums.productanalysis.DataConstants;
import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
import com.sn.platform.module.assets.service.product.ProductCategoryService;
import com.sn.platform.module.assets.service.product.ProductService;
import com.sn.platform.module.assets.service.space.SpaceService;
import com.sn.platform.module.assets.util.CustomSpaceCache;
import com.sn.platform.module.assets.util.UniversityPlatformUtils;
import com.sn.platform.module.assets.util.qrcode.QRcodeImageFont;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.dto.DeviceElectricityReqDTO;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.EventAlarmChildTypeRespDTO;
import com.sn.platform.module.security.api.security.dto.EventAlarmPointCountDTO;
import com.sn.platform.module.security.api.security.dto.SecurityDeviceAlarmDTO;
import com.sn.platform.module.security.enums.security.CommonMapEnum;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.dromara.easyes.common.constants.BaseEsConstants;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.aggregations.bucket.terms.TermsAggregationBuilder;
import org.elasticsearch.search.aggregations.metrics.TopHits;
import org.elasticsearch.search.aggregations.metrics.TopHitsAggregationBuilder;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.fetch.subphase.FetchSourceContext;
import org.elasticsearch.search.sort.FieldSortBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.*;

/**
 * 设备信息 Service 实现类
 *
 * @author lidongming
 */
@Service
@Validated
@Slf4j
public class DeviceServiceImpl implements DeviceService {

    @Value("classpath:PingFangSCRegular.ttf")
    org.springframework.core.io.Resource resourceFile_PingFangSCRegular;
    @Value("classpath:QR.png")
    org.springframework.core.io.Resource QR;

    @Resource
    @Lazy
    private DeviceMapper deviceMapper;
    @Resource
    @Lazy // 解决循环依赖
    private ProductService productService;
    @Resource
    private DeviceSpaceRelationMapper deviceSpaceRelationMapper;
    @Resource
    private ProductCategoryMapper productCategoryMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private FileApi fileApi;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private ProductCategoryService productCategoryService;
    @Resource
    private DeviceModelHisService modelHisService;
    @Resource
    private MeteringApi meteringApi;
    @Resource
    private SpaceMapper spaceMapper;
    @Resource
    private SecurityApi securityApi;
    @Resource
    private DeviceRunTimeMapper deviceRunTimeMapper;
    @Resource
    private PropertyDocumentMapper propertyDocumentMapper;
    @Resource
    @Lazy
    private SpaceService spaceService;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private TenantApi tenantApi;
    @Resource
    private UniversityPlatformUtils universityPlatformUtils;

    @Resource
    private CustomSpaceCache customSpaceCache;

    private final static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final static String ONLINE = "online";

    private final static String T = "T";

    private final static String H = "H";

    private final static String WSD = "WSD";

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDevice(DeviceCreateReqVO createReqVO) throws Exception {
        // 插入
        DeviceDO device = DeviceConvert.INSTANCE.convert(createReqVO);
        List<DeviceDO> deviceDOList = deviceMapper.selectList(DeviceDO::getDeviceCode, device.getDeviceCode());
        if (!deviceDOList.isEmpty()) {
            throw exception(EQUIPMENT_NUMBER_ALREADY_EXISTS);
        }
        // 更新产品物模型信息
        this.setProductProps(device);
        deviceMapper.insert(device);
        DeviceSpaceRelationDO spaceRelationDO = new DeviceSpaceRelationDO();
        if (StringUtils.isNotBlank(createReqVO.getSpaceId())) {
            spaceRelationDO.setDeviceId(String.valueOf(device.getId()));
            spaceRelationDO.setSpaceId(createReqVO.getSpaceId());
            deviceSpaceRelationMapper.insert(spaceRelationDO);
        }
        validateDeviceRepeat(device);
        updateQrCode(device.getId());
        // 更新设备数量缓存
        customSpaceCache.deviceCountChange(device.getSpaceId(), device.getProductId(), 1);
        // 返回
        return Long.valueOf(device.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String updateDevice(DeviceUpdateReqVO updateReqVO) throws Exception {
        // 校验存在
        DeviceDO deviceDO = validateDeviceExists(updateReqVO.getId());
        redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
        // 更新
        DeviceDO updateObj = DeviceConvert.INSTANCE.convert(updateReqVO);
        if (updateObj.getId() != null && StringUtils.isNotBlank(updateReqVO.getSpaceId())) {
            deviceSpaceRelationMapper.delete(new LambdaQueryWrapper<DeviceSpaceRelationDO>().eq(DeviceSpaceRelationDO::getDeviceId, updateObj.getId().toString()));
            DeviceSpaceRelationDO spaceRelationDO = new DeviceSpaceRelationDO();
            spaceRelationDO.setDeviceId(String.valueOf(updateObj.getId()));
            spaceRelationDO.setSpaceId(updateReqVO.getSpaceId());
            deviceSpaceRelationMapper.insert(spaceRelationDO);
        }
        // 更新产品物模型信息
        this.setProductProps(updateObj);
        deviceMapper.updateById(updateObj);
        DeviceDO deviceDO1 = validateDeviceRepeat(updateObj);
        // 更新空间设备数量
        if (!Objects.equals(deviceDO1.getProductId(), deviceDO.getProductId())) {
            customSpaceCache.updateDeviceCountByProductId(deviceDO1.getProductId());
            customSpaceCache.updateDeviceCountByProductId(deviceDO.getProductId());
        } else if (!Objects.equals(deviceDO1.getSpaceId(), deviceDO.getSpaceId())) {
            customSpaceCache.deviceCountChange(deviceDO.getSpaceId(), deviceDO.getProductId(), -1);
            customSpaceCache.deviceCountChange(deviceDO1.getSpaceId(), deviceDO1.getProductId(), 1);
        }
        updateQrCode(updateObj.getId());
        return String.valueOf(updateObj.getId());
    }



    @Override
    public void updateDevice(DeviceDO deviceDO) {
        // 校验存在
        DeviceDO deviceDO1 = validateDeviceExists(deviceDO.getId());
        redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
        deviceMapper.updateById(deviceDO);
        // 更新空间设备数量
        if (!Objects.equals(deviceDO1.getProductId(), deviceDO.getProductId())) {
            customSpaceCache.updateDeviceCountByProductId(deviceDO1.getProductId());
            customSpaceCache.updateDeviceCountByProductId(deviceDO.getProductId());
        } else if (!Objects.equals(deviceDO1.getSpaceId(), deviceDO.getSpaceId())) {
            customSpaceCache.deviceCountChange(deviceDO.getSpaceId(), deviceDO.getProductId(), -1);
            customSpaceCache.deviceCountChange(deviceDO1.getSpaceId(), deviceDO1.getProductId(), 1);
        }
    }

    @Override
    public void updateDeviceOlineOffline(DeviceDO deviceDO) {
        // 校验存在
        if (ObjectUtil.isNotNull(deviceDO)){
            String key = RedisKeyConstants.DEVICE_CODE_STATUS + deviceDO.getDeviceCode();
            String deviceStatus = redisUtil.getStr(key);
            boolean isChange = ObjectUtil.isNotNull(deviceDO.getState()) && !deviceDO.getState().equals(deviceStatus);
            if (isChange){
                deviceMapper.updateById(deviceDO);
                redisUtil.set(key, deviceDO.getState(), 3600);
                log.info("设备编号为: {} ， 第三方标识为:{} 的设备在离线状态更新成功，新状态为：{}",
                        deviceDO.getDeviceCode(),
                        deviceDO.getThirdId(),
                        deviceDO.getState());
            }else {
                log.info("设备编号为: {} ， 第三方标识为:{} 的设备在离线状态没有变化，无需更新",deviceDO.getDeviceCode(),deviceDO.getThirdId());

            }
        }


    }

    @Override
    public void deleteDevice(String id) {
        // 校验存在
        DeviceDO deviceDO = validateDeviceExists(id);
        redisUtil.del(RedisKeyConstants.DEVICE_INFO + ":" + deviceDO.getThirdId());
        // 删除
        deviceMapper.deleteById(id);
        customSpaceCache.deviceCountChange(deviceDO.getSpaceId(), deviceDO.getProductId(), -1);
    }

    private DeviceDO validateDeviceExists(String id) {
        DeviceDO deviceDO = deviceMapper.selectById(id);
        if (deviceDO == null) {
            log.error("[设备信息 ServiceImpl] 设备信息不存在，id：{}", id);
            throw exception(DEVICE_NOT_EXISTS);
        }
        return deviceDO;
    }

    @Override
    public void deleteBatchDevice(Set<String> ids) {
        ids.forEach(this::deleteDevice);
    }

    private void setProductProps(DeviceDO device) {
        ProductDO product = this.productService.getProductById(device.getProductId());
        if (StringUtils.isBlank(product.getMetadata())) {
            throw exception(DEVICE_PRODUCT_BLANK);
        }
        device.setPhotoUrl(product.getPhotoUrl());
        device.setDeviceType(product.getDeviceType());
        device.setDeriveMetadata(product.getMetadata());
        device.setProductName(product.getProductName());
    }

    @Override
    public DeviceDO getDeviceById(String id) {
        return deviceMapper.selectById(id);
    }

    @Override
    public DeviceDO getDeviceByCode(String deviceCode) {
        QueryWrapper<DeviceDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("device_code", deviceCode);  // 使用设备编码查询
        return deviceMapper.selectOne(queryWrapper); // 查询单个记录
    }

    @Override
    public List<DeviceDO> getDeviceList(Collection<String> ids) {
        if (CollUtil.isEmpty(ids)){
            return new ArrayList<>();
        }
        return deviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceDO> getDevicePage(DevicePageReqVO pageReqVO) {
        return deviceMapper.selectPage(pageReqVO);
    }


    @Override
    public PageResult<DeviceRespVO> getDeviceWithCategoryPage(DevicePageReqVO pageReqVO) {
        return deviceMapper.selectWithCategoryPageSql(pageReqVO);
    }

    @Override
    @MultiTenant
    public PageResult<DeviceRespVO> getDeviceListBatch(DevicePageReqVO pageReqVO) {
        // TODO: 没有传入产品code的时候为什么会查出这个设备 1854042494623571970
        if (ObjectUtil.isNotEmpty(pageReqVO.getTenantId())) {
            // 传租户id，说明是集团/运营公司侧根据租户筛选该租户及其子租户的信息
            // 设置租户信息
            TenantContextHolder.setTenantId(pageReqVO.getTenantId());
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setMultiple(true);
            List<Long> tenantIdList = tenantApi.getTenantAndChildrenIdList(TenantContextHolder.getTenantId()).getCheckedData();
            if (CollUtil.isNotEmpty(tenantIdList)) {
                TenantContextHolder.setTenantIdList(tenantIdList);
            }
        }
        DeviceBatchPageReqVO reqVO = DeviceConvert.INSTANCE.convert(pageReqVO);
        if (StrUtil.isNotBlank(pageReqVO.getSpaceId())) {
            // 传空间id，说明是区域页签
            List<String> spaceIdList = new ArrayList<>();
            spaceIdList.add(pageReqVO.getSpaceId());
            List<SpaceDO> spaceList = spaceService.getSpaceList(pageReqVO.getSpaceId());
            if (CollUtil.isNotEmpty(spaceList)) {
                spaceList.forEach(spaceDO -> spaceIdList.add(String.valueOf(spaceDO.getId())));
            }
            reqVO.setSpaceIdList(spaceIdList);
        }
        if (StrUtil.isNotBlank(pageReqVO.getProductId())) {
            // 传产品id，说明是产品页签
            reqVO.setProductId(pageReqVO.getProductId());
        }
        reqVO.setPageNo(pageReqVO.getPageNo());
        reqVO.setPageSize(pageReqVO.getPageSize());
        reqVO.setCategoryCode(pageReqVO.getCategoryCode());
        reqVO.setSpaceName(pageReqVO.getSpaceName());
        if (StrUtil.isNotBlank(pageReqVO.getState()) && StrUtil.equals(pageReqVO.getState(), "alarm")) {
            // 告警设备
            reqVO.setState(null);
            List<String> deviceIds = deviceMapper.getDeviceIdsByCategoryCode(List.of(reqVO.getCategoryCode()));
            // 所有告警设备
            CommonResult<List<String>> listCommonResult = securityApi.listAlarmDeviceId(deviceIds);
            List<String> alarmDeviceIds = listCommonResult.getData();
            if (CollUtil.isEmpty(alarmDeviceIds)) {
                return PageResult.empty();
            }
            Optional.of(alarmDeviceIds)
                    .filter(CollUtil::isNotEmpty)
                    .ifPresent(reqVO::setDeviceIdList);
        }
        PageResult<DeviceBatchPageVO> deviceDOPageResult = deviceMapper.selectBatchPage(reqVO);
        return DeviceBatchConvert.INSTANCE.convertPage(deviceDOPageResult);
    }

    @Override
    public List<DeviceDO> getDeviceList(DeviceExportReqVO exportReqVO) {
        return deviceMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceDO> getDeviceList(String id, String productCategory, String productIds) {
        return deviceMapper.getDeviceListBySpaceAndProduct(id, productCategory, productIds);
    }

    @Override
    public List<DeviceDO> getDeviceListBySpace(Long spaceId) {
        return deviceMapper.getDeviceListBySpace(spaceId);
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public int insertBatch(List<DeviceDO> devices) {
        deviceMapper.insertBatch(devices);
        int count = 0;
        for (DeviceDO device : devices) {
            DeviceSpaceRelationDO spaceRelationDO = new DeviceSpaceRelationDO();
            if (StringUtils.isNotBlank(device.getSpaceId())) {
                spaceRelationDO.setDeviceId(String.valueOf(device.getId()));
                spaceRelationDO.setSpaceId(device.getSpaceId());
                deviceSpaceRelationMapper.insert(spaceRelationDO);
                customSpaceCache.deviceCountChange(device.getSpaceId(), device.getProductId(), 1);
            }
            count++;
        }
        return count;
    }

    /**
     * 根据传入属性进行更新解析
     *
     * @param value
     * @param param
     * @param prd
     * @author ZHH
     */
    private void updateParam(AtomicReference<String> value, Map<String, Object> param, PropertyTemplateParamVO prd) {
        if ((param.get(CommonMapEnum.ATTR.getCode()) != null && prd.getPropertyCode().equals(param.get(CommonMapEnum.ATTR.getCode())))) {
            String temp = param.get(CommonMapEnum.VALUE.getCode()).toString();
            prd.setDefaultValue(param.get(CommonMapEnum.VALUE.getCode()).toString());
            for (String on : ONLINE.split(",")) {
                if (param.get(CommonMapEnum.ATTR.getCode()).toString().equalsIgnoreCase(on)) {
                    if (temp.equals("true") || temp.equals("在线") || temp.equals("1")) {
                        value.set(DeviceStatusEnum.ONLINE.getValue());
                    } else {
                        value.set(DeviceStatusEnum.OFFLINE.getValue());
                    }
                }
            }
            explainEnum(param, prd, prd);
        }
    }

    private void explainEnum(Map<String, Object> param, PropertyTemplateParamVO device, PropertyTemplateParamVO prd) {
        if (StringUtils.isNotBlank(device.getDefaultValue())) {
            prd.setDefaultValue(device.getDefaultValue());
            prd.setModuleValue(device.getDefaultValue());
            if (StringUtils.isNotBlank(prd.getSpecs())) {
                Map<String, String> spe = JSON.parseObject(prd.getSpecs(), new TypeReference<HashMap<String, String>>() {
                });
                if (!Objects.isNull(spe)) {
                    String explain = spe.get(prd.getDefaultValue());
                    if (StringUtils.isNotBlank(explain)) {
                        prd.setModuleValue(explain);
                    }
                }
            } else {
                if (param != null) {
                    prd.setModuleValue(param.get(CommonMapEnum.VALUE.getCode()).toString());
                }
            }
        }
    }

    /**
     * 复制设备属性
     *
     * @param dev
     * @param property
     * @author ZHH
     */
    private void copyDeviceParam(PropertyTemplateParamVO dev, List<PropertyTemplateParamVO> property) {
        List<PropertyTemplateParamVO> propertyTemplateParamVOS = property.stream().filter(de -> (StringUtils.isNotBlank(de.getPropertyName()) && dev.getPropertyName().equals(de.getPropertyName())) || (StringUtils.isNotBlank(de.getPropertyCode()) && dev.getPropertyCode().equals(de.getPropertyCode()))).collect(Collectors.toList());
        if (ObjectUtils.isEmpty(propertyTemplateParamVOS)) {
            // 自有属性
            if (ItsOwnEnum.YES.getItsOwn().equals(dev.getItsOwn())) {
                dev.setModuleValue(dev.getDefaultValue());
                if (StringUtils.isNotBlank(dev.getSpecs())) {
                    Map<String, String> spe = JSON.parseObject(dev.getSpecs(), new TypeReference<HashMap<String, String>>() {
                    });
                    if (!Objects.isNull(spe)) {
                        String value = spe.get(dev.getDefaultValue());
                        if (StringUtils.isNotBlank(value)) {
                            dev.setModuleValue(value);
                        }
                    }
                }
                property.add(dev);
            }
        }
    }

    /**
     * 复制产品属性
     *
     * @param prd
     * @param finalDevice
     * @author ZHH
     */
    private void copyProductParam(PropertyTemplateParamVO prd, List<PropertyTemplateParamVO> finalDevice) {
        // 根据产品模型，复制设备现有属性
        List<PropertyTemplateParamVO> deviceParams = finalDevice.stream().filter(de -> (StringUtils.isNotBlank(de.getPropertyName()) && prd.getPropertyName().equals(de.getPropertyName())) || (StringUtils.isNotBlank(de.getPropertyCode()) && prd.getPropertyCode().equals(de.getPropertyCode()))).collect(Collectors.toList());
        if (deviceParams.size() > 0) {
            // 解析枚举
            explainEnum(null, deviceParams.get(0), prd);
        }
    }

    @Override
    public DeviceProductCategoryRespVO analysisSecuritySituation(DeviceRunOverviewVO vo) {
        return deviceMapper.analysisSecuritySituation(vo);
    }

    @Override
    public IPage<DeviceDO> selectPageBySpace(IPage<DeviceDO> page, SpaceDevicePageReqDTO deviceReqDTO) {
        return deviceMapper.selectPageBySpace(page, deviceReqDTO);
    }

    @Override
    public List<DeviceDO> selectListBySpace(SpaceDevicePageReqDTO spaceDevicePageReqDTO) {
        return deviceMapper.selectListBySpace(spaceDevicePageReqDTO);
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void updateBatch(List<DeviceDO> devices) {
        deviceMapper.updateBatch(devices);
    }

    @Override
    public List<DeviceCarbonRespVO> getDeviceListOnRate(DeviceExportReqVO exportReqVO) {
        List<DeviceDO> deviceDOList = deviceMapper.selectList(exportReqVO);
        List<DeviceCarbonRespVO> respVOS = DeviceConvert.INSTANCE.convertCarbonList(deviceDOList);
        if (respVOS.size() > 0) {
            respVOS.forEach(deviceDO -> {
                //todo 稼动率计算
//                deviceDO.setTurnoverRate(new BigDecimal(modelHisService.deviceRunStatistics(deviceDO.getDeviceCode()).get(DeviceConstants.TURNOVER_RATE).toString()));
            });
        }
        return respVOS;
    }

    @Override
    public PageResult<DeviceCarbonRespVO> getDevicePageOnRate(DevicePageReqVO pageVO) {
        PageResult<DeviceDO> deviceDOPageResult = deviceMapper.selectPage(pageVO);
        PageResult<DeviceCarbonRespVO> result = DeviceConvert.INSTANCE.convertCarbonPage(deviceDOPageResult);
        if (result.getList().size() > 0) {
            result.getList().forEach(deviceDO -> {
                // todo 稼动率计算
                //                deviceDO.setTurnoverRate(new BigDecimal(modelHisService.deviceRunStatistics(deviceDO.getDeviceCode()).get(DeviceConstants.TURNOVER_RATE).toString()));
            });
        }
        return result;
    }

    @Override
    public EventAlarmPointRunCountRespVO pointRoomDeviceRunStatistics(DeviceRunOverviewVO vo) {
        DeviceProductCategoryRespVO deviceProductCategoryRespVO = analysisSecuritySituation(vo);
        EventAlarmPointRunCountRespVO result = new EventAlarmPointRunCountRespVO();
        if (ObjectUtil.isNotEmpty(deviceProductCategoryRespVO)) {
            BeanUtils.copyProperties(deviceProductCategoryRespVO, result);
        }
        return result;
    }

    @Override
    public List<DeviceProductCountRespVO> getProductDeviceCount(String categoryCode) {
        List<DeviceProductCountRespVO> respVOS = new ArrayList<>();
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectOne(Wrappers.<ProductCategoryDO>lambdaQuery()
                .eq(ProductCategoryDO::getCategoryCode, categoryCode));
        if (ObjectUtils.isNotEmpty(productCategoryDO)) {
            List<ProductCategoryDO> list = productCategoryMapper.selectList(Wrappers.<ProductCategoryDO>lambdaQuery()
                    .eq(ProductCategoryDO::getParentId, productCategoryDO.getId()));
            int total = 0;
            int online = 0;
            for (ProductCategoryDO p : list) {
                DeviceProductCountRespVO productCountRespVO = new DeviceProductCountRespVO();
                List<DeviceDO> doList = productCategoryService.getProductDeviceByCategoryCodeList(p.getCategoryCode());
                long onlineCount = doList.stream().map(DeviceDO::getState).filter(DeviceStatusEnum.ONLINE.getValue()::equals).count();
                total += doList.size();
                online += onlineCount;
                productCountRespVO.setCategoryName(p.getCategoryName());
                productCountRespVO.setName(p.getCategoryCode());
                productCountRespVO.setValue(doList.size());
                productCountRespVO.setOnline((int) onlineCount);
                respVOS.add(productCountRespVO);
            }
            DeviceProductCountRespVO productCountTotalRespVO = new DeviceProductCountRespVO();
            productCountTotalRespVO.setCategoryName(productCategoryDO.getCategoryName());
            productCountTotalRespVO.setName(categoryCode);
            productCountTotalRespVO.setValue(total);
            productCountTotalRespVO.setOnline(online);
            respVOS.add(productCountTotalRespVO);

        }
        return respVOS;
    }

    @Override
    public PageResult<DeviceDO> getDevicePageOnCategoryCode(DevicePageReqVO pageVO) {
        IPage<DeviceDO> page = new Page<>();
        page.setPages(pageVO.getPageNo());
        page.setSize(pageVO.getPageSize());
        int startPage = pageVO.getPageNo() * pageVO.getPageSize() - pageVO.getPageSize();
        // 根据传入的产品分类code和分页去查询底下的设备
        List<DeviceDO> deviceDOList = productCategoryService.getProductDeviceByCategoryCodeList(pageVO.getCategoryCode());
        PageResult<DeviceDO> pageResult = new PageResult<>();
        pageResult.setTotal(Long.valueOf(deviceDOList.size()));
        pageResult.setList(deviceDOList.stream().skip(startPage).limit(pageVO.getPageSize()).collect(Collectors.toList()));
        return pageResult;
    }

    @Override
    public PageResult<DeviceFaultAnalysisRespVO> getProductDeviceFaultAnalysis(DevicePageReqVO pageVO) {
        PageResult<DeviceDO> pageResult = this.getDevicePageOnCategoryCode(pageVO);
        PageResult<DeviceFaultAnalysisRespVO> pageResults = new PageResult<>();
        List<DeviceFaultAnalysisRespVO> deviceFaultList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        if (pageResult.getList().size() > 0) {
            for (DeviceDO de : pageResult.getList()) {
                SecurityDeviceAlarmDTO securityFaultAlarmDTO = new SecurityDeviceAlarmDTO();
                securityFaultAlarmDTO.setDeviceCode(de.getDeviceCode());
                securityFaultAlarmDTO.setStartTime(startTime);
                securityFaultAlarmDTO.setEndTime(endTime);
                securityFaultAlarmDTO.setDeParentType(DeviceAlarmEnum.ALARM_FAULT.getStatus().toString());
                CommonResult<Long> longFaultResult = securityApi.countAlarmByTimeAndDeviceCode(securityFaultAlarmDTO);
                DeviceFaultAnalysisRespVO deviceFaultAnalysisRespVO = new DeviceFaultAnalysisRespVO();
                deviceFaultAnalysisRespVO.setDeviceName(de.getDeviceName());
                deviceFaultAnalysisRespVO.setFaultTotal(longFaultResult.getData());
                SecurityDeviceAlarmDTO securityDeviceAlarmDTO = new SecurityDeviceAlarmDTO();
                securityDeviceAlarmDTO.setDeviceCode(de.getDeviceCode());
                securityDeviceAlarmDTO.setStartTime(startTime);
                securityDeviceAlarmDTO.setEndTime(endTime);
                securityDeviceAlarmDTO.setDeParentType(DeviceAlarmEnum.ALARM_AUTO_TRIGGER.getStatus().toString());
                CommonResult<Long> longCommonResult = securityApi.countAlarmByTimeAndDeviceCode(securityDeviceAlarmDTO);
                deviceFaultAnalysisRespVO.setAlarmTotal(longCommonResult.getData());
                deviceFaultList.add(deviceFaultAnalysisRespVO);
            }
        }
        pageResults.setList(deviceFaultList);
        pageResults.setTotal(pageResult.getTotal());

        return pageResults;
    }

    @Override
    public ProductDeviceAlarmAnalysisRespVO getProductDeviceAlarmAnalysis(String categoryCode) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        LocalDateTime yesterStartTime = startTime.minusDays(1);
        LocalDateTime yesterEndTime = endTime.minusDays(1);
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectByCategoryCode(categoryCode);
        List<ProductCategoryDO> childDO = productCategoryMapper.selectAllChildCategoryCodeByParentId(Long.valueOf(productCategoryDO.getId()));
        List<Long> collect = new ArrayList<>();
        if (childDO != null && childDO.size() > 0) {
            childDO.stream().forEach(e -> {
                List<Long> collectChild = productMapper.selectListByProductCategoryId(Long.valueOf(e.getId()));
                collect.addAll(collectChild);
            });

        } else {
            List<Long> collectChild = productMapper.selectListByProductCategoryId(Long.valueOf(productCategoryDO.getId()));
            collect.addAll(collectChild);
        }
        SecurityDeviceAlarmDTO dto = new SecurityDeviceAlarmDTO();
        dto.setStartTime(startTime);
        dto.setEndTime(endTime);
        dto.setDeviceProductList(collect);
        dto.setDeParentType(DeviceAlarmEnum.ALARM_AUTO_TRIGGER.getStatus().toString());
        Long alarmTotal = securityApi.countAlarmByTimeAndDeviceCode(dto).getData();
        SecurityDeviceAlarmDTO yesterDto = new SecurityDeviceAlarmDTO();
        yesterDto.setStartTime(yesterStartTime);
        yesterDto.setEndTime(yesterEndTime);
        yesterDto.setDeviceProductList(collect);
        yesterDto.setDeParentType(DeviceAlarmEnum.ALARM_AUTO_TRIGGER.getStatus().toString());
        Long yesterAlarmTotal = securityApi.countAlarmByTimeAndDeviceCode(yesterDto).getData();
        ProductDeviceAlarmAnalysisRespVO respVO = new ProductDeviceAlarmAnalysisRespVO();
        respVO.setAlarmTotal(alarmTotal);
        respVO.setYesterAlarmTotal(yesterAlarmTotal);
        respVO.setAlarmCompared((yesterAlarmTotal != 0 ? (new BigDecimal(alarmTotal).subtract(new BigDecimal(yesterAlarmTotal)).divide(new BigDecimal(yesterAlarmTotal), 4, BigDecimal.ROUND_HALF_UP)).multiply(new BigDecimal(100)) : BigDecimal.ZERO));
        SecurityDeviceAlarmDTO faultDto = new SecurityDeviceAlarmDTO();
        faultDto.setStartTime(startTime);
        faultDto.setEndTime(endTime);
        faultDto.setDeviceProductList(collect);
        faultDto.setDeParentType(DeviceAlarmEnum.ALARM_FAULT.getStatus().toString());
        Long faultTotal = securityApi.countAlarmByTimeAndDeviceCode(faultDto).getData();
        SecurityDeviceAlarmDTO yesterFaultDto = new SecurityDeviceAlarmDTO();
        yesterFaultDto.setStartTime(yesterStartTime);
        yesterFaultDto.setEndTime(yesterEndTime);
        yesterFaultDto.setDeviceProductList(collect);
        yesterFaultDto.setDeParentType(DeviceAlarmEnum.ALARM_FAULT.getStatus().toString());
        Long yesterFaultTotal = securityApi.countAlarmByTimeAndDeviceCode(yesterFaultDto).getData();
        respVO.setFaultTotal(faultTotal);
        respVO.setFaultCompared((yesterFaultTotal != 0 ? (new BigDecimal(faultTotal).subtract(new BigDecimal(yesterFaultTotal)).divide(new BigDecimal(yesterFaultTotal), 4, BigDecimal.ROUND_HALF_UP)).multiply(new BigDecimal(100)) : BigDecimal.ZERO));
        respVO.setYesterFaultTotal(yesterFaultTotal);
        return respVO;
    }

    @Override
    public List<EventAlarmFaultTypeRespVO> getProductDeviceAlarmFaultType(Integer type, String categoryCode) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        List<EventAlarmFaultTypeRespVO> list = new ArrayList<>();
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectByCategoryCode(categoryCode);
        List<ProductCategoryDO> childDO = productCategoryMapper.selectAllChildCategoryCodeByParentId(Long.valueOf(productCategoryDO.getId()));
        SecurityDeviceAlarmDTO securityDTO = new SecurityDeviceAlarmDTO();
        securityDTO.setStartTime(startTime);
        securityDTO.setEndTime(endTime);
        securityDTO.setDeParentType(type.toString());
        List<Long> collect = new ArrayList<>();
        if (childDO != null && childDO.size() > 0) {
            childDO.stream().forEach(e -> {
                List<Long> collectChild = productMapper.selectListByProductCategoryId(Long.valueOf(e.getId()));
                collect.addAll(collectChild);
            });

        } else {
            List<Long> collectChild = productMapper.selectListByProductCategoryId(Long.valueOf(productCategoryDO.getId()));
            collect.addAll(collectChild);
        }
        securityDTO.setDeviceProductList(collect);
        List<EventAlarmChildTypeRespDTO> data = securityApi.countMapByChildType(securityDTO).getData();
        if (data != null && data.size() > 0) {
            data.stream().forEach(e -> {
                EventAlarmFaultTypeRespVO respVO = new EventAlarmFaultTypeRespVO();
                respVO.setTotal(e.getValue());
                respVO.setAlarmTypeName(e.getName());
                list.add(respVO);
            });
        }
        return list;
    }

    @Override
    public ProductDeviceRunRespVO getProductDeviceRunOverview(String categoryCode) {
        ProductDeviceRunRespVO vo = new ProductDeviceRunRespVO();
        // 今日开始时间
        Date startTime = DateUtil.beginOfDay(new Date());
        // 今日结束时间
        Date endTime = DateUtil.endOfDay(new Date());
        // 昨日开始时间
        Date yesterdayStartTime = DateUtil.offsetDay(startTime, -1);
        // 昨日结束时间
        Date yesterdayEndTime = DateUtil.offsetDay(endTime, -1);
        // 根据产品查询底下所有的设备
        List<DeviceDO> deviceDOList = productCategoryService.getProductDeviceByCategoryCodeList(categoryCode);
        // 先查询今日所有设备的运行状态信息
        List<DeviceRunTimeDO> todayDeviceRunTimeList = countRunStateList(deviceDOList.stream().map(DeviceDO::getDeviceCode)
                .collect(Collectors.toSet()), startTime, endTime);

        // 临时数据存储
        List<Integer> tempCount = new ArrayList<>();

        BigDecimal todayRunDate = BigDecimal.ZERO;
        BigDecimal todayWorkDate = BigDecimal.ZERO;
        BigDecimal todayUtilizationRateDate = BigDecimal.ZERO;
        if (null != todayDeviceRunTimeList && todayDeviceRunTimeList.size() > 0) {
            // 今日平均运行时长
            Map<String, List<DeviceRunTimeDO>> groupOnlineList = todayDeviceRunTimeList.stream()
                    .filter(e -> DeviceRunTimeTypeEnum.online.name().equals(e.getType()))
                    .collect(Collectors.groupingBy(DeviceRunTimeDO::getDeviceCode));
            for (Map.Entry<String, List<DeviceRunTimeDO>> map : groupOnlineList.entrySet()) {
                tempCount.add(map.getValue().size());
            }
            todayRunDate = BigDecimal.valueOf(tempCount.stream().mapToInt(i -> i).average().orElse(0));

            // 今日平均工作时长
            tempCount.clear();
            Map<String, List<DeviceRunTimeDO>> groupRunningList = todayDeviceRunTimeList.stream()
                    .filter(e -> DeviceRunTimeTypeEnum.running.name().equals(e.getType()))
                    .collect(Collectors.groupingBy(DeviceRunTimeDO::getDeviceCode));
            for (Map.Entry<String, List<DeviceRunTimeDO>> map : groupRunningList.entrySet()) {
                tempCount.add(map.getValue().size());
            }
            todayWorkDate = BigDecimal.valueOf(tempCount.stream().mapToInt(i -> i).average().orElse(0));

            // 今日平均稼动率
            todayUtilizationRateDate = todayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                    : todayWorkDate.divide(todayRunDate, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }

        // 先查询昨日所有设备的运行状态信息
        List<DeviceRunTimeDO> yesterdayDeviceRunTimeList = countRunStateList(deviceDOList.stream().map(DeviceDO::getDeviceCode)
                .collect(Collectors.toSet()), yesterdayStartTime, yesterdayEndTime);

        BigDecimal yesterdayRunDate = BigDecimal.ZERO;
        BigDecimal yesterdayWorkDate = BigDecimal.ZERO;
        BigDecimal yesterdayUtilizationRateDate = BigDecimal.ZERO;
        if (null != yesterdayDeviceRunTimeList && yesterdayDeviceRunTimeList.size() > 0) {
            // 昨日平均运行时长
            tempCount.clear();
            Map<String, List<DeviceRunTimeDO>> groupOnlineList = yesterdayDeviceRunTimeList.stream()
                    .filter(e -> DeviceRunTimeTypeEnum.online.name().equals(e.getType()))
                    .collect(Collectors.groupingBy(DeviceRunTimeDO::getDeviceCode));
            for (Map.Entry<String, List<DeviceRunTimeDO>> map : groupOnlineList.entrySet()) {
                tempCount.add(map.getValue().size());
            }
            yesterdayRunDate = BigDecimal.valueOf(tempCount.stream().mapToInt(i -> i).average().orElse(0));

            // 昨日平均工作时长
            tempCount.clear();
            Map<String, List<DeviceRunTimeDO>> groupRunningList = yesterdayDeviceRunTimeList.stream()
                    .filter(e -> DeviceRunTimeTypeEnum.running.name().equals(e.getType()))
                    .collect(Collectors.groupingBy(DeviceRunTimeDO::getDeviceCode));
            for (Map.Entry<String, List<DeviceRunTimeDO>> map : groupRunningList.entrySet()) {
                tempCount.add(map.getValue().size());
            }
            yesterdayWorkDate = BigDecimal.valueOf(tempCount.stream().mapToInt(i -> i).average().orElse(0));

            // 昨日平均稼动率
            yesterdayUtilizationRateDate = yesterdayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                    : yesterdayWorkDate.divide(yesterdayRunDate, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }

        vo.setOnlineDate(todayRunDate.setScale(0, RoundingMode.HALF_UP));
        vo.setOnlineCompare(yesterdayRunDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayRunDate.subtract(yesterdayRunDate)).divide(yesterdayRunDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        vo.setWorkDate(todayWorkDate.setScale(0, RoundingMode.HALF_UP));
        vo.setWorkCompare(yesterdayWorkDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayWorkDate.subtract(yesterdayWorkDate)).divide(yesterdayWorkDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        vo.setUtilizationRateDate(todayUtilizationRateDate.setScale(2, RoundingMode.HALF_UP));
        vo.setUtilizationRateCompare(yesterdayUtilizationRateDate.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((todayUtilizationRateDate.subtract(yesterdayUtilizationRateDate)).divide(yesterdayUtilizationRateDate, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        return vo;
    }

    /**
     * 获取所有设备的运行时长
     *
     * @param deviceCode 设备编号
     * @param stateTime  开始时间
     * @param endTime    结束时间
     */
    @SuppressWarnings("ALL")
    private List<DeviceRunTimeDO> countRunStateList(Set<String> deviceCode, Date stateTime, Date endTime) {
        return deviceRunTimeMapper.selectList(new LambdaQueryWrapper<DeviceRunTimeDO>()
                .in(DeviceRunTimeDO::getDeviceCode, deviceCode)
                .between(DeviceRunTimeDO::getRunTime, stateTime, endTime)
                .groupBy(DeviceRunTimeDO::getDeviceCode, DeviceRunTimeDO::getYear, DeviceRunTimeDO::getMonth,
                        DeviceRunTimeDO::getDay, DeviceRunTimeDO::getHour, DeviceRunTimeDO::getMinute));
    }

    @Override
    public DeviceOperationMonitoringnRespVO getProductDeviceOperationMonitoringn(DevicePageReqVO pageVO) {
        Map map = new HashMap();
        List<MonitoringnRespVO> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        PageResult<DeviceDO> pageResult = this.getDevicePageOnCategoryCode(pageVO);
        DeviceOperationMonitoringnRespVO deviceRespVO = new DeviceOperationMonitoringnRespVO();
        if (pageResult.getList().size() > 0) {
            for (DeviceDO de : pageResult.getList()) {
                MonitoringnRespVO monitoringnRespVO = new MonitoringnRespVO();
                Map<String, Object> objectMap = new HashMap<>();
                DeviceModelHisStatisticRespVO modelMap = modelHisService.deviceRunStatistics(de.getDeviceCode());
                monitoringnRespVO.setDeviceName(de.getDeviceName());
                monitoringnRespVO.setDeviceCode(de.getDeviceCode());
                monitoringnRespVO.setUtilizationRateDate(String.valueOf(modelMap.getUtilizationRateDate().setScale(2, RoundingMode.HALF_UP)));
                monitoringnRespVO.setFailureRateDate(String.valueOf(modelMap.getFailureRateDate().setScale(2, RoundingMode.HALF_UP)));
                DeviceElectricityReqDTO deviceElectricityReqDTO = new DeviceElectricityReqDTO();
                deviceElectricityReqDTO.setProductOrDeviceId(Integer.valueOf(de.getId().toString()));
                deviceElectricityReqDTO.setType(1);
                deviceElectricityReqDTO.setStartTime(startTime);
                deviceElectricityReqDTO.setEndTime(endTime);
                monitoringnRespVO.setElectricityConsumption(meteringApi.getDeviceElectricity(deviceElectricityReqDTO).getData());

                list.add(monitoringnRespVO);
            }
        }
        deviceRespVO.setList(list);
        deviceRespVO.setTotal(pageResult.getTotal());
        return deviceRespVO;
    }

    @Override
    public List<DeviceOperationPastMonthRespVO> getProductDeviceOperationPastMonth(String categoryCode) {
        List<DeviceOperationPastMonthRespVO> list = new ArrayList<>();
        DateTypeEnum countType = DateTypeEnum.of("DATE", "month");
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<Map<String, String>> countTimeList = null;
        Date currentDate = new Date();
        // 近一个月(近30天)
        int capacity = 30;
        countTimeList = new ArrayList<>(capacity);
        DateOrderUtils.generateDimensionList(DateUtil.offsetDay(currentDate, 1 - DataTypeConstants.BEFORE_ONE_MONTH_BY_DAY),
                countTimeList, DateField.HOUR_OF_DAY, countType, 24);
        // 通过分类查询到id
        DeviceElectricityReqDTO deviceElectricityReqDTO = new DeviceElectricityReqDTO();
        if (!DataConstants.PRODUCTION_EQUIPMENT.equals(categoryCode)) {
            ProductCategoryDO productCategoryDO = productCategoryMapper.selectByCategoryCode(categoryCode);
            deviceElectricityReqDTO.setProductOrDeviceId(Integer.valueOf(productCategoryDO.getId().toString()));
        }

        // 获取统计数据
        for (Map<String, String> map : countTimeList) {
            Map<String, Object> reMap = new HashMap<>();
            String start = map.get(DataTypeConstants.KEY_START_TIME);
            String end = map.get(DataTypeConstants.KEY_END_TIME);


            deviceElectricityReqDTO.setType(1);
            deviceElectricityReqDTO.setStartTime(LocalDateTime.parse(start, dateTimeFormatter));
            deviceElectricityReqDTO.setEndTime(LocalDateTime.parse(end, dateTimeFormatter));
            DeviceOperationPastMonthRespVO deviceRespVO = new DeviceOperationPastMonthRespVO();
            deviceRespVO.setElectricityConsumption(meteringApi.getDeviceElectricity(deviceElectricityReqDTO).getData());
            deviceRespVO.setDateTime(start.substring(0, 10));
            list.add(deviceRespVO);
        }
        return list;
    }

    @Override
    public List<DeviceProductCountRespVO> getEquipmentRunOverview(String categoryCode) {
        List<DeviceProductCountRespVO> mapList = new ArrayList<>();
        // 根据传入的产品分类code和分页去查询底下的设备
        List<DeviceDO> deviceDOList = productCategoryService.getProductDeviceByCategoryCodeList(categoryCode);
        // 获取设备的物模型(匹配统计在线,运行,故障,离线)
        DeviceProductCountRespVO vo = new DeviceProductCountRespVO();
        // 运行状态
        Integer runCount = this.conventData(deviceDOList);
        vo.setName("运行");
        vo.setValue(runCount);
        mapList.add(vo);

        vo = new DeviceProductCountRespVO();
        vo.setName("在线");
        long onlineCount = deviceDOList.stream().filter(f -> DeviceRunTimeTypeEnum.online.name().equals(f.getState())).count();
        vo.setValue((int) (onlineCount - runCount));
        mapList.add(vo);

        vo = new DeviceProductCountRespVO();
        long faultCount = deviceDOList.stream().filter(f -> DeviceRunTimeTypeEnum.fault.name().equals(f.getState())).count();
        vo.setName("故障");
        vo.setValue((int) faultCount);
        mapList.add(vo);

        vo = new DeviceProductCountRespVO();
        vo.setName("离线");
        long offlineCount = deviceDOList.stream().filter(f -> DeviceRunTimeTypeEnum.offline.name().equals(f.getState())).count();
        vo.setValue((int) offlineCount);
        mapList.add(vo);

        return mapList;
    }

    @Override
    public List<EquipmentOperationMonitoringnRespVO> getEquipmentOperationMonitoringn(String categoryCode) {
        List<EquipmentOperationMonitoringnRespVO> mapList = new ArrayList<>();
        LambdaQueryWrapper<ProductCategoryDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, ProductCategoryDO::getCategoryCode, categoryCode);
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectOne(lqw);
        Long total = 0L;
        if (ObjectUtils.isNotEmpty(productCategoryDO)) {
            LambdaQueryWrapper<ProductCategoryDO> product = Wrappers.lambdaQuery();
            product.eq(true, ProductCategoryDO::getParentId, productCategoryDO.getId());
            List<ProductCategoryDO> list = productCategoryMapper.selectList(product);
            if (list.size() > 0) {
                for (ProductCategoryDO p : list) {
                    EquipmentOperationMonitoringnRespVO respVO = new EquipmentOperationMonitoringnRespVO();
                    respVO.setProductName(p.getCategoryName());
                    respVO.setProductCode(p.getCategoryCode());
                    ProductDeviceRunRespVO map = this.getProductDeviceRunOverview(p.getCategoryCode());
                    respVO.setValue(map.getUtilizationRateDate() != null ? map.getUtilizationRateDate() : BigDecimal.ZERO);
                    mapList.add(respVO);
                }
            }
        }
        return mapList;
    }

    @Override
    public List<EquipmentOperationMonitoringnRespVO> getEquipmentAlarmFaultAnalysis(Integer type, String categoryCode) {
        List<EquipmentOperationMonitoringnRespVO> mapList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        LambdaQueryWrapper<ProductCategoryDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, ProductCategoryDO::getCategoryCode, categoryCode);
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectOne(lqw);
        Long total = 0L;
        if (ObjectUtils.isNotEmpty(productCategoryDO)) {
            LambdaQueryWrapper<ProductCategoryDO> product = Wrappers.lambdaQuery();
            product.eq(true, ProductCategoryDO::getParentId, productCategoryDO.getId());
            List<ProductCategoryDO> list = productCategoryMapper.selectList(product);
            for (ProductCategoryDO categoryDO : list) {
                EquipmentOperationMonitoringnRespVO respVO = new EquipmentOperationMonitoringnRespVO();
                respVO.setProductCode(categoryDO.getCategoryCode());
                respVO.setProductName(categoryDO.getCategoryName());
                List<Long> collect = productMapper.selectListByProductCategoryId(Long.valueOf(categoryDO.getId()));
                SecurityDeviceAlarmDTO dto = new SecurityDeviceAlarmDTO();
                dto.setStartTime(startTime);
                dto.setEndTime(endTime);
                dto.setDeviceProductList(collect);
                dto.setDeParentType(type.toString());
                respVO.setTotal(securityApi.countAlarmByTimeAndDeviceCode(dto).getData());
                mapList.add(respVO);
            }

        }
        return mapList;
    }

    @Override
    public PageResult<DevicePointRoomRespVO> pointRoomPage(SpacePageReqVO spacePageReqVO) {
        PageResult<DevicePointRoomRespVO> pageResults = new PageResult<>();
        LambdaQueryWrapper<SpaceDO> lqs = Wrappers.lambdaQuery();
        lqs.eq(true, SpaceDO::getSpaceCode, spacePageReqVO.getSpaceCode());
        SpaceDO spaceDO = spaceMapper.selectOne(lqs);
        Long total = 0L;
        List<DevicePointRoomRespVO> pointList = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(spaceDO)) {
            spacePageReqVO.setSpaceName(spacePageReqVO.getSpaceName());
            spacePageReqVO.setParentId(spaceDO.getId());
            spacePageReqVO.setSpaceCode(null);
            PageResult<SpaceDO> pageResult = spaceMapper.selectPage(spacePageReqVO);
            List<SpaceDO> list = pageResult.getList();
            total = pageResult.getTotal();
            LocalDateTime now = LocalDateTime.now();
            if (list.size() > 0) {
                for (SpaceDO s : list) {
                    DevicePointRoomRespVO respVO = new DevicePointRoomRespVO();
                    respVO.setSpaceName(s.getSpaceName());
                    respVO.setSpaceId(s.getId());
                    SecurityDeviceAlarmDTO securityDeviceAlarmDTO = new SecurityDeviceAlarmDTO();
                    securityDeviceAlarmDTO.setDeviceSpaceId(s.getId());
                    securityDeviceAlarmDTO.setStartTime(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN));
                    securityDeviceAlarmDTO.setEndTime(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX));
                    EventAlarmPointCountDTO eventDto = securityApi.countroomAlarmStatistics(securityDeviceAlarmDTO).getData();
                    respVO.setTotal(eventDto.getThirtyNum());
                    respVO.setStatus(0);
                    if (eventDto.getThirtyNum() != null && eventDto.getThirtyNum() > 0) {
                        respVO.setStatus(1);
                    }
                    // 获取所在的数据温度湿度
                    SpaceDevicePageReqDTO dto = new SpaceDevicePageReqDTO();
                    dto.setId(s.getId());
                    dto.setProductCategory(WSD);
                    List<DeviceDO> deviceDOList = deviceMapper.selectListBySpace(dto);
                    if (deviceDOList != null && deviceDOList.size() > 0) {
                        TemplateParamVO proMe = JSON.parseObject(JSON.parse(deviceDOList.get(0).getDeriveMetadata()).toString(), TemplateParamVO.class);
                        List<PropertyTemplateParamVO> property = new ArrayList<>(proMe.getProperty());
                        if (property.size() > 0) {
                            for (PropertyTemplateParamVO pr : property) {
                                if (pr.getPropertyCode().equals(T)) {
                                    // 修改物模型为空闲
                                    respVO.setTemperature(pr.getDefaultValue());
                                }
                                if (pr.getPropertyCode().equals(H)) {
                                    // 修改物模型为空闲
                                    respVO.setHumidity(pr.getDefaultValue());
                                }
                            }
                        }
                    }
                    pointList.add(respVO);
                }
            }
        }
        if (StringUtils.isNotEmpty(spacePageReqVO.getStatus())) {
            pointList = pointList.stream().filter(DevicePointRoomRespVO -> DevicePointRoomRespVO.getStatus().toString().contains(spacePageReqVO.getStatus().toString()))
                    .collect(Collectors.toList());
        }
        pageResults.setTotal(total);
        pageResults.setList(pointList);
        return pageResults;
    }

    @Override
    public List<SpaceRespVO> pointRoomList(String spaceCode) {
        LambdaQueryWrapper<SpaceDO> lqs = Wrappers.lambdaQuery();
        lqs.eq(true, SpaceDO::getSpaceCode, spaceCode);
        SpaceDO spaceDO = spaceMapper.selectOne(lqs);
        SpaceExportReqVO spaceExportReqVO = new SpaceExportReqVO();
        spaceExportReqVO.setParentId(spaceDO.getId());
        return SpaceConvert.INSTANCE.convertList(spaceMapper.selectList(spaceExportReqVO));
    }

    @Override
    public ProductDeviceRunBimRespVO getBIMProductDeviceRunOverview(String categoryCode) {
        ProductDeviceRunBimRespVO productDeviceRunRespVO = new ProductDeviceRunBimRespVO();
        // 根据产品查询底下所有的设备
        List<DeviceModelHisStatisticRespVO> mapList = new ArrayList<>();
        List<DeviceDO> deviceDOList = productCategoryService.getProductDeviceByCategoryCodeList(categoryCode);
        // 再根据设备获取全部时间,再除以设备数量
        deviceDOList.stream().forEach(e -> {
            mapList.add(modelHisService.deviceRunStatistics(e.getDeviceCode()));
        });
        if (mapList.size() > 0) {
            IntSummaryStatistics faultDate = mapList.stream().collect(Collectors.summarizingInt(DeviceModelHisStatisticRespVO::getFaultDate));
            DoubleSummaryStatistics failureRateDate = mapList.stream().collect(Collectors.summarizingDouble(e -> e.getFailureRateDate().doubleValue()));
            IntSummaryStatistics workDate = mapList.stream().collect(Collectors.summarizingInt(DeviceModelHisStatisticRespVO::getRunDate));
            DoubleSummaryStatistics utilizationRateDate = mapList.stream().collect(Collectors.summarizingDouble(e -> e.getUtilizationRateDate().doubleValue()));
            productDeviceRunRespVO.setFaultDate(faultDate.getAverage());
            productDeviceRunRespVO.setFailureRateDate(failureRateDate.getAverage());
            productDeviceRunRespVO.setWorkDate(workDate.getAverage());
            productDeviceRunRespVO.setUtilizationRateDate(utilizationRateDate.getAverage());
        }
        return productDeviceRunRespVO;
    }

    @Override
    public List<Map<String, Object>> getBIMCount(String categoryCode) {
        return deviceMapper.getBIMCount(categoryCode);
    }

    public String conventCode(String categoryCode) {
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectByCategoryCode(categoryCode);
        LambdaQueryWrapper<ProductCategoryDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, ProductCategoryDO::getParentId, productCategoryDO.getId());
        List<ProductCategoryDO> productCategoryDOS = productCategoryMapper.selectList(lqw);
        if (productCategoryDOS.size() > 0) {
            for (ProductCategoryDO p : productCategoryDOS) {
                categoryCode += "," + p.getCategoryCode();
            }
        }
        return categoryCode;
    }

    public Map<String, String> mapList() {
        Map<String, String> map = new HashMap<>();
        map.put("ONLINE", "在线");
        map.put("NOONLINE", "离线");
        map.put("RUN_STATUS", "运行");
        map.put("FAULT_STATUS", "故障");
        return map;
    }

    public List<String> dataStatusList() {
        List<String> stringList = new ArrayList<>();
        stringList.add("ONLINE");
        stringList.add("RUN_STATUS");
        stringList.add("FAULT_STATUS");
        stringList.add("NOONLINE");
        return stringList;
    }

    public List<String> dataSpaceList() {
        // bim图表固定区域。然后改进
        List<String> stringList = new ArrayList<>();
        stringList.add("kxc_flood1_10");
        stringList.add("kxc_flood1_9");
        stringList.add("kxc_flood1_38");
        stringList.add("kxc_flood1_31_1");
        return stringList;
    }

    public Integer conventData(List<DeviceDO> deviceDOList) {
        int total = 0;
        if (deviceDOList.size() > 0) {
            for (DeviceDO deviceModelHis : deviceDOList) {
                String cacheVO = (String) redisUtil.get(RedisKeyConstants.RUN_TIME_DEVICE_RUNNING + ":" + deviceModelHis.getDeviceCode());

                if (ObjectUtil.isNotEmpty(cacheVO)) {
                    RunningStateCacheVO vo = JSONUtil.toBean(cacheVO, RunningStateCacheVO.class);
                    if (vo.getAction()) {
                        total++;
                    }
                }
            }
        }
        return total;
    }

    @Override
    public void updateQrCode(String id) throws Exception {
        List<DeviceDO> deviceList = new ArrayList<>();
        if (StrUtil.isNotBlank(id)) {
            DeviceDO device = getDeviceById(id);
            deviceList.add(device);
        } else {
            deviceList = getDeviceList(new DeviceExportReqVO());
        }
        if (CollUtil.isNotEmpty(deviceList)) {
            InputStream pngInStream = QR.getInputStream();
            byte[] bytes = IOUtils.toByteArray(pngInStream);
            for (DeviceDO device : deviceList) {
                if (StrUtil.isBlank(device.getQrcodeUrl())) {
                    log.info("[updateQrCode]当前设备已存在二维码图片:[{}]", device.getId());
                    continue;
                }
                try {
                    fileApi.deleteByName(device.getId() + ".png");
                    BufferedImage imageBuff = QRcodeImageFont.drawString(device, bytes, resourceFile_PingFangSCRegular.getInputStream());
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    ImageIO.write(imageBuff, "png", outputStream);
                    InputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
                    FileCreateReqDTO createReqDTO = new FileCreateReqDTO();
                    createReqDTO.setName(device.getId() + ".png");
                    createReqDTO.setPath(device.getId() + ".png");
                    createReqDTO.setContent(IOUtils.toByteArray(inputStream));
                    FileResultRespVO fileResult = fileApi.createFilesOrigin(createReqDTO).getCheckedData();

                    device.setQrcodeUrl(fileResult.getUrl());
                    deviceMapper.updateById(device);
                } catch (Exception e) {
                    log.error("[updateQrCode]更新设备二维码失败:[{}]", e.getMessage(), e);
                }
            }
        }
    }

    @Override
    public IPage<DeviceDO> selectDeviceListByProductCategoryCode(IPage<DeviceDO> page, DevicePageReqVO pageVO) {
        return deviceMapper.selectDevicePageOnCategoryCode(page, pageVO);
    }

    @Override
    public BaseMapperX<DeviceDO> getBaseMapper() {
        return deviceMapper;
    }

    @Override
    public List<DeviceDO> getDeviceListByCategoryCode(String productCategoryCode) {
        return deviceMapper.selectDeviceListByCategoryCode(productCategoryCode);
    }

    @Override
    public List<DeviceDO> getDeviceListByProductCode(String productCode) {
        return deviceMapper.selectDeviceListByProductCode(productCode);
    }

    @Override
    public List<DeviceMetaVO> getDeviceMetaList(DeviceMetaReqVO deviceMetaReqVO) {
        List<DeviceMetaVO> deviceMetaVOList = new ArrayList<>();
        String deviceId = deviceMetaReqVO.getDeviceId();
        // 没有设备id，不处理
        if (null == deviceId) {
            return deviceMetaVOList;
        }
        List<String> propertyCodeList = deviceMetaReqVO.getProperty();
        DeviceDO device = getDeviceById(deviceId);
        if (ObjectUtil.isEmpty(device) || StrUtil.isEmpty(device.getDeriveMetadata())) {
            log.error("非法设备：{}", deviceId);
            return deviceMetaVOList;
        }
        // 获取设备物模型配置信息
        TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
        if (ObjectUtil.isNull(proMe)) {
            throw exception("设备物模型配置不存在，请补充物模型配置信息！设备Id:[" + deviceId + "]");
        }
        if (CollUtil.isEmpty(propertyCodeList)) {
            // 若未指定物模型属性，则初始化所有物模型
            proMe.getProperty().forEach(
                    property -> propertyCodeList.add(property.getPropertyCode())
            );
        }
        // 无论存不存在都先设置默认值
        propertyCodeList.forEach(
                propertyCode -> {
                    try {
                        PropertyTemplateParamVO propertySingle = proMe.getPropertySingle(propertyCode);
                        DeviceMetaVO deviceMetaVO = new DeviceMetaVO();

                        // 设备相关属性
                        deviceMetaVO.setDeviceId(device.getId());
                        deviceMetaVO.setDeviceCode(device.getDeviceCode());
                        deviceMetaVO.setDeviceName(device.getDeviceName());
                        deviceMetaVO.setThirdId(device.getThirdId());
                        // 物模型相关属性
                        deviceMetaVO.setProperty(propertySingle.getPropertyCode());
                        deviceMetaVO.setValue(propertySingle.getDefaultValue());
                        deviceMetaVO.setStrValue(String.valueOf(
                                proMe.getPropertyValue(propertyCode, propertySingle.getDefaultValue())
                        ));
                        deviceMetaVO.setPropertyName(propertySingle.getPropertyName());
                        deviceMetaVO.setUnit(propertySingle.getUnit());
                        deviceMetaVOList.add(deviceMetaVO);
                    } catch (Exception e) {
                        log.error("查询设备物模型失败！", e);
                        throw exception("设备物模型信息查询失败!失败日志[{}]", e.getMessage());
                    }
                }
        );
        // 2、拼index
        String index = PropertyDocumentMapper.getAndFormatIndexNameSupplier.get(device.getProductId());
        if (StringUtils.isBlank(index) || !propertyDocumentMapper.existsIndex(index)) {
            // 索引不存在则直接返回
            return deviceMetaVOList;
        }
        // 3、根据deviceCode和property查设备物模型信息，返回最新信息
        String deviceIdKey = StrUtil.toUnderlineCase(FieldUtils.val(PropertyDocument::getDeviceId));
        String propertyKey = StrUtil.toUnderlineCase(FieldUtils.val(PropertyDocument::getProperty));
        String timestampKey = StrUtil.toUnderlineCase(FieldUtils.val(PropertyDocument::getTimestamp));
        String valueKey = StrUtil.toUnderlineCase(FieldUtils.val(PropertyDocument::getValue));
        String propertyAggregationName = "properties";
        String latestDeviceAggregationName = "latest_devices";
        // 创建一个查询过滤对象
        LambdaEsQueryWrapper<PropertyDocument> queryWrapper = new LambdaEsQueryWrapper<>();
        queryWrapper.indexName(index)
                .size(1).eq(deviceIdKey, deviceId)
                .in(CollUtil.isNotEmpty(propertyCodeList), propertyKey, propertyCodeList)
                .orderByDesc(timestampKey);
        try {
            // 构建请求参数对象（包括查询条件、过滤条件、聚合条件、排序等）
            SearchSourceBuilder searchSourceBuilder = propertyDocumentMapper.getSearchSourceBuilder(queryWrapper);
            // 构建term聚合
            TermsAggregationBuilder propertiesTermsAggregation = AggregationBuilders.terms(propertyAggregationName)
                    .field(propertyKey + BaseEsConstants.KEYWORD_SUFFIX)
                    .size(1000);
            // 构建top_hits聚合
            TopHitsAggregationBuilder latestDevicesAggregation = AggregationBuilders.topHits(latestDeviceAggregationName)
                    .fetchSource(new FetchSourceContext(true, new String[]{valueKey, timestampKey, deviceIdKey}, null))
                    .sort(new FieldSortBuilder(timestampKey).order(SortOrder.DESC))
                    .size(1);
            // 将top_hits添加到terms聚合中
            propertiesTermsAggregation.subAggregation(latestDevicesAggregation);
            // 将聚合信息设置设置到请求参数对象
            searchSourceBuilder.aggregation(propertiesTermsAggregation);
            // 将聚合设置到查询条件中
            queryWrapper.setSearchSourceBuilder(searchSourceBuilder);
            SearchResponse response = propertyDocumentMapper.search(queryWrapper);
            // 获取聚合结果
            // 获取聚合根
            Map<String, Aggregation> aggregationMap = response.getAggregations().asMap();
            Terms propertiesAggregation = (Terms) aggregationMap.get(propertyAggregationName);
            if (ObjectUtil.isEmpty(propertiesAggregation)) {
                return deviceMetaVOList;
            }
            // 遍历桶
            for (Terms.Bucket bucket : propertiesAggregation.getBuckets()) {
                if (ObjectUtil.isEmpty(bucket)) {
                    continue;
                }
                DeviceMetaVO deviceMetaVO = new DeviceMetaVO();
                String propertyCode = bucket.getKeyAsString();
                TopHits latestDevices = bucket.getAggregations().get(latestDeviceAggregationName);
                String value = null;
                long timestamp = Long.MIN_VALUE;
                if (ObjectUtil.isNotEmpty(latestDevices)) {
                    // 命中排序
                    SearchHits hits = latestDevices.getHits();
                    for (SearchHit hit : hits) {
                        value = ObjectUtil.isNotNull(hit.getSourceAsMap().get(valueKey))
                                ? String.valueOf(hit.getSourceAsMap().get(valueKey))
                                : null;
                        timestamp = (long) hit.getSourceAsMap().get(timestampKey);
                    }
                }
                deviceMetaVO.setDeviceId(deviceId);
                deviceMetaVO.setProperty(propertyCode);
                deviceMetaVO.setTimestamp(timestamp);
                deviceMetaVO.setValue(value);
                // 设置对应的物模型值的中文描述
                deviceMetaVO.setStrValue(String.valueOf(proMe.getPropertyValue(propertyCode, value)));
                // 设置物模型属性中文名
                PropertyTemplateParamVO propertySingle = proMe.getPropertySingle(propertyCode);
                deviceMetaVO.setPropertyName(propertySingle.getPropertyName());
                // 设置物模型单位
                deviceMetaVO.setUnit(propertySingle.getUnit());

                // 有值覆盖，无值返回默认值
                for (DeviceMetaVO mete : deviceMetaVOList) {
                    if (mete.getDeviceId().equals(deviceId) && mete.getProperty().equals(propertyCode)) {
                        BeanUtils.copyProperties(deviceMetaVO, mete);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            log.error("查询设备物模型失败！", e);
            throw exception("设备物模型信息查询失败!失败日志[{}]", e.getMessage());
        }
        return deviceMetaVOList;
    }

    @Override
    public List<DeviceMetaVO> getDeviceMetaListFromRedis(DeviceMetaReqVO deviceMetaReqVO) {
        List<DeviceMetaVO> deviceMetaVOList = new ArrayList<>();
        String deviceId = deviceMetaReqVO.getDeviceId();
        List<String> propertyCodeList = deviceMetaReqVO.getProperty();

        // 1. 获取设备基础信息
        DeviceDO device = getDeviceById(deviceId);
        if (ObjectUtil.isEmpty(device) || StrUtil.isEmpty(device.getDeriveMetadata())) {
            log.error("非法设备：{}", deviceId);
            return deviceMetaVOList;
        }

        // 2. 解析物模型配置
        TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
        if (ObjectUtil.isNull(proMe)) {
            throw exception("设备物模型配置不存在，请补充物模型配置信息！设备Id:[" + deviceId + "]");
        }

        // 3. 处理属性列表
        if (CollUtil.isEmpty(propertyCodeList)) {
            proMe.getProperty().forEach(property -> propertyCodeList.add(property.getPropertyCode()));
        }

        // 4. 构建Redis键
        String redisKey = "device:properties:" + device.getProductId() + ":" + device.getDeviceCode();
        Map<String, String> redisProperties = null;
        try {
            // 5. 批量获取Redis属性数据
            redisProperties = redisUtil.redisTemplate.opsForHash().entries(redisKey);
        } catch (Exception e) {
            log.error("从Redis获取设备[{}]属性数据失败: {}", deviceId, e.getMessage());
        }

        // 6. 构建元数据列表（含Redis覆盖）
        Map<String, String> finalRedisProperties = redisProperties;
        propertyCodeList.forEach(propertyCode -> {
            try {
                PropertyTemplateParamVO propertySingle = proMe.getPropertySingle(propertyCode);
                DeviceMetaVO deviceMetaVO = new DeviceMetaVO();

                // 基础设备信息
                deviceMetaVO.setDeviceId(device.getId());
                deviceMetaVO.setDeviceCode(device.getDeviceCode());
                deviceMetaVO.setDeviceName(device.getDeviceName());
                deviceMetaVO.setThirdId(device.getThirdId());

                // 物模型元数据
                deviceMetaVO.setProperty(propertySingle.getPropertyCode());
                deviceMetaVO.setPropertyName(propertySingle.getPropertyName());
                deviceMetaVO.setUnit(propertySingle.getUnit());

                // 默认值初始化
                Object defaultValue = propertySingle.getDefaultValue();
                String strValue = String.valueOf(proMe.getPropertyValue(propertyCode, defaultValue));

                // 7. 尝试用Redis值覆盖默认值
                if (finalRedisProperties != null && finalRedisProperties.containsKey(propertyCode)) {
                    try {
                        String redisValue = finalRedisProperties.get(propertyCode);
                        Map<String, Object> redisData = JSONUtil.parseObj(redisValue);

                        // 覆盖值
                        Object realValue = redisData.get("value");
                        Long timestamp = Convert.toLong(redisData.get("timestamp"));

                        // 处理数值类型转换
                        strValue = String.valueOf(proMe.getPropertyValue(propertyCode, realValue));

                        // 设置实际值和时间戳
                        /*if (realValue instanceof Boolean){
                            deviceMetaVO.setValue(strValue);
                        } else {
                            deviceMetaVO.setValue((String) realValue);
                        }*/
                        deviceMetaVO.setStrValue(strValue);
                        deviceMetaVO.setTimestamp(timestamp);
                    } catch (Exception e) {
                        log.error("解析Redis属性[{}]数据失败: {}", propertyCode, e.getMessage());
                        // 保留默认值
                        deviceMetaVO.setValue((String) defaultValue);
                        deviceMetaVO.setStrValue(strValue);
                    }
                } else {
                    // 保留默认值
                    deviceMetaVO.setValue((String) defaultValue);
                    deviceMetaVO.setStrValue(strValue);
                }

                deviceMetaVOList.add(deviceMetaVO);
            } catch (Exception e) {
                log.error("处理属性[{}]异常: {}", propertyCode, e.getMessage());
                throw exception("设备物模型信息查询失败!失败日志[{}]", e.getMessage());
            }
        });

        return deviceMetaVOList;
    }
    private DeviceDO validateDeviceRepeat(DeviceDO deviceDO) {
        List<DeviceDO> spaceDOS = deviceMapper.selectList(new LambdaQueryWrapperX<DeviceDO>()
                .eqIfPresent(DeviceDO::getDeviceCode, deviceDO.getDeviceCode()));
        if (!spaceDOS.isEmpty()) {
            Optional<DeviceDO> any = spaceDOS.stream().filter(a -> !a.getId().equals(deviceDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(DEVICE_REPEAT);
            }
        }
        return spaceDOS.get(0);
    }

    @Override
    public PageResult<DeviceRespVO> getRepairDeviceDataPage(RepairDevicePageReqVO reqVO) {
        PageResult<DeviceRespVO> pageResult = new PageResult<>();
        DevicePageReqVO pageReqVO = BeanUtil.copyProperties(reqVO, DevicePageReqVO.class);

        IPage<DeviceRespVO> iPage = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        IPage<DeviceRespVO> pageData = deviceMapper.selectWithCategoryPageSql(iPage, pageReqVO);
        pageResult.setList(pageData.getRecords());
        pageResult.setTotal(pageData.getTotal());
        return pageResult;
    }

    @Override
    @MultiTenant
    public DeviceStatisticsRespVO countDeviceState(DevicePageReqVO pageReqVO) {
        if (ObjectUtil.isNotEmpty(pageReqVO.getTenantId())) {
            // 传租户id，说明是集团/运营公司侧根据租户id筛设备
            TenantContextHolder.setTenantId(pageReqVO.getTenantId());
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setMultiple(true);
            List<Long> tenantIdList = tenantApi.getTenantAndChildrenIdList(TenantContextHolder.getTenantId()).getCheckedData();
            if (CollUtil.isNotEmpty(tenantIdList)) {
                TenantContextHolder.setTenantIdList(tenantIdList);
            }
        }
        DeviceBatchPageReqVO reqVO = DeviceConvert.INSTANCE.convert(pageReqVO);
        if (StrUtil.isNotBlank(pageReqVO.getSpaceId())) {
            // 传空间id，说明是区域页签
            List<String> spaceIdList = new ArrayList<>();
            spaceIdList.add(pageReqVO.getSpaceId());
            List<SpaceDO> spaceList = spaceService.getSpaceList(pageReqVO.getSpaceId());
            if (CollUtil.isNotEmpty(spaceList)) {
                spaceList.forEach(spaceDO -> spaceIdList.add(String.valueOf(spaceDO.getId())));
            }
            reqVO.setSpaceIdList(spaceIdList);
        }
        reqVO.setPageNo(pageReqVO.getPageNo());
        reqVO.setPageSize(pageReqVO.getPageSize());
        reqVO.setCategoryCode(pageReqVO.getCategoryCode());
        //统计设备总数、在线数、离线数
        DeviceStatisticsRespVO respVO = deviceMapper.countDeviceState(reqVO);
        //告警数
        List<String> productIdList = productMapper.selectIdListByCategoryCode(pageReqVO.getCategoryCode());
        List<String> deviceIds = deviceMapper.selectObjs(
                Wrappers.<DeviceDO> lambdaQuery()
                        .select(DeviceDO::getId)
                        // 添加非空判断：仅当 productIdList 非空时，添加 in 条件
                        .in(CollectionUtils.isNotEmpty(productIdList), DeviceDO::getProductId, productIdList)
                        .eq(DeviceDO::getDeleted, 0)
        );
        if (CollUtil.isNotEmpty(deviceIds)) {
            // 1. 查询所有子空间ID，包括自身
            pageReqVO.setSpaceId(StrUtil.isNotBlank(pageReqVO.getSpaceId()) ? pageReqVO.getSpaceId() : "1");
            List<SpaceDO> spaceDOS = spaceMapper.selectRecursiveSpaceById(String.valueOf(pageReqVO.getSpaceId()));
            List<String> allSpaceIds = spaceDOS.stream().map(SpaceDO::getId)
                    .toList();

            // 2. 查询产品类别，获取匹配 categoryCode 的类别 ID
            List<String> matchingCategoryIds = getCategoryIdsByCategoryCode(pageReqVO.getCategoryCode());

            // 3. 查询符合条件的产品
            List<String> matchingProductIds = getProductIdsByCategoryIds(matchingCategoryIds);

            // 4. 查询设备，同时按空间ID和产品ID进行过滤
            List<DeviceDO> devices = getDevicesBySpaceIds(allSpaceIds, matchingProductIds);
            // 使用Set提高contains()的效率
            Set<String> truelyDeviceIdSet = devices.stream()
                    .map(DeviceDO::getId)
                    .collect(Collectors.toSet());

            // 取交集
            List<String> intersectionList = deviceIds.stream()
                    .filter(truelyDeviceIdSet::contains)
                    .collect(Collectors.toList());

            // 如果设备为空，则不需要查询告警数，直接返回零
            Long alarm = intersectionList.isEmpty() ? 0 : securityApi.countAlarmDevice(intersectionList).getCheckedData();
            respVO.setAlarm(alarm);
        }
        return respVO;
    }

    @Override
    @TenantIgnore
    public DeviceUserRespVO getDeviceUser(String thingId) {
        DeviceDO deviceDO = getDeviceByThirdId(thingId);
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("[getDeviceUser]当前第三方标识(thirdId)未录入:[{}]", thingId);
            return null;
        }
        TenantContextHolder.setTenantId(deviceDO.getTenantId());
        AdminUserRespDTO userInfo = adminUserApi.getProcessUser().getCheckedData();
        DeviceUserRespVO vo = new DeviceUserRespVO();
        vo.setProductId(deviceDO.getProductId());
        vo.setProductName(deviceDO.getProductName());
        vo.setDeviceId(deviceDO.getId());
        vo.setDeviceCode(deviceDO.getDeviceCode());
        vo.setDeviceName(deviceDO.getDeviceName());
        vo.setSpaceId(deviceDO.getSpaceId());
        vo.setSpaceName(deviceDO.getSpaceName());
        vo.setUserId(String.valueOf(userInfo.getId()));
        vo.setNickname(userInfo.getNickname());
        vo.setTenantId(String.valueOf(deviceDO.getTenantId()));
        return vo;
    }

    @Override
    public PageResult<DeviceRespVO> getDeviceByTenantPage(DevicePageReqVO reqVO) {
        // 设置租户信息
        TenantContextHolder.setTenantId(reqVO.getTenantId());
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setMultiple(true);
        List<Long> tenantIdList = tenantApi.getTenantAndChildrenIdList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isNotEmpty(tenantIdList)) {
            TenantContextHolder.setTenantIdList(tenantIdList);
        }
        // 分页查询
        PageResult<DeviceDO> deviceDOPageResult = deviceMapper.selectPage(reqVO);
        return DeviceConvert.INSTANCE.convertPage(deviceDOPageResult);
    }

    @Override
    public ProductCategoryRespVO getProductCategory(String deviceId) {
        if (ObjectUtil.isNull(deviceId)) {
            return null;
        }
        // 过期时间 3分钟
        final Long expiredTime = 3 * 60 * 1000L;
        String redisKey = "productCategory:" + deviceId;
        String productCategoryCache = redisUtil.getStr(redisKey);
        ProductCategoryDO productCategoryDO;
        if (StrUtil.isNotBlank(productCategoryCache)) {
            productCategoryDO = JSONUtil.toBean(productCategoryCache, ProductCategoryDO.class);
        } else {
            productCategoryDO = productCategoryMapper.getProductCategoryByDeviceId(deviceId);
            if (ObjectUtil.isNotNull(productCategoryDO)) {
                redisUtil.setCacheObject(redisKey, JSONUtil.toJsonStr(productCategoryDO), expiredTime, TimeUnit.MILLISECONDS);
            } else {
                return null;
            }
        }
        return BeanUtil.copyProperties(productCategoryDO, ProductCategoryRespVO.class);
    }

    @Override
    public String getVideoUrlByDeviceCode(String thirdId) {
        // 1. 调用外部接口获取数据
        Map<String, Object> resultMap = universityPlatformUtils.invokedFunction(
                "getPreviewURL", thirdId, Map.of("streamType", "1", "protocol", "flv"), Map.class);

        // 2. 如果返回的结果为空，记录日志并返回 null
        if (ObjectUtil.isNull(resultMap)) {
            log.warn("当前通道获取不到视频流: [{}]", thirdId);
            return null;
        }

        // 3. 解析 JSON 数据
        JSONObject jsonObject = new JSONObject(resultMap);
        JSONArray resultJsonArray = jsonObject.getJSONArray("result");

        // 4. 校验 resultJsonArray 是否为空或不存在，避免后续代码出错
        if (ObjectUtil.isNull(resultJsonArray) || resultJsonArray.isEmpty()) {
            log.warn("result 为空或没有数据: [{}]", thirdId);
            return null;
        }

        // 5. 获取第一个元素，并确认类型
        Object firstElement = resultJsonArray.get(0);
        // 判断 firstElement 是否是 String 类型，如果是 String 类型，则需要将其转为 JSONObject
        if (firstElement instanceof String jsonString) {
            try {
                JSONObject json = JSONObject.parseObject(jsonString);
                JSONObject payload = json.getJSONObject("payload");
                // 6. 提取 videoUrl，若为空则返回 null
                String videoUrl = payload != null ? payload.getString("videoUrl") : null;
                if (StringUtils.isBlank(videoUrl)) {
                    log.warn("当前通道获取不到视频流: [{}]", thirdId);
                    return null;
                }
                // 7. 返回视频 URL
                return videoUrl;
            } catch (Exception e) {
                log.error("解析视频流数据失败: [{}]", e.getMessage());
                return null;
            }
        } else {
            log.warn("result 数组的第一个元素不是 String 类型，无法解析: [{}]", thirdId);
            return null;
        }
    }

    @Override
    public DeviceDO getDeviceByThirdId(String thirdId) {
        String key = RedisKeyConstants.DEVICE_INFO + ":" + thirdId;
        DeviceDO deviceDO = JSONUtil.toBean(redisUtil.getStr(key), DeviceDO.class);
        if (ObjectUtil.isNotNull(deviceDO) && StrUtil.isNotBlank(deviceDO.getId())) {
            return deviceDO;
        }
        DeviceDO result = deviceMapper.selectOne(
                Wrappers.<DeviceDO>lambdaQuery()
                        .eq(DeviceDO::getThirdId, thirdId)
                        .eq(DeviceDO::getDeleted, 0)
        );
        if (ObjectUtil.isNull(result)) {
            redisUtil.del(key);
            log.warn("[getDeviceByThirdId] 当前第三方标识未录入系统:[{}]", thirdId);
            return null;
        }
        // 添加随机值，防止批量过期
        int solt = RandomUtil.randomInt(10, 100);
        redisUtil.set(key, JSONUtil.toJsonStr(result), 60 * 3 + solt);
        return result;
    }

    public static void main(String[] args) {
        String json = null;
        DeviceDO bean = JSONUtil.toBean(json, DeviceDO.class);
        System.out.println(bean);
        System.out.println(ObjectUtil.isNotNull(bean) && StrUtil.isNotBlank(bean.getId()));
    }

    /**
     * 根据空间ID和类别代码返回符合条件的设备集合，并统计设备状态（在线、离线、故障）。
     *
     * @param spaceId 设备所属的空间ID
     * @param categoryCode 产品类别的类别代码
     * @return 返回设备状态统计和设备信息的DTO对象
     */
    @Override
    public DeviceStatusBimDTO getDevicesBySpaceIdAndCategoryCode(Long spaceId, String categoryCode) {
        // 1. 查询所有子空间ID，包括自身
        List<SpaceDO> spaceDOS = spaceMapper.selectRecursiveSpaceById(String.valueOf(spaceId));
        List<String> allSpaceIds = spaceDOS.stream().map(SpaceDO::getId)
                .toList();

        // 2. 查询产品类别，获取匹配 categoryCode 的类别 ID
        List<String> matchingCategoryIds = getCategoryIdsByCategoryCode(categoryCode);

        // 3. 查询符合条件的产品
        List<String> matchingProductIds = getProductIdsByCategoryIds(matchingCategoryIds);

        // 4. 查询设备，同时按空间ID和产品ID进行过滤
        List<DeviceDO> devices = getDevicesBySpaceIds(allSpaceIds, matchingProductIds);

        List<String> deviceIdList = devices.stream().map(DeviceDO::getId).toList();
        List<String> alarmDeviceIdList = securityApi.listAlarmDeviceId(deviceIdList).getCheckedData();

        // 5. 统计设备状态
        long onlineCount = devices.stream().filter(device -> "online".equals(device.getState())).count();
        long offlineCount = devices.stream().filter(device -> "offline".equals(device.getState())).count();
        long alarmCount = alarmDeviceIdList.size();

        // 6. 将设备集合转换为 DeviceRespDTO 列表
        List<DeviceRespDTO> deviceRespDTOList = devices.stream()
                .map(this::convertToDeviceRespDTO)
                .collect(Collectors.toList());

        // 7. 遍历设备，将告警设备的状态修改为"alarm"
        for (DeviceRespDTO respDTO : deviceRespDTOList) {
            if (alarmDeviceIdList.contains(respDTO.getId())) {
                respDTO.setAlarmState("alarm");
            }
        }

        // 8. 返回 DTO
        DeviceStatusBimDTO deviceStatusBimDTO = new DeviceStatusBimDTO();
        deviceStatusBimDTO.setDevices(deviceRespDTOList);
        deviceStatusBimDTO.setOnlineCount(onlineCount);
        deviceStatusBimDTO.setOfflineCount(offlineCount);
        deviceStatusBimDTO.setFaultCount(alarmCount);
        return deviceStatusBimDTO;
    }

    @Override
    public PageResult<DeviceOfflineStatusDTO> getOfflineDevicePage(String categoryCode, Integer pageNum, Integer pageSize) {
        // 查询设备，同时按空间ID和产品ID进行过滤
        IPage<DeviceDO> page = new Page<>();
        page.setSize(pageSize);
        page.setCurrent(pageNum);
        IPage<DeviceOfflineStatusDTO> deviceOfflineStatusDTOS = deviceMapper.selectOfflineByCategoryCode(page, categoryCode, TenantContextHolder.getTenantId());
        PageResult<DeviceOfflineStatusDTO> resultPage = new PageResult<>();
        resultPage.setList(deviceOfflineStatusDTOS.getRecords());
        resultPage.setTotal(deviceOfflineStatusDTOS.getTotal());
        return resultPage;
    }

    @Override
    public void updateDeviceStateByDeviceCode(List<String> deviceCodeList, List<String> state) {
        deviceMapper.updateStateByDeviceCode(deviceCodeList, state);
    }

    @Override
    public DeviceRespVO getDeviceVo(String id) {
        DeviceDO deviceDO = deviceMapper.selectById(id);
        ProductCategoryDO productCategoryDO = productMapper.getCategoryById(deviceDO.getProductId());
        DeviceRespVO deviceRespVO = DeviceConvert.INSTANCE.convert(deviceDO);
        if (ObjectUtil.isNotNull(productCategoryDO)) {
            deviceRespVO.setCategoryName(productCategoryDO.getCategoryName());
            deviceRespVO.setCategoryCode(productCategoryDO.getCategoryCode());
            deviceRespVO.setCategoryId(productCategoryDO.getId());
        }
        return deviceRespVO;
    }

    @Override
    public List<DeviceCategoryDTO> deviceCategory(List<Long> deviceIds, List<String> systemCategoryName) {
        if (CollUtil.isEmpty(deviceIds)) {
            return List.of();
        }
        return deviceMapper.deviceCategory(deviceIds, systemCategoryName);
    }

    /**
     * 根据前端传入的 categoryCode 字符串（支持逗号分隔）查询所有匹配的分类 ID 列表
     *
     * @param categoryCode 前端传入的分类编码，形如 "electricitySystem,energySystem" 或单个 "electricitySystem"
     * @return 匹配到的分类 ID 字符串列表；如果无匹配或参数为空，返回空列表
     */
    private List<String> getCategoryIdsByCategoryCode(String categoryCode) {
        if (StrUtil.isNotBlank(categoryCode)) {
            // 1. 按逗号分割，并去掉每个 code 前后空格，过滤掉空串
            List<String> codeList = Arrays.stream(categoryCode.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .distinct() // 去重，避免重复查询
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(codeList)) {
                return List.of();
            }

            // 2. 构建 Wrapper，一次性查询多个 categoryCode
            LambdaQueryWrapper<ProductCategoryDO> wrapper = Wrappers.lambdaQuery(ProductCategoryDO.class)
                    .in(ProductCategoryDO::getCategoryCode, codeList)
                    .eq(ProductCategoryDO::getDeleted, 0); // 若有软删字段，可一并过滤

            // 3. 执行查询
            List<ProductCategoryDO> matchingCategories = productCategoryService.getBaseMapper().selectList(wrapper);

            // 4. 返回 ID 列表
            return matchingCategories.stream()
                    .map(ProductCategoryDO::getId)
                    .map(String::valueOf)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    // 获取符合条件的产品 IDs
    private List<String> getProductIdsByCategoryIds(List<String> matchingCategoryIds) {
        if (!matchingCategoryIds.isEmpty()) {
            LambdaQueryWrapper<ProductDO> productWrapper = new LambdaQueryWrapper<>();
            productWrapper.in(ProductDO::getClassifiedId, matchingCategoryIds);
            List<ProductDO> matchingProducts = productService.getBaseMapper().selectList(productWrapper);
            return matchingProducts.stream()
                    .map(ProductDO::getId)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    // 获取符合条件的设备
    private List<DeviceDO> getDevicesBySpaceIds(List<String> spaceIds, List<String> matchingProductIds) {
        LambdaQueryWrapper<DeviceDO> deviceWrapper = new LambdaQueryWrapper<>();
        deviceWrapper.in(DeviceDO::getSpaceId, spaceIds);
        if (!matchingProductIds.isEmpty()) {
            deviceWrapper.in(DeviceDO::getProductId, matchingProductIds);
        }
        return deviceMapper.selectList(deviceWrapper);
    }

    // 转换 DeviceDO 为 DeviceRespDTO
    private DeviceRespDTO convertToDeviceRespDTO(DeviceDO deviceDO) {
        DeviceRespDTO deviceRespDTO = new DeviceRespDTO();
        BeanUtils.copyProperties(deviceDO, deviceRespDTO);
        deviceRespDTO.setLabel(deviceDO.getDeviceName());
        return deviceRespDTO;
    }
}
