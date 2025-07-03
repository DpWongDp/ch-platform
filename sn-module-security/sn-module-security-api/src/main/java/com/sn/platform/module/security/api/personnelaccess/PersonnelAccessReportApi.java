package com.sn.platform.module.security.api.personnelaccess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessRespDTO;
import com.sn.platform.module.security.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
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

    String PREFIX = ApiConstants.PREFIX + "/personnel";

    @PostMapping(value = PREFIX + "/statistics/com-go/device")
    @Operation(summary = "根据设备id集合统计通行记录信息")
    CommonResult<ComeGoStatisticsRespDTO> getComeGoStatisticsByDeviceIdList(@RequestParam(value = "enterDeviceIdList") List<String> enterDeviceIdList,
                                                                            @RequestParam(value = "exitDeviceIdList") List<String> exitDeviceIdList);

    @PostMapping(value = PREFIX + "/count/com-go/interval")
    @Operation(summary = "按时间间隔统计人员通行记录")
    CommonResult<List<ComeGoIntervalRespDTO>> countComeGoInterval(@RequestBody ComeGoIntervalReqDTO reqDTO);

    @GetMapping(PREFIX + "/page/desc")
    @Operation(description = "人员通行记录分页查询-根据通行时间降序")
    CommonResult<PageResult<PersonnelAccessPageRespDTO>> getPersonnelPageDESC(
            @RequestParam int pageNo, @RequestParam int pageSize);

    @GetMapping(PREFIX + "/page/getByDeviceId")
    @Operation(description = "人员通行记录分页查询-根据设备id筛选")
    CommonResult<PageResult<PersonnelAccessPageRespDTO>> getPersonnelPageByDeviceId(
            @RequestParam(value = "deviceId") String deviceId,
            @RequestParam(value = "pageNo") Integer pageNo,
            @RequestParam(value = "pageSize") Integer pageSize);

    @GetMapping(PREFIX + "/page/getTodayRecordList")
    @Operation(description = "人员通行记录分页查询-查询今日通行记录")
    CommonResult<PageResult<PersonnelAccessRespDTO>> getTodayRecordList(
            @RequestParam(value = "localDateTimes") String[] localDateTimes,
            @RequestParam(value = "pageNo") Integer pageNo,
            @RequestParam(value = "pageSize") Integer pageSize);

}
