package com.sn.platform.module.assets.api.device;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.tenant.core.aop.MultiTenant;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisDeviceRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisStatisticRespVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationRespVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExportReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanCountRespVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanCountTempRespVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanExportReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanRespVO;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.convert.devicerunlogs.DeviceRunLogsConvert;
import com.sn.platform.module.assets.convert.product.ProductConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.processdetailtype.ProcessDetailTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtype.ProcessTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtypelink.ProcessTypeLinkMapper;
import com.sn.platform.module.assets.dal.mysql.productplan.ProductPlanMapper;
import com.sn.platform.module.assets.dal.mysql.quantitytype.QuantityTypeMapper;
import com.sn.platform.module.assets.service.device.DeviceReportService;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
import com.sn.platform.module.assets.service.devicerunlogs.DeviceRunLogsService;
import com.sn.platform.module.assets.service.devicevideorelation.DeviceVideoRelationService;
import com.sn.platform.module.assets.service.product.ProductService;
import com.sn.platform.module.assets.service.productplan.ProductPlanService;
import com.sn.platform.module.assets.service.space.SpaceService;
import com.sn.platform.module.assets.util.UniversityPlatformUtils;
import com.sn.platform.module.assets.util.message.MqttMessageGatewayUtil;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.system.api.dict.DictDataApi;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.*;

