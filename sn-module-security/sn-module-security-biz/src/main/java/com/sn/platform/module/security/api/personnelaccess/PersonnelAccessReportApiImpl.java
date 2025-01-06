package com.sn.platform.module.security.api.personnelaccess;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoByDayReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoByDayRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行记录报表api实现类
 * @date 2025/1/3
 */
@RestController
@Validated
public class PersonnelAccessReportApiImpl implements PersonnelAccessReportApi {

    @Resource
    private PersonnelAccessReportApiService personnelAccessReportApiService;

    @Override
    public CommonResult<ComeGoStatisticsRespDTO> getComeGoStatisticsByDeviceIdList(List<String> deviceIdList) {
        return success(personnelAccessReportApiService.getComeGoStatisticsByDeviceIdList(deviceIdList));
    }

    @Override
    public CommonResult<List<ComeGoByDayRespDTO>> countComeGoByDay(ComeGoByDayReqDTO reqDTO) {
        return success(personnelAccessReportApiService.countComeGoByDay(reqDTO));
    }
}
