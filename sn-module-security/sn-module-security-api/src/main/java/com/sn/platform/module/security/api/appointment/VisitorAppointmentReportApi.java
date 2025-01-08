package com.sn.platform.module.security.api.appointment;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.appointment.req.VisitorAppointmentPageReqDTO;
import com.sn.platform.module.security.api.appointment.resp.VisitorAppointmentPageRespDTO;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客预约报表api
 * @date 2025/1/7
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC服务-访客预约")
public interface VisitorAppointmentReportApi {

    String PREFIX = ApiConstants.PREFIX + "/appointment-report";

    @PostMapping(value = PREFIX + "/page")
    @Operation(summary = "获取访客预约分页")
    CommonResult<PageResult<VisitorAppointmentPageRespDTO>> getAppointmentPage(@RequestBody VisitorAppointmentPageReqDTO reqDTO);

}
