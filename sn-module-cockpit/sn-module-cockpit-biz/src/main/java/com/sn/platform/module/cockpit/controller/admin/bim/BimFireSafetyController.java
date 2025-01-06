package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.AlarmStatisticsVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.OfficerOnDutyVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ProductTypeDeviceVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.maintenance.api.repairorder.dto.BaseCountDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmChartRespDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;
import com.sn.platform.module.security.enums.security.TenantMeanEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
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
@Tag(name = "BIM驾驶舱-消防安全分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimFireSafetyController {

    private SecurityApi securityApi;

    @GetMapping("/alarm/countByLocationParentCode")
    @Operation(summary = "统计异常报警多发地点", description = "根据区域编号和时间统计异常报警多发地点")
    @PermitAll
    public String countByLocationParentCode(BimAlarmQueryReqDTO reqDTO) {
        reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        CommonResult<AlarmChartRespDTO> result = securityApi.countByLocationParentCode(reqDTO);
        if (result != null && 0 == result.getCode()){
            return JSONUtil.toJsonStr(result.getData());
        }
        return "查询异常";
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
    public String countAlarmStatistics(BimAlarmQueryReqDTO reqDTO) {
        BimResultVO vo = new BimResultVO();
        reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        reqDTO.setDeviceLocationCode(TenantMeanEnum.getTenantIdByCode(reqDTO.getDeviceLocationCode()));
        CommonResult<Map<String, Object>> result = securityApi.countAlarmStatistics(reqDTO);
        if (result != null && 0 == result.getCode()){
            vo.setMsg(result.getData());
            vo.setCode("200");
            return JSONUtil.toJsonStr(vo);
        }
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
