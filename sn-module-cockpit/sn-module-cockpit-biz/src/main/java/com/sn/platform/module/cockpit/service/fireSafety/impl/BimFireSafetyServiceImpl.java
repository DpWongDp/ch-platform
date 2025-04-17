package com.sn.platform.module.cockpit.service.fireSafety.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.OfficerOnDutyVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ProductTypeDeviceVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.firesafety.AlarmRecordCountRespVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.cockpit.service.fireSafety.BimFireSafetyService;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmChartRespDTO;
import com.sn.platform.module.security.api.security.dto.AlarmTrendReqDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * BimFireSafetyServiceImpl 实现类，提供BIM驾驶舱-消防安全分析模块的业务逻辑实现。
 *
 */
@Service
@AllArgsConstructor
public class BimFireSafetyServiceImpl implements BimFireSafetyService {

    private final SecurityApi securityApi;

    @Override
    public BimResultVO countByLocationParentCode(BimAlarmQueryReqDTO reqDTO) {
        reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        CommonResult<AlarmChartRespDTO> result = securityApi.countByLocationParentCode(reqDTO);
        BimResultVO vo = new BimResultVO();
        if (result != null && 0 == result.getCode()) {
            vo.setCode("200");
            vo.setMsg(result.getData());
        } else {
            vo.setCode("300");
            vo.setMsg("查询异常");
        }
        return vo;
    }

    @Override
    public BimResultVO findGroupsPersonList(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        List<OfficerOnDutyVO> list = Lists.newArrayList();
        vo.setMsg(list);
        return vo;
    }

    @Override
    public BimResultVO countDeviceRunStatusByDeviceTypes(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> map = new HashMap<>();
        // 离线数量
        map.put("offline", 0);
        // 在线数量
        map.put("online", 0);
        // 区域编码
        result.put("deviceTypeCodes", map);
        vo.setMsg(result);
        return vo;
    }

    @Override
    public BimResultVO countAlarmHandleRate(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        Map<String, Integer> result = Maps.newHashMap();
        result.put("已解决", 0);
        result.put("未解决", 0);
        result.put("总数", 0);
        vo.setMsg(result);
        return vo;
    }

    @Override
    public BimResultVO countAlarmStatistics(BimAlarmQueryReqDTO reqDTO) {
        BimResultVO vo = new BimResultVO();
        reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        reqDTO.setDeviceLocationCode(TenantMeanEnum.getTenantIdByCode(reqDTO.getDeviceLocationCode()));
        CommonResult<Map<String, Object>> result = securityApi.countAlarmStatistics(reqDTO);
        if (result != null && 0 == result.getCode()) {
            vo.setMsg(result.getData());
            vo.setCode("200");
        } else {
            vo.setCode("300");
            vo.setMsg("查询异常");
        }
        return vo;
    }

    @Override
    public BimResultVO countRunStatus(BaseCountDTO countDTO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        // 统计产品分类下的设备状态
        Map<String, ProductTypeDeviceVO> result = Maps.newHashMap();
        vo.setMsg(result);
        return vo;
    }

    @Override
    public BimResultVO countAlarmRecord() {
        BimResultVO vo = new BimResultVO();
        AlarmRecordCountRespVO respVO = AlarmRecordCountRespVO.of();
        //获取今日起止时间
        LocalDateTime[] today = LocalDateTimeUtils.today();
        if (ArrayUtil.isNotEmpty(today)) {
            Long todayTotal = securityApi.countAlarmRecordByTime(today[0], today[1]).getUncheckedData();
            Optional.ofNullable(todayTotal).ifPresent(respVO::setTodayTotal);
        }
        //获取本月起止时间
        LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
        if (ArrayUtil.isNotEmpty(month)) {
            Long thisMonthTotal = securityApi.countAlarmRecordByTime(month[0], month[1]).getUncheckedData();
            Optional.ofNullable(thisMonthTotal).ifPresent(respVO::setThisMonthTotal);
        }
        //获取本年起止时间
        LocalDateTime[] year = LocalDateTimeUtils.thisYear();
        if (ArrayUtil.isNotEmpty(year)) {
            Long thisYearTotal = securityApi.countAlarmRecordByTime(year[0], year[1]).getUncheckedData();
            Optional.ofNullable(thisYearTotal).ifPresent(respVO::setThisYearTotal);
        }
        vo.setCode("200");
        vo.setMsg(respVO);
        return vo;
    }

    @Override
    public BimResultVO findAlarmTop5(Integer type) {
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        List<KeyValue<String, BigDecimal>> list = securityApi.alarmRecordTop5(type).getCheckedData();
        vo.setMsg(list);
        return vo;
    }

    @Override
    public List<Map<String, Object>> findAlarmTrend(Integer interval) {
        LocalDateTime[] dateTime;
        if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
            //获取当天起止时间
            dateTime = LocalDateTimeUtils.today();
        }else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            //获取本月起止时间
            dateTime = LocalDateTimeUtils.thisMonth();
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            //获取本年起止时间
            dateTime = LocalDateTimeUtils.thisYear();
        }else {
            return List.of();
        }
        AlarmTrendReqDTO reqDTO = AlarmTrendReqDTO.builder()
                .startTime(dateTime[0])
                .endTime(dateTime[1])
                .interval(interval).build();
        List<KeyValue<String, BigDecimal>> list = securityApi.trendAlarmRecord(reqDTO).getCheckedData();
        //数据处理
        if (CollUtil.isEmpty(list)) {
            return List.of();
        }
        return list.stream().map(e -> {
            Map<String, Object> map = Maps.newHashMap();
            map.put(e.getKey(), e.getValue());
            return map;
        }).toList();
    }
}
