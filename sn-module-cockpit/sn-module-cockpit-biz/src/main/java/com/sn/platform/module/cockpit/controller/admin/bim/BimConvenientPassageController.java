package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ComeGo;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EstateVisitorRegisterRecord;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.PageModel;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CarportStateRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CountByPassTypeRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.ParkingComeGoStatisticsRespVO;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingInfoListRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordPageRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.VehicleCountRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessRespDTO;
import com.sn.platform.module.security.api.security.dto.AlarmChartRespDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author LLD
 * @date 2024/12/3
 */
@Tag(name = "BIM驾驶舱-便捷通行分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimConvenientPassageController {

    @Resource
    private BimConvenientPassageService bimConvenientPassageService;

    @GetMapping("/carport/countCarportState")
    @Operation(summary = "停车场使用情况", description = "根据区域编码统计园区内的车位数量")
    @PermitAll
    public String countCarportState(){
        BimResultVO vo = new BimResultVO();
        CarportStateRespVO respVO = bimConvenientPassageService.countCarportState();
        vo.setCode("200");
        vo.setMsg(respVO);
        return JSONUtil.toJsonStr(vo);
    }

    @PostMapping("/accessControl/countComeGoStatistics")
    @Operation(summary = "东，西侧出口人员出入统计", description = "根据区域编码统计园区内访客和内部人员的出入人数")
    @PermitAll
    public String countComeGoStatistics(@RequestParam(value = "enterDeviceIds") String enterDeviceIds,
                                        @RequestParam(value = "exitDeviceIds") String exitDeviceIds){
        BimResultVO vo = new BimResultVO();
        ComeGoStatisticsRespDTO data = bimConvenientPassageService.countComeGoStatistics(enterDeviceIds, exitDeviceIds);
        vo.setCode("200");
        vo.setMsg(data);
        return JSONUtil.toJsonStr(vo);
    }

    @PostMapping("/accessControl/countComeGoByDay")
    @Operation(summary = "园区访客出入情况", description = "可根据区域编码统计一个月内园区内访客的出入情况")
    @PermitAll
    public String countComeGoByDay(@RequestBody ComeGoByDayReqVO reqVO){
        //统计对象:人员通行中的访客记录
        //根据起止时间 按天统计访客数量(分类型的)
        List<Map<String, Object>> list = bimConvenientPassageService.countComeGoByDay(reqVO);
        return JSONUtil.toJsonStr(EchartsUtils.createDay(BeanUtil.beanToMap(reqVO), list));
    }

    @PostMapping("/accessControl/countByPassType")
    @Operation(summary = "园区来访人员分析", description = "根据区域编码统计前台放行与预约来访的人数")
    @PermitAll
    public String countByPassType(@RequestParam(value = "deviceLocationCode",required = false) String deviceLocationCode){
        //统计对象:访客记录表
        //目前所有的访客记录都是预约来访，没有前台放行的数据
        BimResultVO vo = new BimResultVO();
        CountByPassTypeRespVO respVO = bimConvenientPassageService.countByPassType(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(respVO);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/comeGo/countComeGoStatistics")
    @Operation(summary = "停车场出入情况", description = "按人员身份统计园区内的车辆出入情况")
    @PermitAll
    public String countComeGoStatistics(){
        BimResultVO vo = new BimResultVO();
        ParkingComeGoStatisticsRespVO respVO = bimConvenientPassageService.countParkComeGoStatistics();
        vo.setCode("200");
        vo.setMsg(respVO);
        return JSONUtil.toJsonStr(vo);
    }

    @PostMapping("/alarm/countAlarmByDay")
    @Operation(summary = "异常报警趋势", description = "按报警类型统计某年内的警报次数")
    @PermitAll
    public String countAlarmByDay(@RequestBody @Valid BimAlarmQueryReqDTO queryReqDTO){
        AlarmChartRespDTO alarmChartRespDTO = bimConvenientPassageService.abnormalAlarmTrend(queryReqDTO);
        return JSONUtil.toJsonStr(alarmChartRespDTO);
    }

    @GetMapping("/accessControl/countComeGoByHour")
    @Operation(summary = "人员进出统计", description = "根据时间条件查询人员出入统计")
    @PermitAll
    public String accessCountComeGoByHour(ComeGoByHourReqVO reqVO){
        List<Map<String, Object>> list = bimConvenientPassageService.accessCountComeGoByHour(reqVO);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @GetMapping("/comeGo/vehicleCount")
    @Operation(summary = "车辆进出统计", description = "查看今日、本月、本年的车辆进出情况以及环比")
    @PermitAll
    public String vehicleCount(){
        VehicleCountRespDTO list = bimConvenientPassageService.vehicleCount();
        return JSONUtil.toJsonStr(CommonResult.success(list));
    }

    @GetMapping("/visitor/findList")
    @Operation(summary = "园区来访人员记录", description = "查询访客列表")
    @PermitAll
    public CommonResult<PageModel<EstateVisitorRegisterRecord>> visitorList(
            EstateVisitorRegisterRecord estateVisitorRegisterRecord, PageModel pageModel){
        //统计对象:访客预约表
        return CommonResult.success(bimConvenientPassageService.visitorList(estateVisitorRegisterRecord, pageModel));
    }

    @GetMapping("/comeGo/findList")
    @Operation(summary = "分页查询车辆出入列表", description = "查询车辆出入列表")
    @PermitAll
    public CommonResult<PageModel<ComeGo>> comeGoList(ComeGo comeGo, PageModel pageModel){
        return CommonResult.success(bimConvenientPassageService.comeGoList(comeGo, pageModel));
    }

    @GetMapping("/carport/countCarportStateList")
    @Operation(summary = "停车场使用情况列表", description = "查询不同场区车位余位情况列表")
    @PermitAll
    public String countCarportStateList(){
        BimResultVO vo = new BimResultVO();
        List<ParkingInfoListRespDTO> list = bimConvenientPassageService.countCarportStateList();
        vo.setCode("200");
        vo.setMsg(list);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/accessControl/statisticPersonToday")
    @Operation(summary = "今日出入口通行记录", description = "今日出入口通行记录")
    @PermitAll
    public CommonResult<PageModel<PersonnelAccessRespDTO>> statisticPersonToday(PageModel pageModel){
        PageModel<PersonnelAccessRespDTO> respDTOPageMode = bimConvenientPassageService.statisticPersonList(pageModel);
        return CommonResult.success(respDTOPageMode);
    }

    @GetMapping("/car/get-record-list")
    @Operation(summary = "根据道闸编码获取通行记录", description = "根据道闸编码获取通行记录")
    @PermitAll
    public CommonResult<PageResult<ParkingRecordPageRespDTO>> getCarRecordList(PageModel pageModel,
                                                                            @RequestParam(value = "deviceCode") String deviceCode){
        PageResult<ParkingRecordPageRespDTO> pageResult = bimConvenientPassageService.getVehicleRecordByDeviceCode(pageModel, deviceCode);
        return CommonResult.success(pageResult);
    }

    @GetMapping("/accessControl/countComeGoByHourForWeb")
    @Operation(summary = "人员进出统计(web端使用)", description = "人员进出统计(web端使用)")
    @PermitAll
    public CommonResult accessCountComeGoByHourForWeb(ComeGoByHourReqVO reqVO){
        List<Map<String, Object>> list = bimConvenientPassageService.accessCountComeGoByHour(reqVO);
        return CommonResult.success(EchartsUtils.createEchartsRespData(list));
    }

    @PostMapping("/accessControl/countComeGoStatisticsForWeb")
    @Operation(summary = "东，西侧出口人员出入统计（WEB端）", description = "根据区域编码统计园区内访客和内部人员的出入人数（WEB端）")
    @PermitAll
    public CommonResult countComeGoStatisticsForWeb(@RequestParam(value = "enterDeviceIds") String enterDeviceIds,
                                        @RequestParam(value = "exitDeviceIds") String exitDeviceIds){
        BimResultVO vo = new BimResultVO();
        ComeGoStatisticsRespDTO data = bimConvenientPassageService.countComeGoStatistics(enterDeviceIds, exitDeviceIds);
        vo.setCode("200");
        vo.setMsg(data);
        return CommonResult.success(vo);
    }
}
