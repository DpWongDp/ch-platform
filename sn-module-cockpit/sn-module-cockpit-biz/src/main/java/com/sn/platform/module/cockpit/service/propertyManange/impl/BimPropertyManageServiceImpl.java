package com.sn.platform.module.cockpit.service.propertyManange.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.BimPageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.BimProcessDataUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req.PersonnelComeGoByDayReqVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.DeviceTypeEnum;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.cockpit.service.propertyManange.BimPropertyManageService;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.security.api.parking.ParkingReportApi;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmBimRecordRtspDTO;
import com.sn.platform.module.security.api.security.dto.DeviceAlarmReqDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.enums.security.TenantMeanEnum;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private BimConvenientPassageService bimConvenientPassageService;

    @Override
    public List<Map<String, Object>> countComeGoByDay(ComeGoByHourReqVO reqVO) {
        //时间处理
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND);
        LocalDateTime startTime = LocalDateTime.parse(reqVO.getStartTime(), formatter);
        LocalDateTime endTime = LocalDateTime.parse(reqVO.getEndTime(), formatter);
        //获取时间间隔
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(startTime, endTime, DateIntervalEnum.DAY);
        //通行类型处理
        Integer accessType = bimProcessDataUtil.convertAccessType(reqVO.getType());
        //封装查询对象
        CountParkIntervalReqDTO reqDTO = CountParkIntervalReqDTO.builder()
                .dateRangeList(dateRangeList)
                .accessType(accessType).build();
        //查询
        List<ComeGoIntervalRespDTO> countList = parkingReportApi.countParkInterval(reqDTO).getCheckedData();
        //数据处理
        return bimProcessDataUtil.processEchartsCreateDayData(countList);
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
        return JSONUtil.toJsonStr(Lists.newArrayList());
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
    public String finishRateByDeviceLocationId(BaseCountDTO countDTO) {
        Map<String, DeviceRepairVO> map = generateRepairData();
        return generateSuccessResponse(map);
    }

    @Override
    public String countDeviceStatusRate(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createDay(mapToJson(countDTO), list));
    }

    @Override
    public String countFinishRateByDay(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createDay(mapToJson(countDTO), list));
    }

    @Override
    public String countAllRunStatus(BaseCountDTO countDTO) {
        return generateSuccessResponse(new DeviceAlarmStateVO());
    }

    @Override
    public String alarmList(DeviceAlarmVO vo, PageModel<DeviceAlarmVO> pageModel) {
        DeviceAlarmReqDTO dto = buildDeviceAlarmReqDTO(vo, pageModel);
        CommonResult<BimPageResult<AlarmBimRecordRtspDTO>> result = securityApi.getAlarmRecordPage(dto);
        return processResult(result);
    }

    @Override
    public String countDeviceOnlineRate(String deviceTypeCodes, String deviceLocationCode) {
        return generateDeviceOnlineStatusResponse(deviceTypeCodes, deviceLocationCode);
    }

    @Override
    public String countChildrenDevice(BaseCountDTO countDTO) {
        return generateSuccessResponse(generateSampleData());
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
                .startTime(vo.getStartTime())
                .endTime(vo.getEndTime())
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

    private String generateDeviceOnlineStatusResponse(String deviceTypeCodes, String deviceLocationCode) {
        deviceLocationCode = TenantMeanEnum.getTenantIdByCode(deviceLocationCode);
        List<String> deviceTypeCodeList = new ArrayList<>();
        if (StringUtils.isNotBlank(deviceTypeCodes)) {
            String[] typeCodeArray = deviceTypeCodes.split(",");
            for (String typeCode : typeCodeArray) {
                String nameByCode = DeviceTypeEnum.getNameByCode(typeCode);
                if (StringUtils.isNotBlank(nameByCode)) {
                    deviceTypeCodeList.add(nameByCode);
                }
            }
        }
        CommonResult<List<DeviceBimStatusDTO>> result = deviceOverviewApi.countDeviceRunStatusByDeviceTypes(deviceLocationCode, deviceTypeCodeList);
        if (result != null && result.getCode() == 0) {
            return generateSuccessResponse(result.getData());
        } else {
            return generateErrorResponse("查询异常");
        }
    }
}
