package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.firesafety.AlarmRecordPageReqVO;
import com.sn.platform.module.cockpit.service.fireSafety.BimFireSafetyService;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordSaveReqDTO;
import com.sn.platform.module.security.api.security.dto.AlarmRecordPageReqDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * BimFireSafetyController 负责处理BIM驾驶舱-消防安全分析相关的HTTP请求。
 * 通过调用 BimFireSafetyService 提供的业务逻辑方法来处理请求。
 *
 */
@Tag(name = "BIM驾驶舱-消防安全分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@AllArgsConstructor
public class BimFireSafetyController {

    private final BimFireSafetyService bimFireSafetyService;

    private final Long FJ_ADMIN_USER_ID = 1862435259423354882L;

    /**
     * 统计异常报警多发地点，根据区域编号和时间统计异常报警多发地点。
     *
     * @param interval 时间区间
     * @return JSON格式的统计结果字符串
     */
    @GetMapping("/alarm/countByLocationParentCode")
    @Operation(summary = "统计异常报警多发地点", description = "根据区域编号和时间统计异常报警多发地点")
    @PermitAll
    public String countByLocationParentCode(@RequestParam(value = "interval") Integer interval) {
        BimResultVO vo = bimFireSafetyService.countByLocationParentCode(interval);
        return JSONUtil.toJsonStr(vo);
    }

    /**
     * 获取值班人员信息。
     *
     * @param countDTO 包含查询条件的参数对象
     * @return JSON格式的值班人员信息字符串
     */
    @GetMapping("/team/findGroupsPersonList")
    @Operation(summary = "获取值班人员信息", description = "获取值班人员信息")
    @PermitAll
    public String findGroupsPersonList(BaseCountDTO countDTO) {
        BimResultVO vo = bimFireSafetyService.findGroupsPersonList(countDTO);
        return JSONUtil.toJsonStr(vo);
    }

    /**
     * 统计区域编码设备在线/离线状况，根据区域编号和报警类型统计消防报警情况。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return JSON格式的设备运行状态统计结果字符串
     */
    @GetMapping("/deviceAnalysis/countDeviceRunStatusByDeviceTypes")
    @Operation(summary = "区域编码统计设备在线/离线状况", description = "根据区域编号和报警类型统计消防报警情况")
    @PermitAll
    public String countDeviceRunStatusByDeviceTypes(BaseCountDTO countDTO) {
        BimResultVO vo = bimFireSafetyService.countDeviceRunStatusByDeviceTypes(countDTO);
        return JSONUtil.toJsonStr(vo);
    }

    /**
     * 根据区域统计报警事件处理占比。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return JSON格式的报警事件处理占比统计结果字符串
     */
    @GetMapping("/alarm/countAlarmHandleRate")
    @Operation(summary = "根据区域统计报警事件处理", description = "根据区域编号统计报警事件处理占比")
    @PermitAll
    public String countAlarmHandleRate(BaseCountDTO countDTO) {
        BimResultVO vo = bimFireSafetyService.countAlarmHandleRate(countDTO);
        return JSONUtil.toJsonStr(vo);
    }

    /**
     * 根据区域编号统计报警记录占比。
     *
     * @param reqDTO 包含统计条件的请求对象
     * @return JSON格式的报警记录占比统计结果字符串
     */
    @PostMapping("/alarm/countAlarmStatistics")
    @Operation(summary = "根据区域统计报警记录", description = "根据区域编号统计报警记录占比")
    @PermitAll
    public String countAlarmStatistics(BimAlarmQueryReqDTO reqDTO) {
        BimResultVO vo = bimFireSafetyService.countAlarmStatistics(reqDTO);
        return JSONUtil.toJsonStr(vo);
    }

    /**
     * 统计子系统设备运行状态，根据区域编码统计各个子系统下设备运行状态。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return JSON格式的子系统设备运行状态统计结果字符串
     */
    @GetMapping("/deviceAnalysis/countRunStatus")
    @Operation(summary = "统计子系统设备运行状态", description = "根据区域编码统计各个子系统下设备运行状态")
    @PermitAll
    public String countRunStatus(BaseCountDTO countDTO) {
        BimResultVO vo = bimFireSafetyService.countRunStatus(countDTO);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/record/count")
    @Operation(summary = "统计今日、本月、本年告警数")
    @PermitAll
    public String countAlarmRecord(){
        BimResultVO vo = bimFireSafetyService.countAlarmRecord();
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/top5")
    @Operation(summary = "按类型获取告警排行top5('type' 1:设备;2:位置)")
    @PermitAll
    public String findAlarmTop5(Integer type){
        BimResultVO vo = bimFireSafetyService.findAlarmTop5(type);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/alarm/trend")
    @Operation(summary = "根据时间维度统计告警趋势")
    @PermitAll
    public String findAlarmTrend(@RequestParam("interval") Integer interval){
        List<Map<String, Object>> list = bimFireSafetyService.findAlarmTrend(interval);
        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(list));
    }

    @PostMapping("/alarm/page")
    @Operation(summary = "分页获取告警记录")
    @PermitAll
    public String findAlarmRecordPage(@RequestBody AlarmRecordPageReqVO reqVO){
        AlarmRecordPageReqDTO reqDTO = BeanUtil.toBean(reqVO, AlarmRecordPageReqDTO.class);
        return JSONUtil.toJsonStr(bimFireSafetyService.getAlarmRecordPage(reqDTO));
    }

    @GetMapping("/alarm/get")
    @Operation(summary = "获取告警记录详情")
    @PermitAll
    public String getAlarmRecord(@RequestParam("id") String id){
        return JSONUtil.toJsonStr(bimFireSafetyService.getAlarmRecord(id));
    }

    @PostMapping("/alarm/deal-alarm-record")
    @Operation(summary = "告警记录处理")
    @PermitAll
    public String dealAlarmRecord(@RequestBody AlarmRecordSaveReqDTO alarmRecordSaveReqDTO){
        // 设置登录用户ID，否则工作流会没有权限
        LoginUser loginUser = new LoginUser();
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setId(FJ_ADMIN_USER_ID);
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        return JSONUtil.toJsonStr(bimFireSafetyService.dealAlarmRecord(alarmRecordSaveReqDTO));
    }
}