@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class DeviceApiImpl implements DeviceApi {

    @Resource
    private DeviceService deviceService;
    
    @Resource
    private ProductService productService;

    @Resource
    private SpaceService spaceService;
    @Resource
    private DictDataApi dictDataApi;

    @Resource
    private DeviceModelHisService modelHisService;

    @Resource
    private DeviceModelHisService deviceModelHisService;

    @Resource
    private ProductPlanService productPlanService;

    @Resource
    private DeviceRunLogsService deviceRunLogsService;

    @Resource
    private DeviceReportService deviceReportService;

    @Resource
    private ProductPlanMapper productPlanMapper;

    @Resource
    private ProcessTypeMapper processTypeMapper;

    @Resource
    private QuantityTypeMapper quantityTypeMapper;

    @Resource
    private ProcessTypeLinkMapper processTypeLinkMapper;

    @Resource
    private ProcessDetailTypeMapper processDetailTypeMapper;

    @Resource
    private DeviceMapper deviceMapper;
    
    @Resource
    private UniversityPlatformUtils universityPlatformUtils;

    @Resource
    private MqttMessageGatewayUtil mqttMessageGatewayUtil;

    @Resource
    private SecurityApi securityApi;

    @Resource
    private DeviceVideoRelationService relationService;

    private final static String OCCUPATION_OF_PARKING_SPACES = "occupation_of_parking_spaces";

    private final static String PARKING = "parking";

    private final static String SPACE_STATUS = "SPACE_STATUS";

    private final static String OCCUPATION = "占用";

    private final static String FREE = "空闲";

    private final static String CURRENT_OCCUPATION = "当前停车位占用";


    @Override
    public CommonResult<DeviceRespDTO> getDevice(String id) {
        DeviceDO device = deviceService.getDeviceById(id);
        return success(DeviceConvert.INSTANCE.convertDto(device));
    }

    @Override
    public CommonResult<List<DeviceProductCategoryRespDTO>> analysisSecuritySituation(String productCategory) {
        List<DeviceProductCategoryRespVO> resultTemp = new ArrayList<>();
        for (String pro : productCategory.split(",")) {
            DeviceRunOverviewVO vo = new DeviceRunOverviewVO();
            vo.setCategoryCode(pro);
            DeviceProductCategoryRespVO temp = deviceService.analysisSecuritySituation(vo);
            if (temp==null) {
                temp = new DeviceProductCategoryRespVO();
                temp.setProductCategory(pro);
                temp.setOnline(0);
                temp.setOffline(0);
                temp.setFault(0);
                temp.setTotal(0);
            }
            resultTemp.add(temp);
        }
        return success(DeviceConvert.INSTANCE.convertCountDtoList(resultTemp));
    }

    @Override
    @TenantIgnore
    public CommonResult<DeviceRespDTO> getByDeviceCode(DeviceQueryRespDTO queryRespDTO) {
        DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
        if (StringUtils.isNotBlank(queryRespDTO.getDeviceCode())) {
            deviceExportReqVO.setDeviceCode(queryRespDTO.getDeviceCode());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getDeviceName())) {
            deviceExportReqVO.setDeviceName(queryRespDTO.getDeviceName());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getThirdId())){
            deviceExportReqVO.setThirdId(queryRespDTO.getThirdId());
        }
        if (CollectionUtil.isEmpty(deviceService.getDeviceList(deviceExportReqVO))) {
            return error(500, "检查设备编号"+queryRespDTO.getDeviceCode());
        }
        DeviceDO device = deviceService.getDeviceList(deviceExportReqVO).get(0);
        DeviceRespDTO deviceRespDTO = DeviceConvert.INSTANCE.convertDto(device);
        log.info("deviceRespDTO: [{}]", JSONUtil.toJsonStr(deviceRespDTO));
        return success(deviceRespDTO);
    }

    @Override
    public CommonResult<DeviceRespDTO> getByThirdId(String thirdId) {
        DeviceDO deviceDO = TenantUtils.executeIgnore(() -> deviceService.getDeviceByThirdId(thirdId));
        return CommonResult.success(DeviceConvert.INSTANCE.convertDto(deviceDO));
    }

    @Override
    public CommonResult<PageResult<DeviceRespDTO>> getDeviceTreePage(SpaceDevicePageReqDTO spaceDevicePageReqDTO) {
        PageResult<DeviceRespDTO> pageResult = new PageResult<>();
        IPage<DeviceDO> page = new Page<>();
        page.setPages(spaceDevicePageReqDTO.getPageNo());
        page.setSize(spaceDevicePageReqDTO.getPageSize());
        IPage<DeviceDO> iPage = deviceService.selectPageBySpace(page,spaceDevicePageReqDTO);
        List<DeviceRespDTO> list = DeviceConvert.INSTANCE.convertDeviceDTO(iPage.getRecords());
        pageResult.setList(list);
        pageResult.setTotal(iPage.getTotal());
        return   success(pageResult);
    }

    @Override
    public CommonResult<List<DeviceRespDTO>> getDeviceTreeList(SpaceDevicePageReqDTO spaceDevicePageReqDTO) {
        List<DeviceDO> list=deviceService.selectListBySpace(spaceDevicePageReqDTO);
        return success(DeviceConvert.INSTANCE.convertDeviceDTO(list));
    }

    @Override
    public CommonResult<DeviceRespDTO> getSpace(String id) {
        SpaceDO space = spaceService.getSpace(id);
        return success(DeviceConvert.INSTANCE.convertSpaceDeviceDTO(space));
    }

    @TenantIgnore
    @Override
    public CommonResult<DeviceRespDTO> getSpaceByCode(String spaceCode) {
        SpaceDO space = spaceService.getSpaceByCode(spaceCode);
        return success(DeviceConvert.INSTANCE.convertSpaceDeviceDTO(space));
    }

    @Override
    public CommonResult<PageResult<DeviceRespDTO>> getDeviceTreebyProductCategoryCode(SpaceDevicePageReqDTO spaceDevicePageReqDTO) {
        PageResult<DeviceRespDTO> pageResult = new PageResult<>();
        IPage<DeviceDO> page = new Page<>();
        page.setCurrent(spaceDevicePageReqDTO.getPageNo());
        page.setSize(spaceDevicePageReqDTO.getPageSize());
        DevicePageReqVO devicePageReqVO=new DevicePageReqVO();
        devicePageReqVO.setCategoryCode(spaceDevicePageReqDTO.getProductCategory());
        devicePageReqVO.setDeviceName(spaceDevicePageReqDTO.getDeviceName());
        IPage<DeviceDO> iPage = deviceService.selectDeviceListByProductCategoryCode(page, devicePageReqVO);
        List<DeviceRespDTO> list = DeviceConvert.INSTANCE.convertDeviceDTO(iPage.getRecords());
        pageResult.setList(list);
        pageResult.setTotal(iPage.getTotal());
        return  success(pageResult);
    }
    
    @Override
    public CommonResult<ProductSimpleInfoDTO> getProductInfo(String productId) {
        ProductDO product = productService.getProductById(productId);
        ProductSimpleInfoDTO result = new ProductSimpleInfoDTO();
        BeanUtil.copyProperties(product, result);
        return success(result);
    }

    @Override
    public CommonResult<DeviceModelHisStatisticDTO> getDeviceRunStatic(String deviceCode, String modelType) {
        DeviceModelHisStatisticRespVO product = deviceModelHisService.deviceRunStatistics(deviceCode);
        DeviceModelHisStatisticDTO result = new DeviceModelHisStatisticDTO();
        BeanUtil.copyProperties(product, result);
        String date = DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss");
        List<DeviceModelHisDeviceRespVO> deviceModelHisDeviceRespVOS = deviceModelHisService.deviceRunTrend(deviceCode, date, modelType);
        if (deviceModelHisDeviceRespVOS.size() > 0) {
            result.setMainUpRate(deviceModelHisDeviceRespVOS.get(0).getValue());
        }
        return success(result);
    }

    @Override
    public CommonResult<Map<String, Object>> analysisDeviceRunByStatus(DeviceParkingReqDTO deviceParkingReqDTO) {
        try {
            DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
            deviceExportReqVO.setProductCodes(deviceParkingReqDTO.getProductCode());
            List<DeviceDO> deviceList = deviceService.getDeviceList(deviceExportReqVO);
            Map<String, Object> resultMap = Maps.newHashMap();
            int total = 0;
            if (StringUtils.isNotEmpty(deviceParkingReqDTO.getAttr()) && StringUtils.isNotEmpty(deviceParkingReqDTO.getValue())) {
                if (deviceList != null && deviceList.size() > 0) {
                    for (DeviceDO device : deviceList) {
                        TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
                        List<PropertyTemplateParamVO> property = new ArrayList<>(proMe.getProperty());
                        if (property.size() > 0) {
                            int count = (int) property.stream().filter(pr -> (pr.getPropertyCode().equals(deviceParkingReqDTO.getAttr()) && pr.getDefaultValue().equals(deviceParkingReqDTO.getValue()))).count();
                            total = total + count;
                        }
                    }
                }
            }
            resultMap.put("recordsTotal", total);
            return CommonResult.success(resultMap);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<BigDecimal>> getProcessProgressOverview(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<BigDecimal> result = new ArrayList<>();
            //本年已完成
            BigDecimal thisYear = productPlanService.completedThisYear(bimProductProcessReqDTO.getProcessType());
            //本月已完成
            BigDecimal thisMonth = productPlanService.completedThisMonth(bimProductProcessReqDTO.getProcessType());
            //本周已完成
            BigDecimal thisWeek = productPlanService.completedThisWeek(bimProductProcessReqDTO.getProcessType());
            result.add(thisYear);
            result.add(thisMonth);
            result.add(thisWeek);
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceProductProcessCountRespDTO>> getProcessPlan(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<DeviceProductProcessCountRespDTO> result = new ArrayList<>();
            List<ProductPlanRespVO> allProductPlanList = productPlanMapper.getProcessTypeQualityList(bimProductProcessReqDTO.getBeginTime(), bimProductProcessReqDTO.getEndTime(), bimProductProcessReqDTO.getProcessType());
            for (ProductPlanRespVO productPlanDO : allProductPlanList) {
                DeviceProductProcessCountRespDTO temp = new DeviceProductProcessCountRespDTO();
                //工艺流程
                ProcessTypeLinkDO processTypeLinkDO = processTypeLinkMapper.selectOne(ProcessTypeLinkDO::getProcessTypeDeId, productPlanDO.getProcessType());
                ProcessTypeDO processTypeDO = processTypeMapper.selectOne(ProcessTypeDO::getId, processTypeLinkDO.getProcessTypeId());
                temp.setProcessName(!Objects.isNull(processTypeDO)?processTypeDO.getProcessName():productPlanDO.getProcessType().toString());
                //物量类型
                QuantityTypeDO quantityTypeDO = quantityTypeMapper.selectOne(QuantityTypeDO::getId, productPlanDO.getQuantityType());
                if (quantityTypeDO != null) {
                    temp.setQuantityName(quantityTypeDO.getVolumeType());
                }
                temp.setPlan(new BigDecimal(productPlanDO.getPlannedOutput()));
                temp.setFinish(new BigDecimal(productPlanDO.getFinish()));
                result.add(temp);
            }
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceBimStatisticsFinishRespDTO>> getSixMonthProcessPlan(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<DeviceBimStatisticsFinishRespDTO> result = new ArrayList<>();
            List<ProductPlanCountRespVO> productPlanCountRespVOS = productPlanService.productionDispatchSix(bimProductProcessReqDTO.getProcessType(), true);
            for (ProductPlanCountRespVO productPlanCountRespVO : productPlanCountRespVOS) {
                DeviceBimStatisticsFinishRespDTO temp = new DeviceBimStatisticsFinishRespDTO();
                temp.setDate(productPlanCountRespVO.getTime());
                temp.setFinish(productPlanCountRespVO.getFinish());
                temp.setToFinish(productPlanCountRespVO.getNotFinish());
                result.add(temp);
            }
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceBimStatisticsRespDTO>> getThisWeekProcessProgress(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<DeviceBimStatisticsRespDTO> result = new ArrayList<>();
            ProductPlanCountRespVO respVO =  productPlanService.getThisWeekProcessProgress(bimProductProcessReqDTO.getProcessType());
            DeviceBimStatisticsRespDTO finish = new DeviceBimStatisticsRespDTO();
            finish.setName("已完成");
            finish.setValue(String.valueOf(respVO.getFinish()));
            DeviceBimStatisticsRespDTO toFinish = new DeviceBimStatisticsRespDTO();
            toFinish.setName("未完成");
            toFinish.setValue(String.valueOf(respVO.getNotFinish()));
            result.add(finish);
            result.add(toFinish);
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceProductQualityRespDTO>> getWeekVolumeRate(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<DeviceProductQualityRespDTO> result = new ArrayList<>();
            List<ProductPlanCountTempRespVO> query = productPlanService.getWeekVolumeRate(bimProductProcessReqDTO.getProcessType());
            for (ProductPlanCountTempRespVO respVO : query) {
                DeviceProductQualityRespDTO temp = new DeviceProductQualityRespDTO();
                //物量类型
                QuantityTypeDO quantityTypeDO = quantityTypeMapper.selectOne(QuantityTypeDO::getId, respVO.getTime());
                if (quantityTypeDO != null) {
                    temp.setQuantityName(quantityTypeDO.getVolumeType());
                }
                temp.setFinishRate(String.valueOf(respVO.getFinishRate()));
                result.add(temp);
            }
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceProductProcessThisWeekRespDTO>> getThisWeekProductPlan(BimProductProcessReqDTO bimProductProcessReqDTO) {
        try {
            List<DeviceProductProcessThisWeekRespDTO> result = new ArrayList<>();
            ProductPlanExportReqVO productPlanExportReqVO = new ProductPlanExportReqVO();
            LocalDateTime[] time = new LocalDateTime[2];
            time[0] =  DateUtil.beginOfWeek(new Date()).toLocalDateTime();
            time[1] = DateUtil.endOfWeek(new Date()).toLocalDateTime();
            productPlanExportReqVO.setPlanCycleBeginTime(time);
            if (bimProductProcessReqDTO.getProcessType() != null) {
                ProcessTypeLinkExportReqVO processTypeLinkExportReqVO = new ProcessTypeLinkExportReqVO();
                processTypeLinkExportReqVO.setProcessTypeId(Long.valueOf(bimProductProcessReqDTO.getProcessType()));
                List<ProcessTypeLinkDO> processTypeLinkDOS = processTypeLinkMapper.selectList(processTypeLinkExportReqVO);
                List<Integer> detail = processTypeLinkDOS.stream().map(a-> Integer.parseInt(a.getProcessTypeDeId().toString())).collect(Collectors.toList());
                productPlanExportReqVO.setProcessTypes(detail);
            }
            productPlanExportReqVO.setIsMacro(true);
            List<ProductPlanDO> allProductPlanList = productPlanService.getAllProductPlanList(productPlanExportReqVO);
            for (ProductPlanDO productPlanDO : allProductPlanList) {
                DeviceProductProcessThisWeekRespDTO temp = new DeviceProductProcessThisWeekRespDTO();
                temp.setColumn1(productPlanDO.getProjectName());
                temp.setColumn2(productPlanDO.getPlanName());
                temp.setColumn3(productPlanDO.getProductProgress());
                temp.setColumn4(productPlanDO.getPlannedOutput());
                result.add(temp);
            }
            return CommonResult.success(result);
        } catch (Exception e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    @Override
    public CommonResult<List<DeviceBimStatisticsRespDTO>> getDetailProcessProgress(BimProductProcessReqDTO bimProductProcessReqDTO) {
        ProductPlanExportReqVO productPlanExportReqVO = new ProductPlanExportReqVO();
        if (bimProductProcessReqDTO.getProcessType() != null) {
            ProcessTypeLinkExportReqVO processTypeLinkExportReqVO = new ProcessTypeLinkExportReqVO();
            processTypeLinkExportReqVO.setProcessTypeId(Long.valueOf(bimProductProcessReqDTO.getProcessType()));
            List<ProcessTypeLinkDO> processTypeLinkDOS = processTypeLinkMapper.selectList(processTypeLinkExportReqVO);
            if (processTypeLinkDOS.size() == 0) {
                return CommonResult.success(new ArrayList<>());
            }
            List<Integer> detail = processTypeLinkDOS.stream().map(a-> Integer.parseInt(a.getProcessTypeDeId().toString())).collect(Collectors.toList());
            productPlanExportReqVO.setProcessTypes(detail);
        }
        productPlanExportReqVO.setIsMacro(true);
        List<ProductPlanDO> productPlanDOS = productPlanService.getAllProductPlanList(productPlanExportReqVO);
        List<DeviceDO> deviceDOList = new ArrayList<>();
        List<String> productCodesList = new ArrayList<>();
        String productCodes = null;
        //去重产品编号
        if (productPlanDOS.size() > 0) {
            for (ProductPlanDO productPlanDO : productPlanDOS) {
                String[] codes = productPlanDO.getProductCodes().split(",");
                productCodesList.addAll(Arrays.stream(codes).collect(Collectors.toList()));
            }
            productCodes = productCodesList.stream().distinct().collect(Collectors.joining(","));
        }
        if (StringUtils.isNotBlank(productCodes)) {
            DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
            deviceExportReqVO.setProductCodes(productCodes);
            List<DeviceDO> deviceDOS = deviceService.getDeviceList(deviceExportReqVO);
            deviceDOList.addAll(deviceDOS);
        }
        Map<String, List<DeviceDO>> statusMap = deviceDOList.stream().collect(Collectors.groupingBy(DeviceDO::getState));
        List<DeviceBimStatisticsRespDTO> respDTOS = new ArrayList<>();
        statusMap.forEach((k, v) -> {
                    if (k.equals("fault")) {
                        DeviceBimStatisticsRespDTO temp = new DeviceBimStatisticsRespDTO();
                        temp.setName("故障");
                        temp.setValue(String.valueOf(v.size()));
                        respDTOS.add(temp);
                    }
                    if (k.equals("offline")) {
                        DeviceBimStatisticsRespDTO temp = new DeviceBimStatisticsRespDTO();
                        temp.setName("离线");
                        temp.setValue(String.valueOf(v.size()));
                        respDTOS.add(temp);
                    }
                    if (k.equals("online")) {
                        DeviceBimStatisticsRespDTO temp = new DeviceBimStatisticsRespDTO();
                        temp.setName("在线");
                        temp.setValue(String.valueOf(v.size()));
                        respDTOS.add(temp);
                    }
                }
        );
        return CommonResult.success(respDTOS);
    }

    @Override
    public CommonResult<Boolean> updateParkingStatus(int i) {
        DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
        deviceExportReqVO.setProductCodes(PARKING);
        int count = 0;
        List<DeviceDO> update = new ArrayList<>();
        //查詢停車場所有设备
        List<DeviceDO> deviceList = deviceService.getDeviceList(deviceExportReqVO);
        if (deviceList != null && deviceList.size() > 0) {
            for (DeviceDO device : deviceList) {
                //解析物模型
                TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
                List<PropertyTemplateParamVO> property = new ArrayList<>(proMe.getProperty());
                if (property.size() > 0) {
                    //更新停车车位空闲状态
                    boolean updateFlag;
                    updateFlag = updateParkingProperty(property, false, i, count);
                    if (updateFlag) {
                        proMe.setProperty(property);
                        String propertyStr = JSONUtil.toJsonStr(proMe);
                        device.setDeriveMetadata(propertyStr);
                        update.add(device);
                    }
                }
            }
            deviceService.updateBatch(update);
        }
        return CommonResult.success(Boolean.TRUE);
    }

    private boolean updateParkingProperty(List<PropertyTemplateParamVO> property, boolean updateFlag, int i, int count) {
        for (PropertyTemplateParamVO pr : property) {
            if (pr.getPropertyCode().equals(SPACE_STATUS)) {
                //修改物模型为空闲
                if (i > 0 && pr.getDefaultValue().equals(OCCUPATION)) {
                    updateFlag = true;
                    pr.setModuleValue("0");
                    pr.setModuleValue(FREE);
                    break;
                }
                //修改物模型为占用
                if (i > 0 && !pr.getDefaultValue().equals(OCCUPATION)) {
                    updateFlag = true;
                    pr.setModuleValue("1");
                    pr.setModuleValue(OCCUPATION);
                    break;
                }
                if (count == Math.abs(i)) {
                    break;
                }
                //修改物模型
                count++;
            }
        }
        return updateFlag;
    }

    @Override
    public CommonResult<Map<String,String>> getDeviceMetadataByDeviceCode(DeviceQueryRespDTO queryRespDTO) {
        Map<String,String> result = new HashMap<>();
        DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
        deviceExportReqVO.setDeviceCode(queryRespDTO.getDeviceCode());
        if (deviceService.getDeviceList(deviceExportReqVO).size() == 0) {
            return error(500, "检查设备编号"+queryRespDTO.getDeviceCode());
        }
        DeviceDO device = deviceService.getDeviceList(deviceExportReqVO).get(0);

        TemplateParamVO proMe = JSON.parseObject(JSON.parse(device.getDeriveMetadata()).toString(), TemplateParamVO.class);
        List<PropertyTemplateParamVO> property = new ArrayList<>(proMe.getProperty());
        if (property.size() > 0) {
            result = property.stream().collect(Collectors.toMap(PropertyTemplateParamVO::getPropertyName, PropertyTemplateParamVO::getModuleValue,(value1, value2 )-> value2));
        }
        return success(result);
    }

    @Override
    public CommonResult<List<DeviceProductPlanRespDTO>> getProductPlan(String deviceCode) {
        List<DeviceProductPlanRespDTO> result = new ArrayList<>();
        DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
        deviceExportReqVO.setDeviceCode(deviceCode);
        List<DeviceDO> deviceList = deviceService.getDeviceList(deviceExportReqVO);
        if (deviceList.size() > 0) {
            String productId = deviceList.get(0).getProductId();
            ProductDO product = productService.getProductById(productId);
            List<ProductPlanDO> productPlanList = productPlanService.getProductPlanList(new ProductPlanExportReqVO().setIsMacro(false));
            List<ProductPlanDO> collect = productPlanList.stream().filter(productPlanDO -> productPlanDO.getProductCodes().contains(product.getProductCode())).collect(Collectors.toList());
            if (collect.size()>0) {
                collect.forEach(co->{
                    DeviceProductPlanRespDTO temp = new DeviceProductPlanRespDTO();
                    BeanUtil.copyProperties(co ,temp);
                    result.add(temp);
                });
            }
        }
        return success(result);
    }

    @Override
    public CommonResult<List<ProductSimpleInfoDTO>> getProductListByCode(@RequestParam(value = "productCodes", required = false) String productCodes) {
        ProductExportReqVO productExportReqVO = new ProductExportReqVO();
        if (StringUtils.isNotBlank(productCodes)) {
            productExportReqVO.setProductCodes(Arrays.asList(productCodes.split(",")));
        }
        List<ProductDO> product = productService.getProductList(productExportReqVO);
        return success(ProductConvert.INSTANCE.convertSimple(product));
    }

    @Override
    public CommonResult<List<LatestWeatherStation>> getWeatherRecord() {
        List<LatestWeatherStation> latestWeatherStations = modelHisService.insertWeatherDataJob(false);
        return success(latestWeatherStations);
    }


    @Override
    public CommonResult<List<DeviceProductInfoDTO>> getProductInfoByDeviceIds(Collection<String> deviceIds) {
        List<DeviceDO> deviceList = deviceService.getDeviceList(deviceIds);
        if (CollectionUtil.isEmpty(deviceList)) {
            return CommonResult.success(Collections.emptyList());
        }
        HashSet<Long> productIds = deviceList.stream()
                .map(DeviceDO::getProductId)
                .map(Long::valueOf)
                .collect(Collectors.toCollection(HashSet::new));
        List<ProductDO> productList = productService.getProductList(productIds);
        if (CollectionUtil.isEmpty(productList)) {
            return CommonResult.success(Collections.emptyList());
        }
        List<DeviceProductInfoDTO> dataList = productList.stream()
                .map(dto -> BeanUtil.copyProperties(dto, DeviceProductInfoDTO.class))
                .collect(Collectors.toList());
        return success(dataList);
    }

    @Override
    public CommonResult<DeviceStatusDTO> countDeviceStatus(String productCode) {
        DeviceStatusDTO result = new DeviceStatusDTO();
        result.setOnline(BigDecimal.ZERO);
        result.setOffline(BigDecimal.ZERO);
        result.setFault(BigDecimal.ZERO);
        DeviceExportReqVO exportReqVO = new DeviceExportReqVO();
        exportReqVO.setProductCodes(productCode);
        List<DeviceDO> deviceList = deviceService.getDeviceList(exportReqVO);
        Map<String, List<DeviceDO>> collect = deviceList.stream().collect(Collectors.groupingBy(DeviceDO::getState));
        collect.forEach((k, v) -> {
                    if (k.equals("online")) {
                        result.setOnline(BigDecimal.valueOf(v.size()));
                    }
                    if (k.equals("offline")) {
                        result.setOffline(BigDecimal.valueOf(v.size()));
                    }
                    if (k.equals("fault")) {
                        result.setFault(BigDecimal.valueOf(v.size()));
                    }
                }
        );
        return success(result);
    }

    @Override
    public CommonResult<List<DeviceRespDTO>> getDeviceList(DeviceQueryRespDTO queryRespDTO) {
        DeviceExportReqVO deviceExportReqVO = new DeviceExportReqVO();
        if (StringUtils.isNotBlank(queryRespDTO.getDeviceCode())) {
            deviceExportReqVO.setDeviceCode(queryRespDTO.getDeviceCode());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getDeviceName())) {
            deviceExportReqVO.setDeviceName(queryRespDTO.getDeviceName());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getProductCodes())) {
            deviceExportReqVO.setProductCodes(queryRespDTO.getProductCodes());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getState())) {
            deviceExportReqVO.setState(queryRespDTO.getState());
        }
        if (StringUtils.isNotBlank(queryRespDTO.getProductId())) {
            deviceExportReqVO.setProductId(queryRespDTO.getProductId());
        }
        List<DeviceDO> deviceList = deviceService.getDeviceList(deviceExportReqVO);
        return success(DeviceConvert.INSTANCE.convertDeviceDTO(deviceList));
    }

    @Override
    public CommonResult<List<DeviceRunLogsDTO>> getUpDownRecord(DeviceQueryRespDTO queryRespDTO) {
        DeviceRunLogsExportReqVO deviceRunLogsExportReqVO = new DeviceRunLogsExportReqVO();
        deviceRunLogsExportReqVO.setDeviceId(queryRespDTO.getId());
        List<DeviceRunLogsDO> deviceRunLogsList = deviceRunLogsService.getDeviceRunLogsList(deviceRunLogsExportReqVO);
        return success(DeviceRunLogsConvert.INSTANCE.convertDeviceDTO(deviceRunLogsList));
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceRespDTO>> getDeviceListByIds(Collection<String> deviceIds) {
        List<DeviceDO> deviceList = deviceService.getDeviceList(deviceIds);
        return success(DeviceConvert.INSTANCE.convertDeviceDTO(deviceList));
    }

    @Override
    public CommonResult<PageResult<DeviceRespDTO>> getDeviceListBatch(DevicePageReqDTO pageVO) {
        DevicePageReqVO query = new DevicePageReqVO();
        BeanUtil.copyProperties(pageVO, query);
        PageResult<DeviceRespVO> deviceList = deviceService.getDeviceListBatch(query);
        return success(DeviceConvert.INSTANCE.convertDevicePageDTO(deviceList));
    }

    @Override
    public CommonResult<DeviceStatisticsRespDTO> countDeviceState(DevicePageReqDTO pageVO) {
        DevicePageReqVO query = new DevicePageReqVO();
        BeanUtil.copyProperties(pageVO, query);
        DeviceStatisticsRespVO deviceStatisticsRespVO = deviceService.countDeviceState(query);
        return success(DeviceConvert.INSTANCE.convertDeviceStatisticsDTO(deviceStatisticsRespVO));
    }

    @Override
    public CommonResult<DeviceRespDTO> getByThirdId(DeviceQueryRespDTO queryRespDTO) {
        //忽略租户
        TenantContextHolder.setIgnore(true);
        DeviceExportReqVO reqVO = new DeviceExportReqVO();
        Optional.ofNullable(queryRespDTO.getDeviceCode()).ifPresent(reqVO::setDeviceCode);
        Optional.ofNullable(queryRespDTO.getDeviceName()).ifPresent(reqVO::setDeviceName);
        List<DeviceDO> deviceList = deviceService.getDeviceList(reqVO);
        if (CollUtil.isEmpty(deviceList)){
            throw exception("设备第三方编号:[{}],不存在",queryRespDTO.getDeviceCode());
        }
        DeviceDO device = deviceList.get(0);
        DeviceRespDTO deviceRespDTO = DeviceConvert.INSTANCE.convertDto(device);
        //查空间信息
        Optional.ofNullable(device.getSpaceId())
                .flatMap(spaceId ->
                        Optional.ofNullable(spaceService.getSpace(spaceId))
                )
                .map(SpaceDO::getSpaceName)
                .ifPresent(deviceRespDTO::setSpaceName);
        return success(deviceRespDTO);
    }

    @Override
    @MultiTenant
    public CommonResult<List<DeviceRespDTO>> getMultiDeviceList(String categoryCode) {
        //执行查询
        DeviceExportReqVO reqVO = new DeviceExportReqVO();
        reqVO.setCategoryCode(categoryCode);
        List<DeviceDO> deviceList = deviceService.getDeviceList(reqVO);
        return success(DeviceConvert.INSTANCE.convertDeviceDTO(deviceList));
    }
    
    @Override
    public CommonResult<List<Map<String, Object>>> getLatestPropertiesOnJetlinks(String deviceCode) {
        return success(universityPlatformUtils.getProperties(deviceCode));
    }

    @Override
    public CommonResult<DeviceControlRespMessageDTO> deviceControlSync(String thirdId, DeviceControlReqMessageDTO controlMessage) {
        DeviceControlRespMessageDTO messageDTO = mqttMessageGatewayUtil.sendControlSync(thirdId, controlMessage);
        if (ObjectUtils.isEmpty(messageDTO)) {
            // 下发失败
            return error(ServiceExceptionUtil.exception(DEVICE_FUNCTION_INVOKE_EXECUTED_EXCEPTION));
        }
        if (messageDTO.isFail()) {
            // 执行失败或者超时
            return error(ServiceExceptionUtil.exception(DEVICE_FUNCTION_INVOKE_RESPONSE_EXCEPTION));
        }
        // TODO 需要更改对应的物模型数据
        return CommonResult.success(messageDTO);
    }

    @Override
    public CommonResult<Boolean> deviceControlAsync(String thirdId, DeviceControlReqMessageDTO controlMessage) {
        Boolean isSuccess = mqttMessageGatewayUtil.sendControlAsync(thirdId, controlMessage);
        return isSuccess ? success(true) : error(DEVICE_FUNCTION_INVOKE_EXCEPTION);
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceTenantRespDTO>> getDeviceIgnoreTenant(String categoryCode) {
        List<DeviceDO> deviceDOList = deviceService.getDeviceListByCategoryCode(categoryCode);
        return success(
                deviceDOList.stream().map(
                        deviceDO -> {
                            DeviceTenantRespDTO respDTO = new DeviceTenantRespDTO();
                            BeanUtil.copyProperties(deviceDO, respDTO);
                            return respDTO;
                        }
                ).toList()
        );
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceTenantRespDTO>> getDeviceListBySpaceAndCategory(String categoryCode, String spaceCode) {
        List<DeviceDO> deviceDOList = deviceService.getDeviceListByCategoryCode(categoryCode);
        SpaceDO space = spaceService.getSpaceByCode(spaceCode);
        List<DeviceTenantRespDTO> resultList = deviceDOList.stream()
                .filter(deviceDO -> ObjectUtil.isNotNull(space)
                        && deviceDO.getSpaceId().equals(String.valueOf(space.getId()))
                )
                .map(
                        deviceDO -> {
                            DeviceTenantRespDTO respDTO = new DeviceTenantRespDTO();
                            BeanUtil.copyProperties(deviceDO, respDTO);
                            return respDTO;
                        }
                ).toList();
        return success(resultList);
    }

    @Override
    public CommonResult<DeviceStatisticsRespDTO> countDeviceStatusSpecifiedTenant(Long tenantId) {
        //租户处理
        if (ObjectUtils.isEmpty(tenantId)) {
            TenantContextHolder.setIgnore(true);
        }else{
            TenantContextHolder.setTenantId(tenantId);
            TenantContextHolder.setIgnore(false);
        }
        //响应数据处理
        DeviceStatisticsRespDTO respDTO = DeviceStatisticsRespDTO.of();
        DeviceBatchPageReqVO reqVO = new DeviceBatchPageReqVO();
        //统计总数、在线数、离线数
        DeviceStatisticsRespVO statusResult = deviceMapper.countDeviceState(reqVO);
        if (ObjectUtil.isNotNull(statusResult)) {
            Optional.ofNullable(statusResult.getTotal()).ifPresent(respDTO::setTotal);
            Optional.ofNullable(statusResult.getOnline()).ifPresent(respDTO::setOnline);
            Optional.ofNullable(statusResult.getOffline()).ifPresent(respDTO::setOffline);
        }
        // 设备ID
        List<String> deviceIds = deviceMapper.selectObjs(
                Wrappers.<DeviceDO> lambdaQuery()
                        .select(DeviceDO::getId)
        );
        //统计告警数
        Long alarm = securityApi.countAlarmDevice(deviceIds).getCheckedData();
        Optional.ofNullable(alarm).ifPresent(respDTO::setAlarm);
        return success(respDTO);

    }

    @Override
    @TenantIgnore
    public CommonResult<List<BimDeviceMetaDTO>> getRealTimeMetaData(String deviceCode) {
        try{
            List<DeviceMetaVO> deviceMetaList = new ArrayList<>();
            List<BimDeviceMetaDTO> deviceMetaDTOS = new ArrayList<>();
            DeviceDO deviceDO = deviceService.getDeviceByCode(deviceCode);
            if (ObjectUtil.isNotNull(deviceDO)){
                DeviceMetaReqVO reqVO = new DeviceMetaReqVO();
                reqVO.setDeviceId(deviceDO.getId());
                reqVO.setProperty(new ArrayList<>());
                deviceMetaList = deviceService.getDeviceMetaListFromRedis(reqVO);
            }
            for (DeviceMetaVO deviceMetaVO : deviceMetaList) {
                BimDeviceMetaDTO bimDeviceMetaDTO = new BimDeviceMetaDTO();
                BeanUtil.copyProperties(deviceMetaVO, bimDeviceMetaDTO);
                bimDeviceMetaDTO.setDeviceCode(deviceCode);
                deviceMetaDTOS.add(bimDeviceMetaDTO);
            }
            return success(deviceMetaDTOS);
        }catch (Exception e){
            log.error("实时物模型查询失败！",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Override
    public CommonResult<DeviceStatusCountRespDTO> countDeviceStatusByCategory() {
        //获取各产品分类的设备状态数
        List<DeviceStatisticsResultDTO> statusTotal = deviceReportService.getStatusTotal(TenantContextHolder.getTenantId());
        //获取设备总数、总在线数、总离线数
        DeviceStatisticsRespDTO statisticsRespDTO = countDeviceStatusSpecifiedTenant(TenantContextHolder.getTenantId()).getCheckedData();
        //数据处理
        DeviceStatusCountRespDTO respDTO = DeviceStatusCountRespDTO.builder()
                .sum(statisticsRespDTO.getTotal())
                .online(statisticsRespDTO.getOnline())
                .offline(statisticsRespDTO.getOffline()).build();
        List<DeviceStatusCountRespDTO.CategoryData> list = statusTotal.stream().map(
                result -> BeanUtil.copyProperties(result, DeviceStatusCountRespDTO.CategoryData.class)
        ).toList();
        respDTO.setStatistics(list);
        return success(respDTO);
    }

    @Override
    public CommonResult<List<DeviceOnlineRateRespDTO>> countDeviceOnlineRate() {
        //查询并排序
        List<DeviceOnlineRateRespDTO> resultList = deviceMapper.countDeviceOnlineRate();
        return success(resultList);
    }

    @Override
    @TenantIgnore
    public CommonResult<DeviceStatusBimDTO> getDeviceBySpaceAndCategoryCode(Long spaceId, String categoryCode){
        DeviceStatusBimDTO bimDTO = deviceService.getDevicesBySpaceIdAndCategoryCode(spaceId, categoryCode);
        return success(bimDTO);
    }

    @Override
    public CommonResult<Map<String, Object>> getDeviceNumsByBuilding() {
        Map<String, Object> resultMap = new LinkedHashMap<>();  // 使用 LinkedHashMap 保持插入顺序
        SpaceDO space = spaceService.getSpaceByCode("F");
        String id = space.getId();

        // 获取该父空间下所有子空间
        List<SpaceDO> spaceDOList = spaceService.getSpaceByParentId(id);

        // 创建一个列表来存储空间名和设备数量的映射
        List<Map<String, Object>> deviceCounts = new ArrayList<>();

        for (SpaceDO spaceDO : spaceDOList) {
            // 获取每个子空间的设备数量
            Map<String, Object> deviceCount = spaceService.getDeviceCountByParentSpaceId(spaceDO.getId());
            deviceCounts.add(new HashMap<>() {{
                put("spaceName", spaceDO.getSpaceName());
                put("deviceCount", deviceCount.get("total_devices"));
            }});
        }

        // 按照设备数量倒序排序
        deviceCounts.sort((a, b) -> {
            // 获取设备数量（Long类型）
            Long countA = (Long) a.get("deviceCount");
            Long countB = (Long) b.get("deviceCount");
            return countB.compareTo(countA);  // 倒序
        });

        // 将排序后的结果放入 resultMap 中
        for (Map<String, Object> deviceCount : deviceCounts) {
            resultMap.put((String) deviceCount.get("spaceName"), deviceCount);
        }

        return success(resultMap);
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceVideoRelationBimDTO>> getRelation(String deviceId, String spaceId) {
        List<DeviceVideoRelationBimDTO> deviceVideoRelationBimDTOS;
        List<DeviceVideoRelationRespVO> videoList = relationService.getVideoListByRelation(deviceId, spaceId);
        deviceVideoRelationBimDTOS = BeanUtil.copyToList(videoList, DeviceVideoRelationBimDTO.class);
        return success(deviceVideoRelationBimDTOS);
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceTenantRespDTO>> getDeviceByProductCodeIgnoreTenant(List<String> productCodeList) {
        List<DeviceDO> deviceDOList = new ArrayList<>();
        for (String productCode : productCodeList) {
            List<DeviceDO> deviceList = deviceService.getDeviceListByProductCode(productCode);
            deviceDOList.addAll(deviceList);
        }
        return success(
                deviceDOList.stream().map(
                        deviceDO -> {
                            DeviceTenantRespDTO respDTO = new DeviceTenantRespDTO();
                            BeanUtil.copyProperties(deviceDO, respDTO);
                            return respDTO;
                        }
                ).toList()
        );
    }

    @Override
    @TenantIgnore
    public CommonResult<List<DeviceTenantRespDTO>> getDeviceListByLocation(String locationId) {
        List<DeviceDO> deviceDOList = deviceMapper.getDeviceListBySpaceWithChild(locationId);
        return success(
                deviceDOList.stream().map(
                        deviceDO -> {
                            DeviceTenantRespDTO respDTO = new DeviceTenantRespDTO();
                            BeanUtil.copyProperties(deviceDO, respDTO);
                            return respDTO;
                        }
                ).toList()
        );
    }

    @Override
    public CommonResult<List<DeviceSubSystemRespDTO >> countSubSystemDevice() {
        //查询并排序
        deviceMapper.setGroupConcatMaxLen();
        List<DeviceSubSystemRespDTO> resultList = deviceMapper.countDeviceBySubSystem();
        resultList.forEach(deviceSubSystemRespDTO -> {
            String deviceIds = deviceSubSystemRespDTO.getDeviceIds();
            if (StrUtil.isBlank(deviceIds)){
                deviceSubSystemRespDTO.setAlarmCount(0L);
            } else {
                String[] deviceList = deviceIds.split(",");
                Long alarmNum = securityApi.countAlarmDevice(List.of(deviceList)).getCheckedData();
                deviceSubSystemRespDTO.setAlarmCount(alarmNum);
                deviceSubSystemRespDTO.setDeviceIds(null);
            }
        });

        return success(resultList);
    }

    @Override
    public CommonResult<PageResult<DeviceOfflineStatusDTO>> deviceOfflineList(String categoryCode, Integer pageNum, Integer pageSize) {
        return CommonResult.success(deviceService.getOfflineDevicePage(categoryCode, pageNum, pageSize));
    }

    @TenantIgnore
    @Override
    public CommonResult<String> updateDeviceStatusBatch(List<String> deviceCode, List<String> state) {
        deviceService.updateDeviceStateByDeviceCode(deviceCode, state);
        return CommonResult.success("设备状态更新完成");
    }

    @Override
    public CommonResult<List<DeviceCategoryDTO>> deviceCategory(List<Long> deviceIds, List<String> systemCategoryName) {
        return CommonResult.success(deviceService.deviceCategory(deviceIds, systemCategoryName));
    }
}
