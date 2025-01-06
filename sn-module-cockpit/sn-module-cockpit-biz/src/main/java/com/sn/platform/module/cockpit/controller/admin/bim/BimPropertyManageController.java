package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceOverviewApi;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.enums.DeviceTypeEnum;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.security.enums.security.TenantMeanEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.apache.commons.lang.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author LLD
 * @date 2024/12/5
 */
@Tag(name = "BIM驾驶舱-物业管理运营分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimPropertyManageController {

    @Resource
    private DeviceOverviewApi deviceOverviewApi;

    @GetMapping("/comeGo/countComeGoByDay")
    @Operation(summary = "车辆出入情况", description = "车辆出入按天的月统计")
    @PermitAll
    public String countComeGoByDay(BaseCountDTO countDTO) {
        // TODO 待开发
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
        return JSONUtil.toJsonStr(EchartsUtils.createDay(JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class), list));
    }

    @GetMapping("/personnelPass/countComeGoByDay")
    @Operation(summary = "访客出入情况", description = "人员访客出入按天的月统计")
    @PermitAll
    public String personnelCountComeGoByDay(BaseCountDTO countDTO) {
        // TODO 待开发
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
        return JSONUtil.toJsonStr(EchartsUtils.createDay(JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class), list));
    }

    @GetMapping("/inStorage/findMixStorageList")
    @Operation(summary = "资产出入库情况", description = "根据条件查询资产出入库情况")
    @PermitAll
    public String findMixStorageList(BaseCountDTO countDTO) {
        // TODO 待开发
        List<MixStorage> list = Lists.newArrayList();
        return JSONUtil.toJsonStr(list);
    }

    @GetMapping("/accessControl/findList")
    @Operation(summary = "实时人员信息", description = "按通行时间排序查询的人员通行记录")
    @PermitAll
    public String accessControlList(PageModel pageModel) {
        // TODO 待开发
        List<EstateAccessControl> list = Lists.newArrayList();

        PageModel<EstateAccessControl> pageModel1 = new PageModel<>();
        pageModel1.setData(list);
        pageModel1.setRecordsTotal(list.size());
        return JSONUtil.toJsonStr(pageModel1);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByMonth")
    @Operation(summary = "根据区域编号按月统计能耗", description = "根据区域编号和能耗类型统计并返回某一年每月的电或水能耗总数")
    @PermitAll
    public String countLocationByMonth(BaseCountDTO countDTO) {
        // TODO 待开发
        List<Map<String, Object>> list = Lists.newArrayList();
        Map<String, Object> map = new HashMap<>();
        map.put("total", 9);
        map.put("data", 7);
        list.add(map);

        Map<String, Object> map1 = new HashMap<>();
        map1.put("total", 8);
        map1.put("data", 8);
        list.add(map1);

        Map<String, Object> map2 = new HashMap<>();
        map2.put("total", 10);
        map2.put("data", 9);
        list.add(map2);
        return JSONUtil.toJsonStr(EchartsUtils.createMonth(list));
    }

    @GetMapping("/meetingRoom/findList")
    @Operation(summary = "会议室使用情况列表", description = "根据条件查询会议室使用情况列表")
    @PermitAll
    public String meetingRoomList(PageModel pageModel) {
        // TODO 待开发
        List<SceneMeetingRoom> list = Lists.newArrayList();

        PageModel<SceneMeetingRoom> pageModel1 = new PageModel<>();
        pageModel1.setData(list);
        pageModel1.setRecordsTotal(list.size());
        return JSONUtil.toJsonStr(pageModel1);
    }

    @GetMapping("/meetingRoom/findRoomProportion")
    @Operation(summary = "会议室使用占比", description = "根据条件查询会议室使用占比")
    @PermitAll
    public String findRoomProportion() {
        BimResultVO vo = new BimResultVO();
        // TODO 待开发
        vo.setCode("200");
        vo.setMsg(new RoomProportionVO());
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/repairAnalysis/finishRateByDeviceLocationId")
    @Operation(summary = "设备维修任务", description = "查询园区，房建，洞库的设备维修任务")
    @PermitAll
    public String finishRateByDeviceLocationId(BaseCountDTO countDTO) {
        BimResultVO vo = new BimResultVO();
        Map<String, DeviceRepairVO> map = new HashMap<>();
        String[] locationCodes = new String[] {"1","F","D"};
        for(String locationCode : locationCodes) {
            map.put(locationCode, new DeviceRepairVO());
        }
        // TODO 待开发
        vo.setCode("200");
        vo.setMsg(JSONUtil.toJsonStr(map));
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countDeviceStatusRate")
    @Operation(summary = "设备在线趋势图", description = "查询某月内园区，房建，洞库的在线趋势")
    @PermitAll
    public String countDeviceStatusRate(BaseCountDTO countDTO) {
        // TODO 待开发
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
        return JSONUtil.toJsonStr(EchartsUtils.createDay(JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class), list));
    }

    @GetMapping("/repairAnalysis/countFinishRateByDay")
    @Operation(summary = "设备修复完成率", description = "查询某月内园区，房建，洞库的设备（工单）修复完成率")
    @PermitAll
    public String countFinishRateByDay(BaseCountDTO countDTO) {
        // TODO 待开发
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
        return JSONUtil.toJsonStr(EchartsUtils.createDay(JSONUtil.toBean(JSONUtil.toJsonStr(countDTO), Map.class), list));
    }

    @GetMapping("/deviceAnalysis/countAllRunStatus")
    @Operation(summary = "设备故障情况",
            description = "根据区域编码统计所有子系统下设备运行状态(统计在线、离线、运行、停止、故障、报警)，故障/运行中进行占比运算得出设备故障率")
    @PermitAll
    public String countAllRunStatus(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg(JSONUtil.toJsonStr(new DeviceAlarmStateVO()));
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/findList")
    @Operation(summary = "设备故障列表", description = "根据条件查询警报列表，并按照最新时间降序排序")
    @PermitAll
    public String alarmList(DeviceAlarmVO vo,PageModel pageModel) {
        // TODO 待开发
        List<DeviceAlarmVO> list = Lists.newArrayList();

        PageModel<DeviceAlarmVO> pageModel1 = new PageModel<>();
        pageModel1.setData(list);
        pageModel1.setRecordsTotal(list.size());
        return JSONUtil.toJsonStr(pageModel1);
    }

    @GetMapping("/deviceAnalysis/countDeviceOnlineRate")
    @Operation(summary = "设备在线状况查询", description = "根据设备类型编号,区域编号统计所有子系统下设备在线状况")
    @Parameter(name = "deviceTypeCodes", description = "默认为1(所有设备),支持多种类型用逗号分割，如HZ-FHM-CB,HZ-FHM-CK,HZ-YT（常闭防火门，常开防火门，烟感设备）")
    @PermitAll
    public String countDeviceOnlineRate(@RequestParam(value = "deviceTypeCodes", required = false) String deviceTypeCodes,
                                        @RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode) {
        BimResultVO vo = new BimResultVO();
        deviceLocationCode = TenantMeanEnum.getTenantIdByCode(deviceLocationCode);
        List<String> deviceTypeCodeList = new ArrayList<>();
        if (StringUtils.isNotBlank(deviceTypeCodes)){
            String[] typeCodeArray = deviceTypeCodes.split(",");
            for (String typeCode : typeCodeArray) {
                String nameByCode = DeviceTypeEnum.getNameByCode(typeCode);
                if (StringUtils.isNotBlank(nameByCode)){
                    deviceTypeCodeList.add(nameByCode);
                }
            }
        }
        CommonResult<List<DeviceBimStatusDTO>> result = deviceOverviewApi.countDeviceRunStatusByDeviceTypes(deviceLocationCode, deviceTypeCodeList);
        if (result != null && 0 == result.getCode()){
            String msg = JSONUtil.toJsonStr(result.getData());
            vo.setCode("200");
            vo.setMsg(msg);
            return msg;
        }
        vo.setCode("300");
        vo.setMsg("查询异常");
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countChildrenDevice")
    @Operation(summary = "查询父级区域下一级各区域设备总数", description = "根据区域编码统计所有其下一层子区域下的设备总数")
    @PermitAll
    public String countChildrenDevice(BaseCountDTO countDTO) {
        // TODO 待开发
        List<Map<String, Object>> list = Lists.newArrayList();
        Map<String, Object> map = new HashMap<>();
        map.put("deviceLocationCode", "F");
        map.put("total", 1096);
        list.add(map);
        return JSONUtil.toJsonStr(CommonResult.success(list));
    }
}
