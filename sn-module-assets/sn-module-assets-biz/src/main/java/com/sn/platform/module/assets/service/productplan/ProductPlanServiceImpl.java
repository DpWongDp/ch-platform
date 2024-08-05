package com.sn.platform.module.assets.service.productplan;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.module.assets.api.device.dto.*;
import com.sn.platform.module.assets.controller.admin.productplan.vo.*;
import com.sn.platform.module.assets.convert.productplan.ProductPlanConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.processdetailtype.ProcessDetailTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtype.ProcessTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtypelink.ProcessTypeLinkMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import com.sn.platform.module.assets.dal.mysql.productplan.ProductPlanMapper;
import com.sn.platform.module.assets.dal.mysql.quantitytype.QuantityTypeMapper;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PRODUCT_PLAN_NOT_EXISTS;

/**
 * 生产计划 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class ProductPlanServiceImpl implements ProductPlanService {

    @Resource
    private ProductPlanMapper productPlanMapper;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private ProductMapper productMapper;

    @Resource
    private QuantityTypeMapper quantityTypeMapper;

    @Resource
    private DictDataApi dictDataApi;

    @Value("${processPlan.projectUrl}")
    private String projectUrl;

    @Value("${processPlan.processUrl}")
    private String processUrl;

    @Value("${processPlan.projectDetailUrl}")
    private String projectDetailUrl;

    @Resource
    private ProcessTypeMapper processTypeMapper;

    @Resource
    private ProcessDetailTypeMapper processDetailTypeMapper;

    @Resource
    private ProcessTypeLinkMapper processTypeLinkMapper;

    @Override
    public Long createProductPlan(ProductPlanCreateReqVO createReqVO) {
        // 插入
        ProductPlanDO productPlan = ProductPlanConvert.INSTANCE.convert(createReqVO);
        LambdaQueryWrapper<ProductPlanDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true, ProductPlanDO::getPlanName, createReqVO.getPlanName());
        lqw.eq(true, ProductPlanDO::getQuantityType, createReqVO.getQuantityType());
        lqw.eq(true, ProductPlanDO::getProcessType, createReqVO.getProcessType());
        lqw.last("limit 1");
        ProductPlanDO productPlanDO = productPlanMapper.selectOne(lqw);
        if (productPlanDO != null) {
            BeanUtils.copyProperties(productPlan, productPlanDO);
            productPlanMapper.updateById(productPlan);
        }else {
            //todo 解析工艺 与 物量类型
            productPlanMapper.insert(productPlan);
        }
        // 返回
        return productPlan.getId();
    }

    @Override
    public void updateProductPlan(ProductPlanUpdateReqVO updateReqVO) {
        // 校验存在
        validateProductPlanExists(updateReqVO.getId());
        // 更新
        ProductPlanDO updateObj = ProductPlanConvert.INSTANCE.convert(updateReqVO);
        productPlanMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductPlan(Long id) {
        // 校验存在
        validateProductPlanExists(id);
        // 删除
        productPlanMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ProductPlanDO validateProductPlanExists(Long id) {
        ProductPlanDO result = productPlanMapper.selectById(id);
        if (result == null) {
            throw exception(PRODUCT_PLAN_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchProductPlan(Set<Long> ids) {
        // 校验存在
        validateProductPlanExists(ids);
        // 删除
        productPlanMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ProductPlanDO> validateProductPlanExists(Set<Long> ids) {
        List<ProductPlanDO> resultList = productPlanMapper
            .selectList(ProductPlanDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(ProductPlanDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PRODUCT_PLAN_NOT_EXISTS.getCode(),
            PRODUCT_PLAN_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ProductPlanDO getProductPlan(Long id) {
        return productPlanMapper.selectById(id);
    }

    @Override
    public List<ProductPlanDO> getProductPlanList(Collection<Long> ids) {
        return productPlanMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProductPlanDO> getProductPlanPage(ProductPlanPageReqVO pageReqVO) {
        return productPlanMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProductPlanDO> getProductPlanList(ProductPlanExportReqVO exportReqVO) {
        return productPlanMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProductPlanDO> getAllProductPlanList(ProductPlanExportReqVO productPlanExportReqVO) {
        return productPlanMapper.selectList(productPlanExportReqVO);
    }

    @Override
    public void updateProductPlanJob(Object o) {
        List<ProductPlanDO> insertPlanList = new ArrayList<>();
        List<ProductPlanDO> updatePlanList = new ArrayList<>();
        List<ProcessDetailTypeDO> insertProcessList = new ArrayList<>();
        List<ProcessDetailTypeDO> updateProcessList = new ArrayList<>();
        //根据工程获取具体计划
        DeviceProductProjectDetailReqDTO detailReqDTO = new DeviceProductProjectDetailReqDTO();
        detailReqDTO.setPageNum(1);
        detailReqDTO.setPageSize(100000);
        List<DeviceProductProjectDetailRespDTO> plan = objectAllProjectDetail(detailReqDTO);
        //关联工序查询
        List<DeviceProductProcessRespDTO> deviceProductProcessRespDTOS = objectAllProcess();
        //解析工序
        if (deviceProductProcessRespDTOS.size() > 0) {
            //插入工序
            for (DeviceProductProcessRespDTO deviceProductProcessRespDTO : deviceProductProcessRespDTOS) {
                ProcessDetailTypeDO processDetailTypeDO = processDetailTypeMapper.selectOne(ProcessDetailTypeDO::getProcessDeCode, deviceProductProcessRespDTO.getCode());
                if (processDetailTypeDO == null) {
                    ProcessDetailTypeDO type = new ProcessDetailTypeDO();
                    type.setProcessDeName(deviceProductProcessRespDTO.getName());
                    type.setProcessDeCode(deviceProductProcessRespDTO.getCode());
                    type.setCreateTime(LocalDateTime.now());
                    type.setUpdateTime(LocalDateTime.now());
                    type.setDeleted(false);
                    insertProcessList.add(type);
                }else {
                    //更新工序名称
                    processDetailTypeDO.setProcessDeName(deviceProductProcessRespDTO.getName());
                    updateProcessList.add(processDetailTypeDO);
                }
            }
        }
        //入库
        if (insertProcessList.size() > 0) {
            processDetailTypeMapper.insertBatch(insertProcessList);
        }
        if (updateProcessList.size() > 0) {
            processDetailTypeMapper.updateBatch(updateProcessList);
        }
        //解析计划
        if (plan.size() > 0) {
            //插入工序
            for (DeviceProductProjectDetailRespDTO pl : plan) {
                //物量类型
                List<DeviceVolumeRespDTO> volumeList = pl.getVolumeList();
                List<DeviceProjectDetailDeviceRespDTO> deviceList = pl.getDeviceList();
                //工序名称 由于没有工序code 正常用code或name匹配
                String projectTechnology = pl.getProjectTechnology();
                ProcessDetailTypeDO processDetailTypeDO = processDetailTypeMapper.selectOne(ProcessDetailTypeDO::getProcessDeName, projectTechnology);
                String processType = null;
                String productCodes = null;
                String deviceCodes = null;
                if (processDetailTypeDO != null) {
                    processType = String.valueOf(processDetailTypeDO.getId());
                    if (deviceList != null  && deviceList.size() > 0) {
                        for (DeviceProjectDetailDeviceRespDTO deviceProjectDetailDeviceRespDTO : deviceList) {
                            DeviceDO deviceDO = deviceMapper.selectOne(DeviceDO::getDeviceCode, deviceProjectDetailDeviceRespDTO.getDeviceCode());
                            if (deviceDO != null) {
                                ProductDO productDO = productMapper.selectOne(ProductDO::getId, deviceDO.getProductId());
                                productCodes = StringUtils.isNotBlank(productCodes)?productCodes.concat(",").concat(productDO.getProductCode()):productDO.getProductCode();
                                deviceCodes = StringUtils.isNotBlank(deviceCodes)?deviceCodes.concat(",").concat(deviceDO.getDeviceCode()):deviceDO.getDeviceCode();
                            }
                        }
                    }
                    if (volumeList != null && volumeList.size() > 0) {
                        for (DeviceVolumeRespDTO deviceVolumeRespDTO : volumeList) {
                            //构建计划
                            ProductPlanDO planTemp = buildProductPlan(deviceVolumeRespDTO, productCodes, deviceCodes, processType, pl);
                            dataInsertOrUpdate(planTemp, updatePlanList, insertPlanList);
                        }
                    }else {
                        ProductPlanDO planTemp = buildProductPlan(new DeviceVolumeRespDTO(), productCodes, deviceCodes, processType, pl);
                        dataInsertOrUpdate(planTemp, updatePlanList, insertPlanList);
                    }
                }
            }
        }
        if (insertPlanList.size() > 0) {
            productPlanMapper.insertBatch(insertPlanList);
        }
        if (updatePlanList.size() > 0) {
            productPlanMapper.updateBatch(updatePlanList);
        }
    }

    private void dataInsertOrUpdate(ProductPlanDO planTemp, List<ProductPlanDO> updatePlanList, List<ProductPlanDO> insertPlanList) {
        if (planTemp != null) {
            ProductPlanExportReqVO reqVO = new ProductPlanExportReqVO();
            reqVO.setProcessType(planTemp.getProcessType());
            reqVO.setProjectName(planTemp.getProjectName());
            reqVO.setPlanName(planTemp.getPlanName());
            reqVO.setQuantityType(String.valueOf(planTemp.getQuantityType()));
            reqVO.setPlannedOutput(planTemp.getPlannedOutput());
            reqVO.setPlanCycle(planTemp.getPlanCycle());
            reqVO.setPlanCycleBeginTime(new LocalDateTime[]{planTemp.getPlanCycleBeginTime(), planTemp.getPlanCycleBeginTime().plus(1, ChronoUnit.SECONDS)});
            reqVO.setPlanCycleEndTime(new LocalDateTime[]{planTemp.getPlanCycleEndTime(), planTemp.getPlanCycleEndTime().plus(1, ChronoUnit.SECONDS)});
            reqVO.setActualBeginTime(new LocalDateTime[]{planTemp.getActualBeginTime(), planTemp.getActualBeginTime().plus(1, ChronoUnit.SECONDS)});
            reqVO.setActualEndTime(new LocalDateTime[]{planTemp.getActualEndTime(), planTemp.getActualEndTime().plus(1, ChronoUnit.SECONDS)});
            reqVO.setIsMacro(false);
            reqVO.setDescription(planTemp.getDescription());
            List<ProductPlanDO> productPlanDOS = productPlanMapper.selectList(reqVO);
            //默认时间设置null
            LocalDateTime defaultTime = LocalDateTime.of(1970, 1, 1, 8, 0);
            if (planTemp.getActualBeginTime() != null && defaultTime.equals(planTemp.getActualBeginTime())) {
                planTemp.setActualBeginTime(null);
            }
            if (planTemp.getActualEndTime() != null && defaultTime.equals(planTemp.getActualEndTime())) {
                planTemp.setActualEndTime(null);
            }
            if (planTemp.getPlanCycleBeginTime() != null && defaultTime.equals(planTemp.getPlanCycleBeginTime())) {
                planTemp.setPlanCycleBeginTime(null);
            }
            if (planTemp.getPlanCycleEndTime() != null && defaultTime.equals(planTemp.getPlanCycleEndTime())) {
                planTemp.setPlanCycleEndTime(null);
            }
            if (productPlanDOS.size() > 0) {
                planTemp.setId(productPlanDOS.get(0).getId());
                updatePlanList.add(planTemp);
            }else {
                insertPlanList.add(planTemp);
            }
        }
    }

    private ProductPlanDO buildProductPlan(DeviceVolumeRespDTO deviceVolumeRespDTO, String productCodes, String deviceCodes, String processType, DeviceProductProjectDetailRespDTO pl) {
        ProductPlanDO planTemp = new ProductPlanDO();
        planTemp.setProcessType(Integer.valueOf(processType));
        planTemp.setProjectName(pl.getName());
        planTemp.setDescription(pl.getId());
        planTemp.setPlanName(pl.getPlanDetailName());
        planTemp.setProductCodes(productCodes);
        planTemp.setProductCodes(deviceCodes);
        planTemp.setPlannedOutput(StringUtils.isNotBlank(deviceVolumeRespDTO.getPlanVolumeTypeValue())?deviceVolumeRespDTO.getPlanVolumeTypeValue():"0");
        planTemp.setFinish(StringUtils.isNotBlank(deviceVolumeRespDTO.getFeedbackVolumeTypeValue())?deviceVolumeRespDTO.getFeedbackVolumeTypeValue():"0");
        planTemp.setToFinish(StringUtils.isNotBlank(deviceVolumeRespDTO.getLeftVolumeTypeValue())?deviceVolumeRespDTO.getLeftVolumeTypeValue():"0");
        String quantityType = null;
        planTemp.setPlanCycle(pl.getCycle());
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
        LocalDateTime start = Optional.of(pl.getStartTime())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        LocalDateTime end = Optional.of(pl.getEndTime())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        planTemp.setPlanCycleBeginTime(start);
        planTemp.setPlanCycleEndTime(end);
        LocalDateTime actualStart = Optional.of(pl.getRespStartTime())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        LocalDateTime actualEnd = Optional.of(pl.getRespEndTime())
                .map(t -> LocalDateTimeUtil.of(t,  zoneId))
                .orElse(LocalDateTime.now(zoneId));
        planTemp.setActualBeginTime(actualStart);
        planTemp.setActualEndTime(actualEnd);
        planTemp.setCreateTime(LocalDateTime.now());
        planTemp.setUpdateTime(LocalDateTime.now());
        //时间进度
        BigDecimal timeProcess = BigDecimal.ZERO;
        //生产进度
        BigDecimal planProcess = BigDecimal.ZERO;
        quantityType = pl.getMainVolumeFlag();
        if (StringUtils.isNotBlank(deviceVolumeRespDTO.getPlanVolumeTypeValue())) {
            quantityType = deviceVolumeRespDTO.getVolume();
            //计算时间进度 与 生产进度
            planProcess = new BigDecimal(planTemp.getPlannedOutput()).compareTo(BigDecimal.ZERO)<=0?BigDecimal.ZERO:new BigDecimal(planTemp.getFinish()).multiply(BigDecimal.valueOf(100)).divide(new BigDecimal(planTemp.getPlannedOutput()), 2, RoundingMode.HALF_UP);
            long now = LocalDateTimeUtil.between(planTemp.getPlanCycleBeginTime(), LocalDateTime.now()).getSeconds();
            long all = LocalDateTimeUtil.between(planTemp.getPlanCycleBeginTime(), planTemp.getPlanCycleEndTime()).getSeconds();
            timeProcess = all<=0?BigDecimal.ZERO:new BigDecimal(now).multiply(BigDecimal.valueOf(100)).divide(new BigDecimal(all), 2, RoundingMode.HALF_UP);
            if (now > all) {
                timeProcess = BigDecimal.valueOf(100);
            }
        }
        //物量类型
        QuantityTypeDO quantityTypeDO = quantityTypeMapper.selectOne(QuantityTypeDO::getVolume, quantityType);
        if (quantityTypeDO != null) {
            planTemp.setQuantityType(Math.toIntExact(quantityTypeDO.getId()));
        }else {
            QuantityTypeDO insert = new QuantityTypeDO();
            if (StringUtils.isNotBlank(deviceVolumeRespDTO.getPlanVolumeTypeValue())){
                insert.setVolume(deviceVolumeRespDTO.getVolume());
                insert.setVolumeUnit(deviceVolumeRespDTO.getVolumeUnit());
                insert.setVolumeType(deviceVolumeRespDTO.getVolumeType());
                quantityTypeMapper.insert(insert);
            }else {
                if(quantityType != null){
                    insert.setVolume(quantityType);
                    quantityTypeMapper.insert(insert);
                }
                return null;
            }
            if(insert.getId() != null){
                planTemp.setQuantityType(Math.toIntExact(insert.getId()));
            }
        }
        planTemp.setProductProgress(planProcess.toString());
        planTemp.setTimeProgress(timeProcess.toString());
        return planTemp;
    }

    private List<DeviceProductProjectDetailRespDTO> objectAllProjectDetail(DeviceProductProjectDetailReqDTO detailReqDTO) {
        List<DeviceProductProjectDetailRespDTO> result = new ArrayList<>();
        String post = HttpRequest.post(projectDetailUrl)
                .contentType(ContentType.JSON.getValue())
                .body(JSON.toJSONString(detailReqDTO))
                .timeout(2000)
                .execute()
                .body();
        String data = JSONUtil.parseObj(JSONUtil.parseObj(post).get("data").toString()).get("list").toString();
        List<Object> dataValue = JSONArray.parseArray(data);
        for (Object object : dataValue) {
            DeviceProductProjectDetailRespDTO ret = JsonUtils.parseObject(object.toString(), DeviceProductProjectDetailRespDTO.class);
            result.add(ret);
        }
        return result;
    }

    private List<DeviceProductProcessRespDTO> objectAllProcess() {
        List<DeviceProductProcessRespDTO> result = new ArrayList<>();
        String get = HttpRequest.get(processUrl)
                .contentType(ContentType.JSON.getValue())
                .timeout(2000)
                .execute()
                .body();
        String data = JSONUtil.parseObj(get).get("data").toString();
        List<Object> dataValue = JSONArray.parseArray(data);
        for (Object object : dataValue) {
            DeviceProductProcessRespDTO ret = JsonUtils.parseObject(object.toString(), DeviceProductProcessRespDTO.class);
            result.add(ret);
        }
        return result;
    }

//    private void objectAllProject() {
//        List<Map<String, Object>> result = new ArrayList<>();
//        String get = HttpRequest.get(projectUrl.concat("?time=").concat(time).concat("&endTime=").concat(endTime))
//                .contentType(ContentType.JSON.getValue())
//                .timeout(2000)
//                .execute()
//                .body();
//        String data = JSONUtil.parseObj(get).get("data").toString();
//        List<Object> dataValue = JSONArray.parseArray(data);
//        for (Object object : dataValue) {
//            Map <String,Object> ret = (Map<String, Object>) object;//取出list里面的值转为map
//            result.add(ret);
//        }
//    }

    @Override
    public List<ProcessTypeRespVO> getProcessTypeList() {
        List<ProcessTypeRespVO> result = productPlanMapper.getProcessTypeList();
        DictDataReqDTO dictDataReqDTO=new DictDataReqDTO();
        dictDataReqDTO.setDictType(DictTypeConstants.PROCESS_TYPE);
        CommonResult<List<DictDataRespDTO>> dict = dictDataApi.getDictList(dictDataReqDTO);
        List<DictDataRespDTO> checkedData = dict.getCheckedData();
        if (result.size() > 0) {
            for (ProcessTypeRespVO processTypeRespVO : result) {
                List<DictDataRespDTO> collect = checkedData.stream().filter(a -> processTypeRespVO.getValue().equals(Integer.valueOf(a.getValue()))).collect(Collectors.toList());
                if (collect.size() > 0) {
                    processTypeRespVO.setName(collect.get(0).getLabel());
                }
            }
        }
        return result;
    }

    @Override
    public ProductPlanCountRespVO productionDispatch(Integer processType, boolean isMacro) {
        return productPlanMapper.productionDispatch(processType, isMacro);
    }

    @Override
    public List<ProductPlanCountRespVO> productionDispatchSix(Integer processType, boolean isMacro) {
        List<ProductPlanCountRespVO> respVOS = new ArrayList<>();
        List<ProductPlanCountRespVO> productPlanCountRespVOS = productPlanMapper.productionDispatchSix(processType, isMacro);
        //获取维度
        List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(DateTypeEnum.MONTH.getValue(), 3, DateUtil.format(DateUtil.offset(new Date(), DateField.MONTH, -5), "yyyy-MM-dd HH:mm:ss"), DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
        if (dateListByType.size() > 0) {
            for (Map<String, String> timeMap : dateListByType) {
                ProductPlanCountRespVO temp = new ProductPlanCountRespVO();
                SimpleDateFormat yearMonth = new SimpleDateFormat("yy-MM");
                SimpleDateFormat all = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String start = null;
                try {
                    start = yearMonth.format(all.parse(timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME)));
                } catch (ParseException e) {
                    throw new ServiceException(300, "转换时间失败！");
                }
                String finalStart = start;
                List<ProductPlanCountRespVO> collect = new ArrayList<>();
                if (productPlanCountRespVOS.size() > 0) {
                    collect = productPlanCountRespVOS.stream().filter(productPlanCountRespVO -> productPlanCountRespVO.getTime().equals(finalStart)).collect(Collectors.toList());
                }
                if (collect.size() > 0) {
                    temp = collect.get(0);
                } else {
                    temp.setFinishRate(new BigDecimal("0"));
                    temp.setTotal(new BigDecimal("0"));
                    temp.setFinish(new BigDecimal("0"));
                    temp.setNotFinish(new BigDecimal("0"));
                    temp.setTime(start);
                }
                respVOS.add(temp);
            }
        }
        return respVOS;
    }

    @Override
    public BigDecimal completedThisYear(Integer processType) {
        return productPlanMapper.completedThisYear(processType);
    }

    @Override
    public BigDecimal completedThisMonth(Integer processType) {
        return productPlanMapper.completedThisMonth(processType);
    }

    @Override
    public BigDecimal completedThisWeek(Integer processType) {
        return productPlanMapper.completedThisWeek(processType);
    }

    @Override
    public ProductPlanCountRespVO getThisWeekProcessProgress(Integer processType) {
        return productPlanMapper.getThisWeekProcessProgress(processType);
    }

    @Override
    public List<ProductPlanCountTempRespVO> getWeekVolumeRate(Integer processType) {
        return productPlanMapper.getWeekVolumeRate(processType);
    }

}
