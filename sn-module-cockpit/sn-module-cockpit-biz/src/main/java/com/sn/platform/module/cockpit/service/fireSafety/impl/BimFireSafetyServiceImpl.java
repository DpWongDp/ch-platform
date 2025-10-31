package com.sn.platform.module.cockpit.service.fireSafety.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.OfficerOnDutyVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ProductTypeDeviceVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.firesafety.AlarmRecordCountRespVO;
import com.sn.platform.module.cockpit.enums.AlarmTypeEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.cockpit.enums.UserEnum;
import com.sn.platform.module.cockpit.service.fireSafety.BimFireSafetyService;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordSaveReqDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    public BimResultVO countByLocationParentCode(Integer interval) {
        BimAlarmQueryReqDTO reqDTO = new BimAlarmQueryReqDTO();
        reqDTO.setDeviceLocationCode("F");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 获取当前日期
        LocalDateTime now = LocalDateTime.now();

        if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
            // 今天的开始时间和结束时间
            reqDTO.setStartTime(now.toLocalDate().atStartOfDay().format(formatter));  // 今天的开始时间
            reqDTO.setEndTime(now.withHour(23).withMinute(59).withSecond(59).format(formatter));  // 今天的结束时间
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            // 本月的开始时间和结束时间
            LocalDate firstDayOfMonth = now.toLocalDate().withDayOfMonth(1);  // 本月的第一天
            reqDTO.setStartTime(LocalDateTime.of(firstDayOfMonth, java.time.LocalTime.MIN).format(formatter));  // 本月第一天 00:00:00
            reqDTO.setEndTime(now.withDayOfMonth(now.toLocalDate().lengthOfMonth()).withHour(23).withMinute(59).withSecond(59).format(formatter));  // 本月的最后一天 23:59:59
        } else if (DateIntervalEnum.YEAR.getInterval().equals(interval)) {
            // 本年的开始时间和结束时间
            LocalDate firstDayOfYear = LocalDate.from(now.withMonth(1).withDayOfMonth(1));  // 本年1月1日
            reqDTO.setStartTime(LocalDateTime.of(firstDayOfYear, java.time.LocalTime.MIN).format(formatter));  // 本年1月1日 00:00:00

            LocalDate lastDayOfYear = LocalDate.from(now.withMonth(12).withDayOfMonth(31));  // 本年12月31日
            reqDTO.setEndTime(LocalDateTime.of(lastDayOfYear, java.time.LocalTime.MAX).format(formatter));  // 本年12月31日 23:59:59
        }
        else {
            // 默认情况（可以根据需求调整）
            reqDTO.setStartTime(now.toLocalDate().atStartOfDay().format(formatter));
            reqDTO.setEndTime(now.withHour(23).withMinute(59).withSecond(59).format(formatter));
        }

        // 调用查询接口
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
        String alarmCodeByCode = AlarmTypeEnum.getAlarmCodeByCode(reqDTO.getAlarmType());
        if (StrUtil.isNotBlank(alarmCodeByCode)) {
            reqDTO.setCategoryCode(alarmCodeByCode);
            reqDTO.setAlarmType(null);
        } else {
            reqDTO.setAlarmType(AlarmTypeEnum.getValueByCode(reqDTO.getAlarmType()));
        }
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

        // 创建日期时间格式化器，使用接口要求的格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 获取今日起止时间
        LocalDateTime[] today = LocalDateTimeUtils.today();
        if (ArrayUtil.isNotEmpty(today)) {
            // 将 LocalDateTime 格式化为字符串
            String startToday = today[0].format(formatter);
            String endToday = today[1].format(formatter);

            // 使用字符串参数调用接口
            Long todayTotal = securityApi.countAlarmRecordByTime(startToday, endToday).getUncheckedData();
            Optional.ofNullable(todayTotal).ifPresent(respVO::setTodayTotal);
        }

        // 获取本月起止时间
        LocalDateTime[] month = LocalDateTimeUtils.thisMonth();
        if (ArrayUtil.isNotEmpty(month)) {
            // 将 LocalDateTime 格式化为字符串
            String startMonth = month[0].format(formatter);
            String endMonth = month[1].format(formatter);

            // 使用字符串参数调用接口
            Long thisMonthTotal = securityApi.countAlarmRecordByTime(startMonth, endMonth).getUncheckedData();
            Optional.ofNullable(thisMonthTotal).ifPresent(respVO::setThisMonthTotal);
        }

        // 获取本年起止时间
        LocalDateTime[] year = LocalDateTimeUtils.thisYear();
        if (ArrayUtil.isNotEmpty(year)) {
            // 将 LocalDateTime 格式化为字符串
            String startYear = year[0].format(formatter);
            String endYear = year[1].format(formatter);

            // 使用字符串参数调用接口
            Long thisYearTotal = securityApi.countAlarmRecordByTime(startYear, endYear).getUncheckedData();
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

    @Override
    public BimResultVO getAlarmRecordPage(AlarmRecordPageReqDTO reqDTO) {
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        PageResult<AlarmRecordRespDTO> pageResult = securityApi.getAlarmRecordPage(reqDTO).getCheckedData();
        vo.setMsg(pageResult);
        return vo;
    }

    @Override
    public BimResultVO getAlarmRecord(String id) {
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        AlarmRecordRespDTO data = securityApi.getAlarmRecord(id).getCheckedData();
        vo.setMsg(data);
        return vo;
    }

    @Override
    public BimResultVO dealAlarmRecord(AlarmRecordSaveReqDTO alarmRecordSaveReqDTO) {
        alarmRecordSaveReqDTO.setHandlerId(UserEnum.YW_USER.getUserId());
        alarmRecordSaveReqDTO.setHandlerName(UserEnum.YW_USER.getUserName());
        Boolean dealResult = securityApi.dealAlarmRecord(alarmRecordSaveReqDTO).getCheckedData();

        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg(dealResult);
        return vo;
    }
}
