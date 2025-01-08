package com.sn.platform.module.security.api.appointment;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.api.appointment.req.VisitorAppointmentPageReqDTO;
import com.sn.platform.module.security.api.appointment.resp.VisitorAppointmentPageRespDTO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.service.appointment.VisitorAppointmentService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Optional;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客预约报表api实现类
 * @date 2025/1/7
 */
@RestController
@Validated
public class VisitorAppointmentReportApiImpl implements VisitorAppointmentReportApi {

    @Resource
    private VisitorAppointmentService visitorAppointmentService;

    @Override
    @TenantIgnore
    public CommonResult<PageResult<VisitorAppointmentPageRespDTO>> getAppointmentPage(VisitorAppointmentPageReqDTO reqDTO) {
        VisitorAppointmentPageReqVO pageReqVO = new VisitorAppointmentPageReqVO();
        // 分页参数
        Optional.ofNullable(reqDTO.getPageNo()).ifPresent(pageReqVO::setPageNo);
        Optional.ofNullable(reqDTO.getPageSize()).ifPresent(pageReqVO::setPageSize);
        // 通行时间
        Optional.ofNullable(reqDTO.getStartTime())
                .flatMap(startTime -> Optional.ofNullable(reqDTO.getEndTime())
                        .map(endTime -> new LocalDateTime[]{startTime, endTime}))
                .ifPresent(pageReqVO::setPassivityTime);
        // 状态
        Optional.ofNullable(reqDTO.getState()).ifPresent(pageReqVO::setState);
        // 手机号码
        Optional.ofNullable(reqDTO.getPhone()).ifPresent(pageReqVO::setPhone);
        // 来访者姓名
        Optional.ofNullable(reqDTO.getName()).ifPresent(pageReqVO::setName);
        PageResult<VisitorAppointmentDO> appointmentPage = visitorAppointmentService.getAppointmentPage(pageReqVO);
        return success(BeanUtils.toBean(appointmentPage, VisitorAppointmentPageRespDTO.class));
    }
}
