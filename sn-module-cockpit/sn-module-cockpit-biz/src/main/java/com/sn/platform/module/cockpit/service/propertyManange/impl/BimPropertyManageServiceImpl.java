package com.sn.platform.module.cockpit.service.propertyManange.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.BimPageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceSubSystemRespDTO;
import com.sn.platform.module.assets.api.product.ProductApi;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.building.api.meeting.MeetingApi;
import com.sn.platform.module.building.api.storage.StoreBillDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.BimProcessDataUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req.PersonnelComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountChildrenDeviceRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountDeviceStatusRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.FinishRateRespVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.DeviceTypeEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.cockpit.service.propertyManange.BimPropertyManageService;
import com.sn.platform.module.maintenance.api.repairorder.RepairOrderApi;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.CountOrderStatusReqDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.CountOrderStatusRespDTO;
import com.sn.platform.module.maintenance.api.repairorder.dto.resp.OrderCompletedRateRespDTO;
import com.sn.platform.module.maintenance.api.templateorder.TemplateOrderApi;
import com.sn.platform.module.maintenance.enums.MaintenanceTypeEnum;
import com.sn.platform.module.security.api.parking.ParkingReportApi;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmBimRecordRtspDTO;
import com.sn.platform.module.security.api.security.dto.DeviceAlarmReqDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

@Slf4j
@Service
public class BimPropertyManageServiceImpl implements BimPropertyManageService {

    @Resource
    private BimProcessDataUtil bimProcessDataUtil;

    @Resource
    private DeviceOverviewApi deviceOverviewApi;

    @Resource
    private SecurityApi securityApi;

    @Resource
    private ParkingReportApi parkingReportApi;

    @Resource
    private PersonnelAccessReportApi personnelAccessReportApi;

    @Resource
    private SpaceApi spaceApi;

    @Resource
    private RepairOrderApi repairOrderApi;

    @Resource
    private TemplateOrderApi templateOrderApi;

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private MeetingApi meetingApi;

    @Resource
    private ProductApi productApi;

    @Resource
    private BimConvenientPassageService bimConvenientPassageService;

    @Override
    public List<Map<String, Object>> countComeGoByDay(ComeGoByHourReqVO reqVO) {
        //获取时间间隔
        List<LocalDateTime[]> dateRangeList;
        String dateFormat;
        if (DateIntervalEnum.HOUR.getInterval().equals(reqVO.getInterval())){
            //当天，按小时划分
            LocalDateTime[] today = LocalDateTimeUtils.today();
            dateRangeList = LocalDateTimeUtils.getDateRangeList(today[0],today[1],DateIntervalEnum.HOUR);
            dateFormat = "HH";
        } else if (DateIntervalEnum.DAY.getInterval().equals(reqVO.getInterval())) {
            //本月，按天划分
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            dateRangeList = LocalDateTimeUtils.getDateRangeList(month[0],month[1],DateIntervalEnum.DAY);
            dateFormat = "dd";
        } else if (DateIntervalEnum.MONTH.getInterval().equals(reqVO.getInterval())) {
            //本年，按月划分
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            dateRangeList = LocalDateTimeUtils.getDateRangeList(year[0], year[1],DateIntervalEnum.MONTH);
            dateFormat = "MM";
        }else{
            return Collections.emptyList();
        }

        List<String> deviceIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(reqVO.getExitDeviceIds()) && StrUtil.isNotBlank(reqVO.getEnterDeviceIds())){
            List<String> exitDeviceIdList = Arrays.asList(reqVO.getExitDeviceIds().split(","));
            List<String> enterDeviceIdList = Arrays.asList(reqVO.getEnterDeviceIds().split(","));
            deviceIdList.addAll(exitDeviceIdList);
            deviceIdList.addAll(enterDeviceIdList);
        }

