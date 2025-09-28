package com.sn.platform.module.maintenance.controller.api.templateorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceCategoryDTO;
import com.sn.platform.module.maintenance.api.order.dto.DeviceTypeOrderCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderCountDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderDayCountRespDTO;
import com.sn.platform.module.maintenance.api.order.dto.OrderMonthCountRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.RepairDeviceCountDTO;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import com.sn.platform.module.maintenance.dal.mysql.templateorder.TemplateOrderMapper;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.maintenance.service.repairorder.bo.RepairOrderCountReqBO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author LLD
 * @date 2024/12/2
 */
@RestController
@Validated
@Slf4j
public class TemplateOrderApiImpl implements TemplateOrderApi {

    private final TemplateOrderMapper templateOrderMapper;
    @Resource
    private DeviceApi deviceApi;

    public TemplateOrderApiImpl(TemplateOrderMapper templateOrderMapper) {
        this.templateOrderMapper = templateOrderMapper;
    }

    @Override
    @TenantIgnore
    public CommonResult<OrderCountDTO> countFinishRate(BaseCountDTO countDTO) {
        return success(templateOrderMapper.countFinishRate(countDTO));
    }

    @Override
    public CommonResult<List<OrderMonthCountRespDTO>> countByMonth(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(templateOrderMapper.countByMonth(countDTO));
    }

    @Override
    public CommonResult<List<OrderDayCountRespDTO>> countByDay(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(templateOrderMapper.countByDay(countDTO));
    }

    @Override
    public CommonResult<List<DeviceTypeOrderCountRespDTO>> countByDeviceTypeRank(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        List<RepairDeviceCountDTO> patrolOrderDevice = templateOrderMapper.countPatrolOrderDevice(countDTO);
        List<Long> deviceIds = patrolOrderDevice.stream().map(RepairDeviceCountDTO::getDeviceId).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(deviceIds)) {
            return success(Lists.newArrayList());
        }
        //查询工单 -> deviceId -> count
        Map<Long, Integer> parrolCountMap  = patrolOrderDevice.stream().collect(Collectors.toMap(RepairDeviceCountDTO::getDeviceId, RepairDeviceCountDTO::getCount));
        //分批去 assets 库查 deviceId -> categoryName
        List<DeviceCategoryDTO> deviceCategoryDTOS = Lists.partition(deviceIds, 50).stream().map(s -> this.listDeviceCategory(countDTO.getSystemCategoryName(), deviceIds)).flatMap(Collection::stream).toList();
        Map<Long, String> deviceCategoryMap  = deviceCategoryDTOS.stream().collect(Collectors.toMap(DeviceCategoryDTO::getDeviceId, DeviceCategoryDTO::getCategoryName));
        //聚合：categoryName -> totalCount
        Map<String, Integer> categoryCountMap = new HashMap<>();
        for (Map.Entry<Long, Integer> entry : parrolCountMap.entrySet()) {
            Long deviceId = entry.getKey();
            Integer count = entry.getValue();
            String category = deviceCategoryMap.getOrDefault(deviceId, "其它");
            categoryCountMap.merge(category, count, Integer::sum);
        }
        return success(categoryCountMap.entrySet().stream()
                .map(entry -> DeviceTypeOrderCountRespDTO.of(entry.getKey(), entry.getValue()))
                .sorted((o1, o2) -> o2.getCount().compareTo(o1.getCount()))
                .collect(Collectors.toList()));
    }
    private List<DeviceCategoryDTO> listDeviceCategory(List<String> systemCategoryName, List<Long> deviceIds) {
        CommonResult<List<DeviceCategoryDTO>> listCommonResult = deviceApi.deviceCategory(deviceIds, systemCategoryName);
        if (!listCommonResult.isSuccess()) {
            log.error("获取设备类别失败{}",listCommonResult.getMsg());
            throw new ServiceException(GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR);
        }
        return listCommonResult.getData();
    }

    @Override
    public CommonResult<List<OrderCompletedRateRespDTO>> countRateByDay(CountOrderStatusReqDTO reqDTO) {
        //构建请求对象
        String value = MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue();
        RepairOrderCountReqBO reqBO = RepairOrderCountReqBO.builder().status(value).build();
        Optional.of(reqDTO.getStartTime()).ifPresent(reqBO::setStartTime);
        Optional.of(reqDTO.getEndTime()).ifPresent(reqBO::setEndTime);
        //调用查询
        List<OrderCompletedRateRespDTO> resultList = templateOrderMapper.countRateByDay(reqBO);
        if (CollUtil.isEmpty(resultList)) {
            return success(List.of());
        }
        resultList.forEach(e -> {
            //日期截取
            String label = e.getLabel();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND);
            LocalDateTime labelTime = LocalDateTime.parse(label, formatter);
            String newLabel = labelTime.format(DateTimeFormatter.ofPattern(reqDTO.getDateFormat()));
            e.setLabel(newLabel);
        });
        return success(resultList);
    }

    @Override
    public CommonResult<List<OrderDayCountRespDTO>> countByInterval(BaseCountDTO countDTO) {
        if(ObjectUtil.isNotNull(countDTO.getTenantId())){
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(countDTO.getTenantId());
        }else {
            TenantContextHolder.setIgnore(true);
        }
        return success(templateOrderMapper.countByInterval(countDTO));
    }
}
