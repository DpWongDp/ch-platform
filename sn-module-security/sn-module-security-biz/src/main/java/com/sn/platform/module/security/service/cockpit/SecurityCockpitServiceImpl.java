package com.sn.platform.module.security.service.cockpit;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.controller.admin.cockpit.vo.BaseCountVO;
import com.sn.platform.module.security.controller.admin.cockpit.vo.VisitorAppointmentTendencyCountVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentStateEnum;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author LLD
 * @date 2024/10/31
 */
@Service
public class SecurityCockpitServiceImpl implements SecurityCockpitService {

    private final VisitorAppointmentMapper visitorAppointmentMapper;

    public SecurityCockpitServiceImpl(VisitorAppointmentMapper visitorAppointmentMapper) {
        this.visitorAppointmentMapper = visitorAppointmentMapper;
    }

    @Override
    @TenantIgnore
    public VisitorAppointmentTendencyCountVO getVisitorAppointmentCount(BaseCountVO vo) {
        VisitorAppointmentTendencyCountVO result = new VisitorAppointmentTendencyCountVO();
        List<Integer> visitValueY = new ArrayList<>();
        List<String> timeX = new ArrayList<>();
        List<Integer> subscribeValueY = new ArrayList<>();
        DateIntervalEnum interval = DateIntervalEnum.valueOf(vo.getInterval());
        List<LocalDateTime[]> dateRangeList = LocalDateTimeUtils.getDateRangeList(
                vo.getStartTime(), vo.getEndTime(), interval);
        dateRangeList.forEach(dateTime -> {
            String dimensionNameOf = LocalDateTimeUtils.getDimensionNameOf(dateTime[0], interval);
            timeX.add(dimensionNameOf);

            LambdaQueryWrapper<VisitorAppointmentDO> wrapper = Wrappers.<VisitorAppointmentDO>lambdaQuery()
                    .between(VisitorAppointmentDO::getPassivityTime, dateTime[0], dateTime[1]);
            if(ObjectUtil.isNotNull(vo.getTenantId())){
                wrapper.eq(VisitorAppointmentDO::getTenantId, vo.getTenantId());
            }
            visitValueY.add(Math.toIntExact(
                    visitorAppointmentMapper.selectCount(wrapper
                            .eq(VisitorAppointmentDO::getState, VisitorAppointmentStateEnum.SUCCEED.getCode()))));
            subscribeValueY.add(Math.toIntExact(
                    visitorAppointmentMapper.selectCount(wrapper
                    .eq(VisitorAppointmentDO::getState, VisitorAppointmentStateEnum.APPOINTMENT.getCode()))));

        });
        result.setTimeX(timeX);
        result.setVisitValueY(visitValueY);
        result.setSubscribeValueY(subscribeValueY);
        return result;
    }
}
