package com.sn.platform.module.security.api.personnelaccess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoByDayReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoByDayRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行记录报表api
 * @date 2025/1/3
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC服务-人员通行")
public interface PersonnelAccessReportApi {

    String PREFIX = ApiConstants.NAME + "/personnel";

    @PermitAll
    @PostMapping("/statistics/com-go/device")
    @Operation(summary = "根据设备id集合统计通行记录信息")
    CommonResult<ComeGoStatisticsRespDTO> getComeGoStatisticsByDeviceIdList(@RequestBody List<String> deviceIdList);

    @PermitAll
    @PostMapping("/count/com-go/day")
    @Operation(summary = "按日统计人员通行数量")
    CommonResult<List<ComeGoByDayRespDTO>> countComeGoByDay(@RequestBody ComeGoByDayReqDTO reqDTO);

}
