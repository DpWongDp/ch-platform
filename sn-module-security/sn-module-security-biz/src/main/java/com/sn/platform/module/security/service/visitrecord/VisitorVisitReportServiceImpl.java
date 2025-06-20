package com.sn.platform.module.security.service.visitrecord;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.framework.common.enums.VisitorDeviceEnum;
import com.sn.platform.framework.common.util.date.DateIosUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.number.NumberUtils;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.HomeVisitRecordDayRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitReportRespVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.dal.mysql.visitrecord.VisitorVisitRecordMapper;
import com.sn.platform.module.security.service.appointment.VisitorAppointmentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class VisitorVisitReportServiceImpl implements VisitorVisitReportService{

    private final VisitorVisitRecordMapper visitorVisitRecordMapper;

    private final VisitorAppointmentMapper visitorAppointmentMapper;

    private final VisitorAppointmentService visitorAppointmentService;

    @Override
    public List<VisitorVisitReportRespVO> statisticsVisitor(VisitorVisitReportReqVO vo) {
        // 获取时间区间列表
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                vo.getStartTime(),
                vo.getEndTime(),
                vo.getInterval()
        );

        // 提取整体的开始和结束时间
        LocalDateTime overallStartTime = vo.getStartTime();
        LocalDateTime overallEndTime = vo.getEndTime();

        // 创建查询请求对象，设置整体时间范围
        VisitorVisitRecordPageReqVO recordReqVO = new VisitorVisitRecordPageReqVO();
        recordReqVO.setPassTime(new LocalDateTime[]{overallStartTime, overallEndTime});

        // 批量查询所有访客访问记录
        List<VisitorVisitRecordDO> allVisitRecords = visitorVisitRecordMapper.selectAllList(recordReqVO);

        // 创建预约查询请求对象，设置整体时间范围
        VisitorAppointmentPageReqVO appointmentReqVO = new VisitorAppointmentPageReqVO();
        appointmentReqVO.setPassivityTime(new LocalDateTime[]{overallStartTime, overallEndTime});

        // 批量查询所有访客预约记录
        List<VisitorAppointmentDO> allAppointmentRecords = visitorAppointmentMapper.selectAllList(appointmentReqVO);

        // 根据时间间隔对访客访问记录进行分组统计，统计结果为Integer
        Map<LocalDateTime, Integer> visitCountMap = allVisitRecords.stream()
                .collect(Collectors.groupingBy(
                        record -> LocalDateTimeUtils.getIntervalStart(record.getPassTime(), vo.getInterval()),
                        Collectors.summingInt(e -> 1)
                ));

        // 根据时间间隔对访客预约记录进行分组统计，统计结果为Integer
        Map<LocalDateTime, Integer> appointmentCountMap = allAppointmentRecords.stream()
                .collect(Collectors.groupingBy(
                        appointment -> LocalDateTimeUtils.getIntervalStart(appointment.getPassivityTime(), vo.getInterval()),
                        Collectors.summingInt(e -> 1)
                ));

        // 准备最终结果列表
        List<VisitorVisitReportRespVO> result = new ArrayList<>();
        for (LocalDateTime[] dateTimes : dateRangeList) {
            LocalDateTime intervalStart = dateTimes[0];
            // 从统计Map中获取对应时间区间的数量，若无则为0
            int visitCount = visitCountMap.getOrDefault(intervalStart, 0);
            int appointmentCount = appointmentCountMap.getOrDefault(intervalStart, 0);

            VisitorVisitReportRespVO respVO = VisitorVisitReportRespVO.builder()
                    .visit(visitCount)
                    .appointment(appointmentCount)
                    .time(DateIosUtils.localDateToStr(intervalStart))
                    .build();

            result.add(respVO);
        }

        return result;
    }

    @Override
    public List<KeyValue<String, BigDecimal>> analysisAppointmentByReasonType(VisitorVisitReportReqVO vo) {
        return visitorAppointmentService.listMaps(
                        Wrappers.<VisitorAppointmentDO>query()
                                .select("reason_type as _key", "count(*) as _value")
                                .between(StrUtil.toUnderlineCase(FieldUtils.val(VisitorAppointmentDO::getPassivityTime)),
                                        vo.getStartTime(), vo.getEndTime())
                                .groupBy("_key")
                )
                .stream()
                .map(map -> new KeyValue<>(
                        convertReasonType((Integer) map.get("_key")),
                        BigDecimal.valueOf((long) map.getOrDefault("_value", 0)))
                )
                .collect(Collectors.toList());
    }

    @Override
    public HomeVisitRecordDayRespVO statisticsVisitRecordHome() {
        HomeVisitRecordDayRespVO result = HomeVisitRecordDayRespVO.of();
        List<String> channelValues = Arrays.stream(VisitorDeviceEnum.values())
                .map(VisitorDeviceEnum::getDeviceId)
                .collect(Collectors.toList());
        //今日到访数
        LocalDateTime[] today = LocalDateTimeUtils.today();
        Long todayCount = visitorVisitRecordMapper.selectCount(
                new LambdaQueryWrapperX<VisitorVisitRecordDO>()
                        .betweenIfPresent(VisitorVisitRecordDO::getPassTime, today[0], today[1])
                        .and(wrapper -> wrapper
                                .in(VisitorVisitRecordDO::getThirdId, channelValues)
                                .or()
                                .in(VisitorVisitRecordDO::getThirdId, channelValues)
                        )
        );
        result.setToday(todayCount);
        //昨日到访数
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        Long yesterdayCount = visitorVisitRecordMapper.selectCount(
                new LambdaQueryWrapperX<VisitorVisitRecordDO>()
                        .betweenIfPresent(VisitorVisitRecordDO::getPassTime, yesterday[0], yesterday[1])
                        .and(wrapper -> wrapper
                                .in(VisitorVisitRecordDO::getThirdId, channelValues)
                                .or()
                                .in(VisitorVisitRecordDO::getThirdId, channelValues)
                        )
        );
        result.setYesterday(yesterdayCount);
        //环比
        BigDecimal ringRate = NumberUtils.getRingRate(
                BigDecimal.valueOf(todayCount),
                BigDecimal.valueOf(yesterdayCount)
        );
        result.setRingRateToday(ringRate);
        return result;
    }

    @Override
    public Long countRecord(String passAddress) {
        return visitorVisitRecordMapper.selectCount(
                new LambdaQueryWrapperX<VisitorVisitRecordDO>()
                        .eqIfPresent(VisitorVisitRecordDO::getPassAddress, passAddress)
        );
    }

    /**
     * 转换预约原因类型
     *
     * @param type 0 其他 1 商务会谈 2 面试 3 送货 4 参观 5 维修
     */
    private String convertReasonType(Integer type) {
        switch (type) {
            case 0 -> {
                return "其他";
            }
            case 1 -> {
                return "商务会谈";
            }
            case 2 -> {
                return "面试";
            }
            case 3 -> {
                return "送货";
            }
            case 4 -> {
                return "参观";
            }
            case 5 -> {
                return "维修";
            }
            default -> {
                return "未知";
            }
        }
    }
}