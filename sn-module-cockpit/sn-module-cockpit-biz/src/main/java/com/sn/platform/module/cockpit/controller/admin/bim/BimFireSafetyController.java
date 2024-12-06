package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.AlarmStatisticsVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.OfficerOnDutyVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ProductTypeDeviceVO;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author LLD
 * @date 2024/12/5
 */
@Tag(name = "BIM驾驶舱-消防安全分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
public class BimFireSafetyController {

    @GetMapping("/alarm/countByLocationParentCode")
    @Operation(summary = "统计异常报警多发地点", description = "根据区域编号和时间统计异常报警多发地点")
    @PermitAll
    public String countByLocationParentCode(BaseCountDTO countDTO) {
        // TODO 待开发
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        List<String> xAxisList = Lists.newArrayList();
        xAxis.setType("category");
        List<BigDecimal> data = Lists.newArrayList();
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        xAxisList.add("一楼");
        xAxisList.add("二楼");
        xAxisList.add("三楼");
        xAxisList.add("四楼");
        xAxisList.add("五楼");
        xAxisList.add("六楼");
        xAxisList.add("七楼");
        xAxisList.add("八楼");
        xAxisList.add("九楼");
        xAxisList.add("十楼");
        xAxisList.add("十一楼");
        data.add(BigDecimal.valueOf(9));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(2));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);

        xAxis.setData(xAxisList);
        series.setData(data);
        seriesList.add(series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);
        return JSONUtil.toJsonStr(echarts);
    }

    @GetMapping("/team/findGroupsPersonList")
    @Operation(summary = "获取值班人员信息", description = "获取值班人员信息")
    @PermitAll
    public String findGroupsPersonList(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        List<OfficerOnDutyVO> list = Lists.newArrayList();
        vo.setMsg(list);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countDeviceRunStatusByDeviceTypes")
    @Operation(summary = "区域编码统计设备在线/离线状况", description = "根据区域编号和报警类型统计消防报警情况")
    @PermitAll
    public String countDeviceRunStatusByDeviceTypes(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> map = new HashMap<>();
        //离线数量
        map.put("offline", 0);
        //在线数量
        map.put("online", 0);
        // 区域编码
        result.put("deviceTypeCodes", map);
        vo.setMsg(result);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/countAlarmHandleRate")
    @Operation(summary = "根据区域统计报警事件处理", description = "根据区域编号统计报警事件处理占比")
    @PermitAll
    public String countAlarmHandleRate(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        Map<String,Integer> result = Maps.newHashMap();
        result.put("已解决", 0);
        result.put("未解决", 0);
        result.put("总数", 0);
        vo.setMsg(result);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/countAlarmStatistics")
    @Operation(summary = "根据区域统计报警记录", description = "根据区域编号统计报警记录占比")
    @PermitAll
    public String countAlarmStatistics(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg(new AlarmStatisticsVO());
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/deviceAnalysis/countRunStatus")
    @Operation(summary = "统计子系统设备运行状态", description = "根据区域编码统计各个子系统下设备运行状态")
    @PermitAll
    public String countRunStatus(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        // 统计产品分类下的设备状态
        Map<String, ProductTypeDeviceVO> result = Maps.newHashMap();
        vo.setMsg(result);
        return JSONUtil.toJsonStr(vo);
    }
}
