package com.sn.platform.module.cockpit.service.convenientPassage.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.enums.ParkingGateConfigEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.BimProcessDataUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ComeGo;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EstateVisitorRegisterRecord;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.PageModel;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CarportStateRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CountByPassTypeRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.ParkingComeGoStatisticsRespVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.security.api.appointment.VisitorAppointmentReportApi;
import com.sn.platform.module.security.api.appointment.req.VisitorAppointmentPageReqDTO;
import com.sn.platform.module.security.api.appointment.resp.VisitorAppointmentPageRespDTO;
import com.sn.platform.module.security.api.parking.ParkingReportApi;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.parking.dto.req.ParkingRecordPageReqDTO;
import com.sn.platform.module.security.api.parking.dto.resp.*;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmChartRespDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;
import com.sn.platform.module.security.api.visitrecord.VisitRecordReportApi;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: bim-便捷通行分析 Service 接口实现类
 * @date 2025/1/3
 */
@Service
public class BimConvenientPassageServiceImpl implements BimConvenientPassageService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private SpaceApi spaceApi;

    @Resource
    private SecurityApi securityApi;

    @Resource
    private PersonnelAccessReportApi personnelAccessReportApi;

    @Resource
    private VisitRecordReportApi visitRecordReportApi;

    @Resource
    private ParkingReportApi parkingReportApi;

    @Resource
    private VisitorAppointmentReportApi visitorAppointmentReportApi;

    @Resource
    private BimProcessDataUtil bimProcessDataUtil;

    @Override
    public ComeGoStatisticsRespDTO countComeGoStatistics(String enterDeviceIds, String exitDeviceIds) {
        // 将字符串根据逗号分隔转换为List<String>
        List<String> enterDeviceIdList = Arrays.asList(enterDeviceIds.split(","));
        List<String> exitDeviceIdList = Arrays.asList(exitDeviceIds.split(","));
        // 统计人员进出数据
        return personnelAccessReportApi.getComeGoStatisticsByDeviceIdList(enterDeviceIdList, exitDeviceIdList).getCheckedData();
    }

    @Override
    public List<Map<String, Object>> countComeGoByDay(ComeGoByDayReqVO reqVO) {
        List<Map<String, Object>> resultList = CollUtil.newArrayList();
        //根据区域code过滤设备列表
        List<String> deviceIdList = new ArrayList<>();
        if (ObjectUtil.isNotNull(reqVO)){
            if (ObjectUtil.isNotNull(reqVO.getDeviceLocationCode())){
                //根据区域编码查询设备集合
                deviceIdList = getDeviceIdList(reqVO.getDeviceLocationCode());
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            Integer accessType = bimProcessDataUtil.convertAccessType(reqVO.getType());
            //构建查询条件
            ComeGoIntervalReqDTO reqDTO = ComeGoIntervalReqDTO.builder()
                    .startTime(LocalDateTime.parse(reqVO.getStartTime(), formatter))
                    .endTime(LocalDateTime.parse(reqVO.getEndTime(), formatter))
                    .personnelType(PersonnelTypeEnum.VISITOR.getCode())
                    .interval(DateIntervalEnum.DAY.getInterval())
                    .dateFormat("dd").build();
            //通行类型
            if (ObjectUtil.isNotNull(accessType)){
                reqDTO.setAccessType(accessType);
            }
            //设备id列表
            if (CollUtil.isNotEmpty(deviceIdList)){
                reqDTO.setDeviceIdList(deviceIdList);
            }
            List<ComeGoIntervalRespDTO> countList = personnelAccessReportApi.countComeGoInterval(reqDTO).getCheckedData();
            //数据处理
            List<Long> valueList = countList.stream().map(ComeGoIntervalRespDTO::getValue).toList();
            resultList = bimProcessDataUtil.processEchartsCreateDayData(valueList);
        }
        return resultList;
    }

    @Override
    public CountByPassTypeRespVO countByPassType(String deviceLocationCode) {
        CountByPassTypeRespVO result = CountByPassTypeRespVO.of();
        //根据区域code获取空间名称
        String spaceName = null;
        if (ObjectUtil.isNotNull(deviceLocationCode)){
            SpaceRespDTO space = spaceApi.getSpaceByCodeIgnoreTenant(deviceLocationCode).getCheckedData();
            if (ObjectUtil.isNotNull(space)){
                spaceName = space.getSpaceName();
            }
        }
        //统计访客数量(目前所有访客记录都属于预约来访)
        Long count = visitRecordReportApi.countRecord(spaceName).getCheckedData();
        result.setApply(count);
        return result;
    }

    @Override
    public CarportStateRespVO countCarportState() {
        CarportStateRespVO result = CarportStateRespVO.of();
        ParkingSpaceRespDTO parkingInfo = parkingReportApi.getParkInfo().getCheckedData();
        if (ObjectUtil.isNotNull(parkingInfo)){
            result.setUsing(parkingInfo.getUsed());
            result.setIdle(parkingInfo.getRemain());
            result.setTotal(parkingInfo.getTotal());
        }
        return result;
    }

    @Override
    public ParkingComeGoStatisticsRespVO countParkComeGoStatistics() {
        ParkingComeGoStatisticsRespVO respVO = ParkingComeGoStatisticsRespVO.of();
        ParkingRecordTypeStatisticsRespDTO respDTO = parkingReportApi.countRecordByType().getCheckedData();
        if (ObjectUtil.isNotNull(respDTO)){
            respVO.setVisitorGo(respDTO.getTempGo());
            respVO.setInsiderGo(respDTO.getMonthlyGo());
            respVO.setGo(respDTO.getTotalGo());
            respVO.setVisitorCome(respDTO.getTempCome());
            respVO.setInsiderCome(respDTO.getMonthlyCome());
            respVO.setCome(respDTO.getTotalCome());
            respVO.setTotal(respDTO.getTotal());
        }
        return respVO;
    }

    @Override
    public List<Map<String, Object>> accessCountComeGoByHour(ComeGoByHourReqVO reqVO) {
        Integer accessType = bimProcessDataUtil.convertAccessType(reqVO.getType());
        //根据时间统计维度查询起止时间
        LocalDateTime[] dateTime;
        String dateFormat;
        if (DateIntervalEnum.HOUR.getInterval().equals(reqVO.getInterval())){
            //获取当天起止时间
            dateTime = LocalDateTimeUtils.today();
            dateFormat = "HH";
        } else if (DateIntervalEnum.DAY.getInterval().equals(reqVO.getInterval())) {
            //获取本月起止时间
            dateTime = LocalDateTimeUtils.thisMonth();
            dateFormat = "dd";
        } else if (DateIntervalEnum.MONTH.getInterval().equals(reqVO.getInterval())) {
            dateTime = LocalDateTimeUtils.thisYear();
            dateFormat = "MM";
        }else {
            return List.of();
        }
        List<String> deviceIdList = new ArrayList<>();

        if (StrUtil.isNotBlank(reqVO.getEnterDeviceIds()) || StrUtil.isNotBlank(reqVO.getExitDeviceIds())){
            List<String> enterDeviceList = Arrays.asList(reqVO.getEnterDeviceIds().split(","));
            List<String> exitDeviceList = Arrays.asList(reqVO.getExitDeviceIds().split(","));
            deviceIdList.addAll(enterDeviceList);
            deviceIdList.addAll(exitDeviceList);
        }

        //执行查询
        ComeGoIntervalReqDTO reqDTO = ComeGoIntervalReqDTO.builder()
                .startTime(dateTime[0])
                .endTime(dateTime[1])
                .interval(reqVO.getInterval())
                .dateFormat(dateFormat)
                .deviceIdList(CollUtil.isNotEmpty(deviceIdList) ? deviceIdList : null)
                .distinct(reqVO.getInterval().equals(DateIntervalEnum.MONTH.getInterval()))
                .build();

        //通行类型
        List<ComeGoIntervalRespDTO> thirdCountList = List.of();
        if (ObjectUtil.isNotNull(accessType)) {
            List<Integer> accessTypes = List.of(accessType, 3);
            reqDTO.setAccessTypes(accessTypes);
        } else {
            reqDTO.setAccessType(3);
            thirdCountList = personnelAccessReportApi.countComeGoInterval(reqDTO).getCheckedData();
        }
        List<ComeGoIntervalRespDTO> countList = personnelAccessReportApi.countComeGoInterval(reqDTO).getCheckedData();

        // 合并两个列表的数据
        List<ComeGoIntervalRespDTO> mergedList = mergeComeGoIntervalListStream(countList, thirdCountList);

        //数据处理
        if (CollUtil.isEmpty(mergedList)){
            return List.of();
        }

        return mergedList.stream().map(e -> {
            Map<String, Object> map = new HashMap<>();
            map.put(e.getLabel(), e.getValue());
            return map;
        }).toList();
    }


    @Override
    public List<Map<String, Object>> parkingCountComeGoByHour(ComeGoByHourReqVO reqVO) {
        //日期数据处理
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime startTime = LocalDateTime.parse(reqVO.getStartTime(), formatter);
        LocalDateTime endTime = LocalDateTime.parse(reqVO.getEndTime(), formatter);
        //获取时间范围
        List<LocalDateTime[]> dateRangeList;
        if (DateIntervalEnum.DAY.getInterval().equals(reqVO.getInterval())) {
            dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, DateIntervalEnum.DAY);
        } else if (DateIntervalEnum.MONTH.getInterval().equals(reqVO.getInterval())) {
            dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, DateIntervalEnum.MONTH);
        } else if (DateIntervalEnum.YEAR.getInterval().equals(reqVO.getInterval())) {
            dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, DateIntervalEnum.YEAR);
        } else {
            dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, DateIntervalEnum.HOUR);
        }
        //处理进出类型
        Integer accessType = bimProcessDataUtil.convertAccessType(reqVO.getType());
        CountParkIntervalReqDTO reqDTO = CountParkIntervalReqDTO.builder()
                .dateRangeList(dateRangeList).build();
        if (ObjectUtil.isNotNull(accessType)){
            reqDTO.setAccessType(accessType);
        }
        List<ComeGoIntervalRespDTO> countList = parkingReportApi.countParkInterval(reqDTO).getCheckedData();
        //数据处理
        return bimProcessDataUtil.processEchartsCreateHourComeGoData(countList);
    }

    @Override
    public PageModel<EstateVisitorRegisterRecord> visitorList(
            EstateVisitorRegisterRecord estateVisitorRegisterRecord,
            PageModel pageModel)
    {
        //组装请求对象
        VisitorAppointmentPageReqDTO reqDTO = VisitorAppointmentPageReqDTO.builder()
                .pageNo(pageModel.getPageNum())
                .pageSize(pageModel.getPageSize()).build();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND);
        //开始时间
        Optional.ofNullable(estateVisitorRegisterRecord.getStartTime())
                .ifPresent(startTimeStr -> {
                    LocalDateTime startTime = LocalDateTime.parse(startTimeStr, formatter);
                    reqDTO.setStartTime(startTime);
                });
        //结束时间
        Optional.ofNullable(estateVisitorRegisterRecord.getEndTime())
                .ifPresent(endTimeStr -> {
                    LocalDateTime endTime = LocalDateTime.parse(endTimeStr, formatter);
                    reqDTO.setEndTime(endTime);
                });
        //状态
        Optional.ofNullable(estateVisitorRegisterRecord.getPassStatus()).ifPresent(reqDTO::setState);
        //手机号码
        Optional.ofNullable(estateVisitorRegisterRecord.getPhone()).ifPresent(reqDTO::setPhone);
        //来访者姓名
        Optional.ofNullable(estateVisitorRegisterRecord.getName()).ifPresent(reqDTO::setName);
        //分页查询
        PageResult<VisitorAppointmentPageRespDTO> pageData = visitorAppointmentReportApi
                .getAppointmentPage(reqDTO).getCheckedData();
        //数据转换
        PageModel<EstateVisitorRegisterRecord> recordPageModel = new PageModel<>();
        List<VisitorAppointmentPageRespDTO> appointmentList = pageData.getList();
        List<EstateVisitorRegisterRecord> resultList = appointmentList.stream().map(
                appointment -> {
                    EstateVisitorRegisterRecord estate = new EstateVisitorRegisterRecord();
                    estate.setId(appointment.getId());
                    estate.setName(appointment.getName());
                    estate.setPhone(appointment.getPhone());
                    estate.setIdentifyNum(appointment.getCertificateCode());
                    estate.setVisitType(appointment.getState());
                    estate.setVisitName(appointment.getPassivityName());
                    estate.setVisitPhone(appointment.getPassivityPhone());
                    estate.setIsBook(1);
                    estate.setPassStatus(appointment.getState());
                    estate.setLocation(appointment.getAddress());
                    estate.setStartTime(appointment.getPassivityTime().toString());
                    estate.setEndTime(appointment.getPassivityTime().toString());
                    return estate;
                }
        ).toList();
        recordPageModel.setData(resultList);
        recordPageModel.setRecordsTotal(resultList.size());
        return recordPageModel;
    }

    @Override
    public PageModel<ComeGo> comeGoList(ComeGo comeGo, PageModel pageModel) {
        //组装请求对象
        ParkingRecordPageReqDTO pageReqDTO = ParkingRecordPageReqDTO.builder()
                .pageNo(pageModel.getPageNum())
                .pageSize(pageModel.getPageSize()).build();
        Optional.ofNullable(comeGo.getCarNum()).ifPresent(pageReqDTO::setCarNumber);
        Optional.ofNullable(comeGo.getCarType()).ifPresent(pageReqDTO::setCarType);
        //执行分页查询
        PageResult<ParkingRecordPageRespDTO> parkingPage = parkingReportApi.getParkingRecordPage(pageReqDTO).getCheckedData();
        //数据转换
        PageModel<ComeGo> recordPageModel = new PageModel<>();
        List<ParkingRecordPageRespDTO> parkingList = parkingPage.getList();
        List<ComeGo> resultList = parkingList.stream().map(
                parking -> {
                    ComeGo record = new ComeGo();
                    record.setCarType(parking.getCarType());
                    record.setCarNum(parking.getCarNumber());
                    record.setComeTime(parking.getInTime());
                    record.setGoTime(parking.getOutTime());
                    record.setOriginalPicPathEnter(parking.getInCarPhoto());
                    record.setOriginalPicPathExit(parking.getOutCarPhoto());
                    record.setParkingLot(parking.getParkName());
                    return record;
                }
        ).toList();
        recordPageModel.setData(resultList);
        recordPageModel.setRecordsTotal(resultList.size());
        return recordPageModel;
    }

    @Override
    public List<ParkingInfoListRespDTO> countCarportStateList() {
        return parkingReportApi.getParkingInfoList().getCheckedData();
    }

    @Override
    public AlarmChartRespDTO abnormalAlarmTrend(BimAlarmQueryReqDTO reqDTO) {
        reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        reqDTO.setDeviceLocationCode(TenantMeanEnum.getTenantIdByCode(reqDTO.getDeviceLocationCode()));
        return securityApi.abnormalAlarmTrend(reqDTO).getCheckedData();
    }

    /**
     * 根据空间编码查询设备id集合
     * @param deviceLocationCode 空间编码
     * @return 设备id集合
     */
    private List<String> getDeviceIdList(String deviceLocationCode) {
        List<DeviceTenantRespDTO> deviceList = StrUtil.isBlank(deviceLocationCode)
                //查全部
                ? deviceApi.getDeviceIgnoreTenant("doorSystem").getCheckedData()
                //过滤区域条件
                : deviceApi.getDeviceListBySpaceAndCategory("doorSystem", deviceLocationCode).getCheckedData();
        return CollUtil.isNotEmpty(deviceList)
                ? deviceList.stream().map(DeviceTenantRespDTO::getId).toList()
                : Collections.emptyList();
    }

    @Override
    public PageModel<PersonnelAccessRespDTO> statisticPersonList(PageModel pageModel) {

        // 获取当前日期的开始时间和结束时间
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay().withSecond(0).withNano(0); // 当日开始时间
        LocalDateTime endOfDay = startOfDay.withHour(23).withMinute(59).withSecond(59).withNano(0); // 当日结束时间

        // 格式化为 ISO 8601 格式
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String startOfDayStr = startOfDay.format(formatter);  // "2025-04-15T00:00:00"
        String endOfDayStr = endOfDay.format(formatter);      // "2025-04-15T23:59:59"

        // 将格式化后的字符串作为请求参数传递
        CommonResult<PageResult<PersonnelAccessRespDTO>> result = personnelAccessReportApi.getTodayRecordList(
                new String[] { startOfDayStr, endOfDayStr },
                pageModel.getPageNum(),
                pageModel.getPageSize()
        );
        PageResult<PersonnelAccessRespDTO> accessRespDTOPageResult = result.getCheckedData();
        List<PersonnelAccessRespDTO> list = accessRespDTOPageResult.getList();
        PageModel<PersonnelAccessRespDTO> resultPageModel = new PageModel<>();
        resultPageModel.setData(list);
        resultPageModel.setRecordsTotal(accessRespDTOPageResult.getTotal().intValue());
        return resultPageModel;
    }

    @Override
    public VehicleCountRespDTO vehicleCount() {
        return parkingReportApi.vehicleCount().getCheckedData();
    }

    @Override
    public PageResult<ParkingRecordPageRespDTO>  getVehicleRecordByDeviceCode(PageModel pageModel, String deviceCode) {
        ParkingGateConfigEnum platformDeviceCode = ParkingGateConfigEnum.findByPlatformDeviceCode(deviceCode);
        ParkingRecordPageReqDTO reqDTO = ParkingRecordPageReqDTO.builder()
                .channelNumber(platformDeviceCode != null ? platformDeviceCode.getVideoChannelCode() : deviceCode)
                .pageNo(pageModel.getPageNum())
                .pageSize(pageModel.getPageSize())
                .build();
        return parkingReportApi.getParkingRecordPage(reqDTO).getCheckedData();
    }

    /**
     * 使用Stream API合并列表数据
     */
    private List<ComeGoIntervalRespDTO> mergeComeGoIntervalListStream(
            List<ComeGoIntervalRespDTO> list1,
            List<ComeGoIntervalRespDTO> list2) {

        // 合并两个列表
        List<ComeGoIntervalRespDTO> allList = new ArrayList<>();
        if (CollUtil.isNotEmpty(list1)) {
            allList.addAll(list1);
        }
        if (CollUtil.isNotEmpty(list2)) {
            allList.addAll(list2);
        }

        // 按label分组并累加value，value为Long类型，使用summingLong
        return allList.stream()
                .filter(item -> item != null && StrUtil.isNotBlank(item.getLabel()))
                .collect(Collectors.groupingBy(
                        ComeGoIntervalRespDTO::getLabel,
                        Collectors.summingLong(item -> item.getValue() != null ? item.getValue() : 0L)))
                .entrySet().stream()
                .map(entry -> {
                    ComeGoIntervalRespDTO dto = new ComeGoIntervalRespDTO();
                    dto.setLabel(entry.getKey());
                    dto.setValue(entry.getValue());
                    return dto;
                })
                .sorted(Comparator.comparing(ComeGoIntervalRespDTO::getLabel))
                .collect(Collectors.toList());
    }


}