        //通行类型处理
        Integer accessType = bimProcessDataUtil.convertAccessType(reqVO.getType());
        //封装查询对象
        CountParkIntervalReqDTO reqDTO = CountParkIntervalReqDTO.builder()
                .dateRangeList(dateRangeList)
                .accessType(accessType)
                .deviceIdList(CollUtil.isNotEmpty(deviceIdList) ? deviceIdList : null)
                .dateFormat(dateFormat).build();
        //查询
        List<ComeGoIntervalRespDTO> countList = parkingReportApi.countParkInterval(reqDTO).getCheckedData();
        //数据处理
        if (CollUtil.isEmpty(countList)) {
            return Collections.emptyList();
        }
        return countList.stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put(e.getLabel(), e.getValue());
            return map;
        }).toList();
    }

    @Override
    public List<Map<String, Object>> personnelCountComeGoByDay(PersonnelComeGoByDayReqVO reqVO) {
        //请求对象准备
        ComeGoByDayReqVO comeGoByDayReqVO = ComeGoByDayReqVO.builder()
                .startTime(reqVO.getStartTime())
                .endTime(reqVO.getEndTime())
                .type(reqVO.getType())
                .deviceLocationCode(reqVO.getDeviceLocationCode()).build();
        return bimConvenientPassageService.countComeGoByDay(comeGoByDayReqVO);
    }

    @Override
    public String findMixStorageList(BaseCountDTO countDTO) {
        List<StoreBillDTO> checkedData = meetingApi.getTodayStorageList().getCheckedData();
        return JSONUtil.toJsonStr(checkedData);
    }

    @Override
    public PageModel<EstateAccessControl> accessControlList(PageModel<?> pageModel) {
        PageResult<PersonnelAccessPageRespDTO> pageResult = personnelAccessReportApi
                .getPersonnelPageDESC(pageModel.getPageNum(), pageModel.getPageSize()).getCheckedData();
        //响应数据处理
        PageModel<EstateAccessControl> result = new PageModel<>();
        result.setPageNum(pageModel.getPageNum());
        result.setPageSize(pageModel.getPageSize());
        result.setData(Lists.newArrayList());
        result.setRecordsTotal(0);
        if (CollUtil.isNotEmpty(pageResult.getList())){
            List<EstateAccessControl> resultList = pageResult.getList().stream().map(
                    dto -> {
                        EstateAccessControl resp = new EstateAccessControl();
                        resp.setName(dto.getDeviceName());
                        resp.setPassType(1);
                        if (PersonnelTypeEnum.PARK_PERSONNEL.getCode().equals(dto.getPersonnelType())) {
                            resp.setRecognitionType(1);
                        } else if (PersonnelTypeEnum.VISITOR.getCode().equals(dto.getPersonnelType())) {
                            resp.setRecognitionType(2);
                        } else {
                            resp.setRecognitionType(5);
                        }
                        //通行时间:时间戳->时间字符串
                        Instant instant = Instant.ofEpochMilli(dto.getAccessTime());
                        ZoneId zoneId = ZoneId.of("Asia/Shanghai");
                        LocalDateTime accessTime = instant.atZone(zoneId).toLocalDateTime();
                        resp.setPassTime(accessTime);
                        return resp;
                    }
            ).toList();
            result.setData(resultList);
            result.setRecordsTotal(resultList.size());
        }
        return result;
    }

    @Override
    public String countLocationByMonth(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createMonth(list));
    }

    @Override
    public String meetingRoomList(PageModel<?> pageModel) {
        return generatePageResponse(Lists.newArrayList());
    }

    @Override
    public String findRoomProportion() {
        return generateSuccessResponse(new RoomProportionVO());
    }

    @Override
    public Map<String,FinishRateRespVO> finishRateByDeviceLocationId(String deviceLocationCode) {
        Map<String,FinishRateRespVO> resultMap = new HashMap<>();
        String fjCode = "F";
        String dkCode = "D";
        String allCode = "1";
        //房建
        FinishRateRespVO fjRespVO = getFinishRate(fjCode);
        //洞库
        FinishRateRespVO dkRespVO = getFinishRate(dkCode);
        //全部
        FinishRateRespVO allRespVO = getFinishRate(allCode);
        //判断响应返回
        if (allCode.equals(deviceLocationCode)) {
            resultMap.put(allCode,allRespVO);
            resultMap.put(fjCode,fjRespVO);
            resultMap.put(dkCode,dkRespVO);
        }else if (fjCode.equals(deviceLocationCode)) {
            resultMap.put(fjCode,fjRespVO);
        }else if (dkCode.equals(deviceLocationCode)) {
            resultMap.put(dkCode,dkRespVO);
        }
        return resultMap;
    }

    @Override
    public String countDeviceStatusRate(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createDay(mapToJson(countDTO), list));
    }

    @Override
    public List<Map<String, Object>> countOrderFinishRateByDay(Integer interval, Integer orderType) {
        //1、日期处理及返回集合数据预处理
        LocalDateTime startTime;
        LocalDateTime endTime;
        String dateFormat;
        List<OrderCompletedRateRespDTO> resultList;
        if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
            //当天，按小时
            LocalDateTime[] today = LocalDateTimeUtils.today();
            startTime = today[0];
            endTime = today[1];
            dateFormat = "HH";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            //本月，按天
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            startTime = month[0];
            endTime = month[1];
            dateFormat = "dd";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            //本年，按月
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            startTime = year[0];
            endTime = year[1];
            dateFormat = "MM";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else {
            throw exception("维修工单统计-统计维度不合法！");
        }
        //2、封装请求对象
        CountOrderStatusReqDTO reqDTO = CountOrderStatusReqDTO.builder()
                .startTime(startTime)
                .endTime(endTime)
                .dateFormat(dateFormat).build();
        //3、查询
        List<OrderCompletedRateRespDTO> rateList;
        if (orderType == 1){
            rateList = templateOrderApi.countRateByDay(reqDTO).getCheckedData();
        } else {
            rateList = repairOrderApi.countRateByDay(reqDTO).getCheckedData();
        }
        //4、数据处理
        if (CollUtil.isNotEmpty(rateList)) {
            //转成map
            Map<String, BigDecimal> respMap = rateList.stream().collect(
                    Collectors.toMap(
                            OrderCompletedRateRespDTO::getLabel,
                            OrderCompletedRateRespDTO::getRate,
                            (oldValue, newValue) -> oldValue  // 如果重复，保留旧值
                    )
            );
            //匹配
            resultList.forEach(result -> {
                if (respMap.containsKey(result.getLabel())) {
                    BigDecimal count = respMap.get(result.getLabel());
                    result.setRate(count);
                }
            });
        }
        //5、响应数据处理
        return resultList.stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put(e.getLabel(), e.getRate());
            return map;
        }).toList();
    }

    @Override
    public List<Map<String, Object>> countFinishRateByDay(Integer interval) {
        //1、日期处理及返回集合数据预处理
        LocalDateTime startTime;
        LocalDateTime endTime;
        String dateFormat;
        List<OrderCompletedRateRespDTO> resultList;
        if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
            //当天，按小时
            LocalDateTime[] today = LocalDateTimeUtils.today();
            startTime = today[0];
            endTime = today[1];
            dateFormat = "HH";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            //本月，按天
            LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
            startTime = month[0];
            endTime = month[1];
            dateFormat = "dd";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            //本年，按月
            LocalDateTime[] year = LocalDateTimeUtils.thisYear();
            startTime = year[0];
            endTime = year[1];
            dateFormat = "MM";
            List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, interval);
            resultList = dateRangeList.stream().map(date -> {
                LocalDateTime item = date[0];
                String itemFormat = item.format(DateTimeFormatter.ofPattern(dateFormat));
                return OrderCompletedRateRespDTO.builder()
                        .label(itemFormat)
                        .rate(BigDecimal.ZERO).build();
            }).toList();
        }else {
            throw exception("维修工单统计-统计维度不合法！");
        }

        //2、封装请求对象
        CountOrderStatusReqDTO reqDTO = CountOrderStatusReqDTO.builder()
                .startTime(startTime)
                .endTime(endTime)
                .dateFormat(dateFormat).build();
        //3、查询
        List<OrderCompletedRateRespDTO> rateList = repairOrderApi.countRateByDay(reqDTO).getCheckedData();

        //4、数据处理
        if (CollUtil.isNotEmpty(rateList)) {
            //转成map
            Map<String, BigDecimal> respMap = rateList.stream().collect(
                    Collectors.toMap(
                            OrderCompletedRateRespDTO::getLabel,
                            OrderCompletedRateRespDTO::getRate,
                            (oldValue, newValue) -> oldValue // 如果重复，保留旧值
                    )
            );
            //匹配
            resultList.forEach(result -> {
                if (respMap.containsKey(result.getLabel())) {
                    BigDecimal count = respMap.get(result.getLabel());
                    result.setRate(count);
                }
            });
        }
        //5、响应数据格式处理
        return resultList.stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put(e.getLabel(), e.getRate());
            return map;
        }).toList();
    }

    @Override
    public CountDeviceStatusRespVO countAllRunStatus(String deviceLocationCode) {
        //租户处理
        Long tenantId = null;
        if(! "1".equals(deviceLocationCode)){
            //查询
            SpaceRespDTO space = spaceApi.getSpaceByCodeIgnoreTenant(deviceLocationCode).getCheckedData();
            if (ObjectUtil.isNotNull(space)){
                tenantId = space.getTenantId();
            }
        }
        //执行查询
        DeviceStatisticsRespDTO statisticsRespDTO = deviceApi.countDeviceStatusSpecifiedTenant(tenantId).getCheckedData();
        CountDeviceStatusRespVO respVO = CountDeviceStatusRespVO.of();
        Optional.ofNullable(statisticsRespDTO.getOnline()).ifPresent(respVO::setOnline);
        Optional.ofNullable(statisticsRespDTO.getOffline()).ifPresent(respVO::setOffline);
        Optional.ofNullable(statisticsRespDTO.getTotal()).ifPresent(respVO::setTotal);
        return respVO;
    }

    @Override
    public String alarmList(DeviceAlarmVO vo, PageModel<DeviceAlarmVO> pageModel) {
        DeviceAlarmReqDTO dto = buildDeviceAlarmReqDTO(vo, pageModel);
        // 仅查询未确认的
        if("消防系统".equals(vo.getCategoryName())){
            dto.setStatus(0);
        }
        CommonResult<BimPageResult<AlarmBimRecordRtspDTO>> result = securityApi.getAlarmRecordPage(dto);
        return processResult(result);
    }

    @Override
    public String countDeviceOnlineRate(String categoryCode, String deviceLocationCode) {
        List<ProductRespDTO> productRespDTOS = productApi.getProductByCategoryCode(categoryCode).getCheckedData();
        List<String> deviceTypeCodes = productRespDTOS.stream().map(ProductRespDTO::getProductCode).toList();
        return generateDeviceOnlineStatusResponse(deviceTypeCodes, deviceLocationCode);
    }

    @Override
    public List<CountChildrenDeviceRespVO> countChildrenDevice(String deviceLocationCode) {
        //响应处理
        List<CountChildrenDeviceRespVO> resultList = new ArrayList<>();
        //房建
        String fjCode = "F";
        String dkCode = "D";
        SpaceRespDTO fjSpace = spaceApi.getSpaceByCodeIgnoreTenant(fjCode).getCheckedData();
        Long fjTenantId = null;
        if (ObjectUtil.isNotNull(fjSpace)){
            fjTenantId = fjSpace.getTenantId();
        }
        DeviceStatisticsRespDTO fjRespDTO = deviceApi.countDeviceStatusSpecifiedTenant(fjTenantId).getCheckedData();
        //洞库
        SpaceRespDTO dkSpace = spaceApi.getSpaceByCodeIgnoreTenant(dkCode).getCheckedData();
        Long dkTenantId = null;
        if (ObjectUtil.isNotNull(dkSpace)){
            dkTenantId = dkSpace.getTenantId();
        }
        DeviceStatisticsRespDTO dkRespDTO = deviceApi.countDeviceStatusSpecifiedTenant(dkTenantId).getCheckedData();
        //房建响应对象
        CountChildrenDeviceRespVO fjRespVO = CountChildrenDeviceRespVO.of(fjCode);
        if (ObjectUtil.isNotNull(fjRespDTO) && ObjectUtil.isNotNull(fjRespDTO.getTotal())){
            fjRespVO.setCount(fjRespDTO.getTotal());
        }
        //洞库响应对象
        CountChildrenDeviceRespVO dkRespVO = CountChildrenDeviceRespVO.of(dkCode);
        if (ObjectUtil.isNotNull(dkRespDTO) && ObjectUtil.isNotNull(dkRespDTO.getTotal())){
            dkRespVO.setCount(dkRespDTO.getTotal());
        }
        if (StringUtils.isBlank(deviceLocationCode) || "1".equals(deviceLocationCode)){
            //查房建和洞库
            resultList.add(fjRespVO);
            resultList.add(dkRespVO);
        }else if (fjCode.equals(deviceLocationCode)){
            //房建
            resultList.add(fjRespVO);
        }else if (dkCode.equals(deviceLocationCode)){
            //洞库
            resultList.add(dkRespVO);
        }
        return resultList;
    }

    /**
     * 获取报修工单总数、完成数、未完成数
     * 如果传"1"则查全部;如果传"F"则查房建;如果传”D“则查洞库
     * @param deviceLocationCode 空间编码
     * @return 统计结果
     */
    private FinishRateRespVO getFinishRate(String deviceLocationCode){
        Long tenantId = null;
        if(! "1".equals(deviceLocationCode)){
            //查询
            SpaceRespDTO space = spaceApi.getSpaceByCodeIgnoreTenant(deviceLocationCode).getCheckedData();
            if (ObjectUtil.isNotNull(space)){
                tenantId = space.getTenantId();
            }
        }
        //请求数据准备
        CountOrderStatusReqDTO reqDTO = CountOrderStatusReqDTO.builder()
                .tenantId(tenantId)
                .type(MaintenanceTypeEnum.REPAIR.getCode()).build();
        //执行查询
        CountOrderStatusRespDTO statusRespDTO = repairOrderApi.countOderStatus(reqDTO).getCheckedData();
        //响应数据处理
        FinishRateRespVO result = FinishRateRespVO.of();
        Optional.of(statusRespDTO.getProcessedTotal()).ifPresent(result::setFinished);
        Optional.of(statusRespDTO.getPendingTotal()).ifPresent(result::setUnfinished);
        Optional.of(statusRespDTO.getSumTotal()).ifPresent(result::setTotal);
        return result;
    }

    @Override
    public DeviceStatisticsRespDTO countDeviceStatusSpecifiedTenant(String deviceLocationCode) {
        String tenantId = TenantMeanEnum.getTenantIdByCode(deviceLocationCode);
        return deviceApi.countDeviceStatusSpecifiedTenant(Long.valueOf(tenantId)).getCheckedData();
    }

    @Override
    public String countSubSystemDevice() {
        List<DeviceSubSystemRespDTO> resultList = deviceApi.countSubSystemDevice().getCheckedData();
        return generateSuccessResponse(resultList);
    }

    // 假数据方法，用于生成未开发的接口数据

    private List<Map<String, Object>> generateSampleData() {
        List<Map<String, Object>> list = Lists.newArrayList();
        Map<String, Object> map = new HashMap<>();
        map.put("total", 1096.0);
        map.put("data", 7);
        list.add(map);

        Map<String, Object> map1 = new HashMap<>();
        map1.put("total", 1516.0);
        map1.put("data", 8);
        list.add(map1);

        Map<String, Object> map2 = new HashMap<>();
        map2.put("total", 4085.0);
        map2.put("data", 9);
        list.add(map2);
        return list;
    }

    private Map<String, Object> mapToJson(BaseCountDTO countDTO) {
        return JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class);
    }

    private Map<String, DeviceRepairVO> generateRepairData() {
        Map<String, DeviceRepairVO> map = new HashMap<>();
        String[] locationCodes = new String[]{"1", "F", "D"};
        for (String locationCode : locationCodes) {
            map.put(locationCode, new DeviceRepairVO());
        }
        return map;
    }

    private <T> String generatePageResponse(List<T> list) {
        PageModel<T> pageModel = new PageModel<>();
        pageModel.setData(list);
        pageModel.setRecordsTotal(list.size());
        return JSONUtil.toJsonStr(pageModel);
    }

    private String generateSuccessResponse(Object data) {
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg(data);

        // 创建 JSONConfig 并设置日期格式
        JSONConfig config = JSONConfig.create()
                .setDateFormat("yyyy-MM-dd HH:mm:ss");

        return JSONUtil.toJsonStr(vo, config);
    }

    private DeviceAlarmReqDTO buildDeviceAlarmReqDTO(DeviceAlarmVO vo, PageModel<DeviceAlarmVO> pageModel) {
        return DeviceAlarmReqDTO.builder()
                .alarmType(AlarmTypeEnum.getValueByCode(vo.getAlarmType()))
                .alarmLevel(vo.getAlarmLevel())
                .startTime(vo.getStartTime())
                .endTime(vo.getEndTime())
                .categoryName(vo.getCategoryName())
                .status(vo.getStatus())
                .pageNum(pageModel.getPageNum())
                .pageSize(pageModel.getPageSize())
                .build();
    }

    private String processResult(CommonResult<BimPageResult<AlarmBimRecordRtspDTO>> result) {
        if (result != null && result.getCode() == 0) {
            BimPageResult<AlarmBimRecordRtspDTO> data = result.getData();
            List<AlarmBimRecordRtspDTO> dataList = data.getData();
            dataList.forEach(rtspDTO -> {
                        rtspDTO.setAlarmType(AlarmTypeEnum.getAlarmNameByValue(rtspDTO.getAlarmType()));
                    }
            );
            return generateSuccessResponse(data);
        } else {
            return generateErrorResponse("查询异常");
        }
    }

    private String generateErrorResponse(String message) {
        BimResultVO resultVO = new BimResultVO();
        resultVO.setCode("300");
        resultVO.setMsg(message);
        return JSONUtil.toJsonStr(resultVO);
    }

    private String generateDeviceOnlineStatusResponse(List<String> deviceTypeCodeList, String deviceLocationCode) {
        deviceLocationCode = TenantMeanEnum.getTenantIdByCode(deviceLocationCode);
        CommonResult<List<DeviceBimStatusDTO>> result = deviceOverviewApi.countDeviceRunStatusByDeviceTypes(deviceLocationCode, deviceTypeCodeList);
        if (result != null && result.getCode() == 0) {
            return generateSuccessResponse(result.getData());
        } else {
            return generateErrorResponse("查询异常");
        }
    }
}
