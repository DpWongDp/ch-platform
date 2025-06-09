package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.DeviceAlarmVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.PageModel;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req.PersonnelComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountChildrenDeviceRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountDeviceStatusRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.FinishRateRespVO;
import com.sn.platform.module.cockpit.service.propertyManange.BimPropertyManageService;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author LLD
 */
@Tag(name = "BIM驾驶舱-物业管理运营分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimPropertyManageController {

    @Resource
    private BimPropertyManageService bimPropertyManageService;

    @GetMapping("/comeGo/countComeGoByDay")
    @Operation(summary = "车辆出入情况", description = "车辆出入按时间维度统计今日、本月、本年")
    @PermitAll
    public String countComeGoByDay(ComeGoByHourReqVO reqVO) {
        List<Map<String, Object>> list = bimPropertyManageService.countComeGoByDay(reqVO);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @GetMapping("/personnelPass/countComeGoByDay")
    @Operation(summary = "访客出入情况", description = "人员访客出入按天的月统计")
    @PermitAll
    public String personnelCountComeGoByDay(PersonnelComeGoByDayReqVO reqVO) {
        //统计对象：人员通行中的访客记录
        //passType目前未使用
        List<Map<String, Object>> list = bimPropertyManageService.personnelCountComeGoByDay(reqVO);
        return JSONUtil.toJsonStr(EchartsUtils.createDay(BeanUtil.beanToMap(reqVO),list));
    }

    @GetMapping("/inStorage/findMixStorageList")
    @Operation(summary = "今日资产出入情况", description = "根据条件查询资产出入库情况")
    @PermitAll
    public String findMixStorageList(BaseCountDTO countDTO) {
        return bimPropertyManageService.findMixStorageList(countDTO);
    }

    @GetMapping("/accessControl/findList")
    @Operation(summary = "实时人员信息", description = "按通行时间排序查询的人员通行记录")
    @PermitAll
    public String accessControlList(PageModel<?> pageModel) {
        //根据通行时间降序排
        // 创建 JSONConfig 并设置日期格式
        JSONConfig config = JSONConfig.create()
                .setDateFormat("yyyy-MM-dd HH:mm:ss");
        return JSONUtil.toJsonStr(bimPropertyManageService.accessControlList(pageModel),config);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByMonth")
    @Operation(summary = "根据区域编号按月统计能耗", description = "根据区域编号和能耗类型统计并返回某一年每月的电或水能耗总数")
    @PermitAll
    public String countLocationByMonth(BaseCountDTO countDTO) {
        //TODO:待开发
        return bimPropertyManageService.countLocationByMonth(countDTO);
    }

    @GetMapping("/meetingRoom/findList")
    @Operation(summary = "会议室使用情况列表", description = "根据条件查询会议室使用情况列表")
    @PermitAll
    public String meetingRoomList(PageModel<?> pageModel) {
        //TODO:待开发
        return bimPropertyManageService.meetingRoomList(pageModel);
    }

    @GetMapping("/meetingRoom/findRoomProportion")
    @Operation(summary = "会议室使用占比", description = "根据条件查询会议室使用占比")
    @PermitAll
    public String findRoomProportion() {
        //TODO:待开发
        return bimPropertyManageService.findRoomProportion();
    }

    @GetMapping("/repairAnalysis/finishRateByDeviceLocationId")
    @Operation(summary = "设备维修任务", description = "查询园区，房建，洞库的设备维修任务")
    @PermitAll
    public String finishRateByDeviceLocationId(String deviceLocationCode) {
        //传”1“则查[所有、房建、洞库]
        //传"F"则只查房建
        //传"D"则只查洞库
        BimResultVO vo = new BimResultVO();
        Map<String, FinishRateRespVO> map = bimPropertyManageService.finishRateByDeviceLocationId(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(map);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countDeviceStatusRate")
    @Operation(summary = "设备在线趋势图", description = "查询某月内园区，房建，洞库的在线趋势")
    @PermitAll
    public String countDeviceStatusRate(BaseCountDTO countDTO) {
        //TODO:待开发
        //目前平台设备在离线状态只保存当前值，无法统计
        return bimPropertyManageService.countDeviceStatusRate(countDTO);
    }

    @GetMapping("/maintenanceOrderAnalysis/countOrderFinishRateByDay")
    @Operation(summary = "设备维保完成率", description = "根据时间维度查询当天、本月、本年设备维保完成率")
    @PermitAll
    public String countOrderFinishRateByDay(@RequestParam("interval") Integer interval) {
        List<Map<String, Object>> list = bimPropertyManageService.countOrderFinishRateByDay(interval, 1);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @GetMapping("/repairOrderAnalysis/countRepairOrderFinishRateByDay")
    @Operation(summary = "设备巡检完成率", description = "根据时间维度查询当天、本月、本年设备巡检完成率")
    @PermitAll
    public String countRepairOrderFinishRateByDay(@RequestParam("interval") Integer interval) {
        List<Map<String, Object>> list = bimPropertyManageService.countOrderFinishRateByDay(interval, 2);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @GetMapping("/repairAnalysis/countFinishRateByDay")
    @Operation(summary = "设备修复完成率", description = "查询某月内园区，房建，洞库的设备（工单）修复完成率")
    @PermitAll
    public String countFinishRateByDay(@RequestParam("interval") Integer interval) {
        List<Map<String, Object>> list = bimPropertyManageService.countFinishRateByDay(interval);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @GetMapping("/deviceAnalysis/countAllRunStatus")
    @Operation(summary = "设备故障情况", description = "根据区域编码统计所有子系统下设备运行状态(统计在线、离线、运行、停止、故障、报警)")
    @PermitAll
    public String countAllRunStatus(String deviceLocationCode) {
        //目前只统计在离线
        BimResultVO vo = new BimResultVO();
        CountDeviceStatusRespVO respVO = bimPropertyManageService.countAllRunStatus(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(respVO);
        return JSONUtil.toJsonStr(vo);
    }

    @PostMapping("/alarm/findList")
    @Operation(summary = "设备故障列表", description = "根据条件查询警报列表，并按照最新时间降序排序")
    @PermitAll
    public String alarmList(DeviceAlarmVO vo, PageModel<DeviceAlarmVO> pageModel) {
        return bimPropertyManageService.alarmList(vo, pageModel);
    }

    @GetMapping("/deviceAnalysis/countDeviceOnlineRate")
    @Operation(summary = "设备在线状况查询", description = "根据设备类型编号,区域编号统计所有子系统下设备在线状况")
    @PermitAll
    public String countDeviceOnlineRate(@RequestParam(value = "deviceTypeCodes", required = false) String categoryCode,
                                        @RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode) {
        return bimPropertyManageService.countDeviceOnlineRate(categoryCode, deviceLocationCode);
    }

    @GetMapping("/deviceAnalysis/countSubSystemDevice")
    @Operation(summary = "统计所有子系统下设备在线状况", description = "统计所有子系统下设备在线状况")
    @PermitAll
    public String countSubSystemDevice() {
        return bimPropertyManageService.countSubSystemDevice();
    }

    @GetMapping("/deviceAnalysis/countChildrenDevice")
    @Operation(summary = "查询父级区域下一级各区域设备总数", description = "根据区域编码统计所有其下一层子区域下的设备总数")
    @PermitAll
    public String countChildrenDevice(String deviceLocationCode) {
        //如果是1或者没传，则返回洞库和房建的设备总数
        //如果是F，则返回房建的设备总数
        //如果是D，则返回洞库的设备总数
        BimResultVO vo = new BimResultVO();
        List<CountChildrenDeviceRespVO> list = bimPropertyManageService.countChildrenDevice(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(list);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countDeviceStatus")
    @Operation(summary = "统计设备在离线数量", description = "根据区域编码统计统计设备在离线数量")
    @PermitAll
    public String countDeviceStatus(@RequestParam(value = "deviceLocationCode") String deviceLocationCode) {
        BimResultVO vo = new BimResultVO();
        DeviceStatisticsRespDTO dto = bimPropertyManageService.countDeviceStatusSpecifiedTenant(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(dto);
        return JSONUtil.toJsonStr(vo);
    }

}
