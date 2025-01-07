package com.sn.platform.module.cockpit.service.propertyManange.impl;

import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.BimPageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.DeviceTypeEnum;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.service.propertyManange.BimPropertyManageService;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmBimRecordRtspDTO;
import com.sn.platform.module.security.api.security.dto.DeviceAlarmReqDTO;
import com.sn.platform.module.security.enums.security.TenantMeanEnum;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BimPropertyManageServiceImpl implements BimPropertyManageService {

    @Resource
    private DeviceOverviewApi deviceOverviewApi;

    @Resource
    private SecurityApi securityApi;

    @Override
    public String countComeGoByDay(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createDay(mapToJson(countDTO), list));
    }

    @Override
    public String personnelCountComeGoByDay(BaseCountDTO countDTO) {
        List<Map<String, Object>> list = generateSampleData();
        return JSONUtil.toJsonStr(EchartsUtils.createDay(mapToJson(countDTO), list));
    }

    @Override
    public String findMixStorageList(BaseCountDTO countDTO) {
        return JSONUtil.toJsonStr(Lists.newArrayList());
    }

    @Override
    public String accessControlList(PageModel<?> pageModel) {
        return generatePageResponse(Lists.newArrayList());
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
