package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        List<EnergyRankingVO> list = Lists.newArrayList();
        // TODO 待开发
        vo.setCode("200");
        vo.setMsg(new RoomProportionVO());
        return JSONUtil.toJsonStr(vo);
    }


}
