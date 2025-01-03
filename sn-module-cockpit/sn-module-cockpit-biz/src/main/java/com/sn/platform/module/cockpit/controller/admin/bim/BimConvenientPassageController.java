package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.ComeGoStatisticsDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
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
        Map<String, Object> map = new HashMap<>(5);
        //空闲中的车位总数
        map.put("idle", 3);
        //使用中的车位总数
        map.put("using", 7);
        //所有的车位总数
        map.put("total", 10);
        vo.setCode("200");
        vo.setMsg(map);
        return JSONUtil.toJsonStr(vo);
    }

    @PostMapping("/accessControl/countComeGoStatistics")
    @Operation(summary = "东，西侧出口人员出入统计", description = "根据区域编码统计园区内访客和内部人员的出入人数")
    @PermitAll
    public String countComeGoStatistics(@RequestParam("deviceLocationCode") String deviceLocationCode){
        BimResultVO vo = new BimResultVO();
        ComeGoStatisticsDTO data = bimConvenientPassageService.countComeGoStatistics(deviceLocationCode);
        vo.setCode("200");
        vo.setMsg(data);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/accessControl/countComeGoByDay")
    @Operation(summary = "园区访客出入情况", description = "可根据区域编码统计一个月内园区内访客的出入情况")
    @PermitAll
    public String countComeGoSevenDay(BaseCountDTO countDTO){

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

    @GetMapping("/accessControl/countByPassType")
    @Operation(summary = "园区来访人员分析", description = "根据区域编码统计前台放行与预约来访的人数")
    @PermitAll
    public String countByPassType(BaseCountDTO countDTO){
        BimResultVO vo = new BimResultVO();
        Map<String, Object> map = new HashMap<>(5);
        //预约来访人数
        map.put("apply", 10);
        //前台放行人数
        map.put("release", 10);
        vo.setCode("200");
        vo.setMsg(map);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/comeGo/countComeGoStatistics")
    @Operation(summary = "停车场出入情况", description = "按人员身份统计园区内的车辆出入情况")
    @PermitAll
    public String countComeGoStatistics(){
        BimResultVO vo = new BimResultVO();
        Map<String, Object> map = new HashMap<>(5);
        //访客出园车次
        map.put("visitorGo", 9);
        //总出入车次
        map.put("total", 23);
        //内部人员出园车次
        map.put("insiderGo", 2);
        //访客入园车次
        map.put("visitorCome", 9);
        //内部人员入园车次
        map.put("insiderCome", 2);
        //总出园车次
        map.put("go", 11);
        //总入园车次
        map.put("come", 12);
        vo.setCode("200");
        vo.setMsg(map);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/countAlarmByDay")
    @Operation(summary = "异常报警趋势", description = "按报警类型统计某年内的警报次数")
    @PermitAll
    public String countAlarmByDay(BaseCountDTO countDTO){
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

    @GetMapping("/accessControl/countComeGoByHour")
    @Operation(summary = "人员进出统计", description = "查询一天24小时内的人员出入统计")
    @PermitAll
    public String accessCountComeGoByHour(BaseCountDTO countDTO){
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
        return JSONUtil.toJsonStr(EchartsUtils.createHourComeGo(list));
    }

    @GetMapping("/comeGo/countComeGoByHour")
    @Operation(summary = "车辆进出统计", description = "查询一天24小时内的车辆出入统计")
    @PermitAll
    public String countComeGoByHour(BaseCountDTO countDTO){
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
        return JSONUtil.toJsonStr(EchartsUtils.createHourComeGo(list));
    }

    @GetMapping("/visitor/findList")
    @Operation(summary = "园区来访人员记录", description = "查询访客列表")
    @PermitAll
    public CommonResult<PageModel<EstateVisitorRegisterRecord>> visitorList(
            EstateVisitorRegisterRecord estateVisitorRegisterRecord, PageModel pageModel){
        // TODO 待开发
        List<EstateVisitorRegisterRecord> list = Lists.newArrayList();

        PageModel<EstateVisitorRegisterRecord> pageModel1 = new PageModel<>();
        pageModel1.setData(list);
        pageModel1.setRecordsTotal(list.size());
        return CommonResult.success(pageModel1);
    }

    @GetMapping("/comeGo/findList")
    @Operation(summary = "分页查询车辆出入列表", description = "查询车辆出入列表")
    @PermitAll
    public CommonResult<PageModel<ComeGo>> comeGoList(ComeGo comeGo, PageModel pageModel){
        // TODO 待开发
        List<ComeGo> list = Lists.newArrayList();

        PageModel<ComeGo> pageModel1 = new PageModel<>();
        pageModel1.setData(list);
        pageModel1.setRecordsTotal(list.size());
        return CommonResult.success(pageModel1);
    }

    @GetMapping("/carport/countCarportStateList")
    @Operation(summary = "停车场使用情况列表", description = "查询不同场区车位余位情况列表")
    @PermitAll
    public String countCarportStateList(){
        BimResultVO vo = new BimResultVO();
        List<Carport> list = Lists.newArrayList();
        // TODO 待开发
        vo.setCode("200");
        vo.setMsg(list);
        return JSONUtil.toJsonStr(vo);
    }


}
